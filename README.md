# CmmCompiler

A compiler for **C--** (Cmm), an imperative language with C-like syntax, written in Java with [ANTLR 4](https://www.antlr.org/). It generates assembly code for **MAPL**, a stack-based abstract machine.

```c
int factorial(int n) {
    if (n <= 1)
        return 1;
    return n * factorial(n - 1);
}

void main() {
    int n;
    read n;
    write factorial(n), '\n';
}
```

## Contents

- [Requirements](#requirements)
- [Usage](#usage)
- [The language](#the-language)
- [How it works](#how-it-works)
- [Design patterns](#design-patterns)
- [Generated code](#generated-code)
- [Design documentation](#design-documentation)
- [Project structure](#project-structure)
- [Tests](#tests)
- [Known limitations](#known-limitations)

## Requirements

- JDK 21 or later.
- A graphical environment: when a program has no errors, its AST is shown in a window.

ANTLR 4.13.2 and Introspector 1.3.1 (the AST viewer) are included in the repository as `.jar` files.

## Usage

From the repository root, on Linux or macOS:

```bash
# Build the compiler
javac -d out -cp "antlr-4.13.2-complete.jar:introspector-1.3.1.jar" -sourcepath src src/Main.java src/LexicalMain.java

# Compile a Cmm program
java -cp "out:antlr-4.13.2-complete.jar:introspector-1.3.1.jar" Main inputs/tests/helloWorld.txt outputs/helloWorld.txt
```

On Windows, use `;` instead of `:` as the classpath separator.

`Main` needs two arguments: the source file and the output file. The process keeps running until the AST window is closed.

The `#source` directive in the generated code prepends `../` to the input path. For it to point at the source file, run the compiler from the root with a relative path and write the output to a top-level folder such as `outputs/`.

The project can also be opened in IntelliJ IDEA (`CmmCompiler.iml`), adding both `.jar` files as libraries.

### Printing only the tokens

```bash
java -cp "out:antlr-4.13.2-complete.jar:introspector-1.3.1.jar" LexicalMain inputs/tests/helloWorld.txt
```

### Regenerating the parser

Only needed after changing `src/parser/Cmm.g4`:

```bash
cd src/parser
java -jar ../../antlr-4.13.2-complete.jar -visitor -package parser Cmm.g4
```

## The language

A program is a list of global variables and functions that ends with `void main()`.

### Types

| Type | Size | MAPL suffix | Example |
|---|---|---|---|
| `char` | 1 byte | `b` | `'a'`, `'\n'`, `'\126'` |
| `int` | 2 bytes | `i` | `42` |
| `double` | 4 bytes | `f` | `3.14`, `1e-3` |
| Array | elements × size | | `int[10] v;` `int[2][3] m;` |
| `struct` | sum of its fields | | `struct { int x; double y; } p;` |

Values are promoted implicitly from `char` to `int` to `double`. Conversions in the other direction need a cast: `(int) 3.7`.

### Statements

| Statement | Example |
|---|---|
| Input and output | `read a, b;` `write a, '\n';` |
| Conditional | `if (a > b) write a; else { write b; }` |
| Loop | `while (i < 10) { i++; }` |
| Assignment, which can be chained | `a = b = 5;` |
| Compound assignment | `+=` `-=` `*=` `/=` `%=` `&=` `\|=` |
| Increment and decrement (`int` and `double`) | `i++;` `--i;` |
| Call and return | `f(1, 2);` `return x;` |

Both `// line` and `/* block */` comments are supported.

### Operators

From highest to lowest precedence, as defined in the grammar:

| Level | Operators |
|---|---|
| 1 | `( )`, cast, call |
| 2 | `[ ]` |
| 3 | `.` |
| 4 | `++` `--` (prefix, then postfix) |
| 5 | `*` `/` `%` |
| 6 | `+` `-` |
| 7 | `<` `>` `<=` `>=` `==` `!=` |
| 8 | `&&` `\|\|` |
| 9 | `? :` |
| 10 | unary `-` |
| 11 | `!` |
| 12 | `=` |

This order differs from C in several places; see [Known limitations](#known-limitations).

### Declaration rules

- Functions and global variables must be defined before they are used. Direct recursion is allowed.
- Variables are declared without an initial value (`int a; a = 0;`), in the function body and not inside `if` or `while` blocks.
- Parameters have a built-in type (`char`, `int` or `double`) and are passed by value. Callable functions return a built-in type or `void`.

## How it works

```mermaid
flowchart TD
    A[Cmm source] --> B[CmmLexer and CmmParser]
    B -->|AST| C[IdentificationVisitor]
    C --> D[TypeCheckingVisitor]
    D --> E[OffsetVisitor]
    E --> F{Any errors?}
    F -->|Yes| G[Messages on stderr]
    F -->|No| H[AST window]
    H --> I[ExecuteCGVisitor]
    I --> J[MAPL code]
```

1. **Lexical and syntax analysis.** ANTLR processes `Cmm.g4`, whose embedded actions build the AST.
2. **Identification.** Links each variable and call to its definition, using a symbol table with scopes.
3. **Type checking.** Infers expression types and validates operations, lvalues, calls and returns.
4. **Offset calculation.** Assigns a memory position to each variable, parameter and field.
5. **Code generation.** Translates the annotated AST into MAPL instructions.

Semantic errors are collected and reported together, with line and column. If there are any, no code is generated:

```text
ERROR (7, 3): Right hand expression must be a subtype of char, but is double
ERROR (8, 3): Expression IntLiteral cannot be on the left side of assignment
```

## Design patterns

### Visitor

Each compiler phase is a visitor over the AST, so a phase can be added without changing the node classes. Nodes implement `accept`, and the generic interface `Visitor<TP, TR>` sets the parameter and return types of each traversal. For example, `TypeCheckingVisitor` passes the function's return type down to its `return` statements.

Two abstract classes provide the default behaviour:

| Base class | Default behaviour | Subclasses |
|---|---|---|
| `AbstractVisitor` | Traverses the children of each node | `IdentificationVisitor`, `TypeCheckingVisitor`, `OffsetVisitor` |
| `AbstractCGVisitor` | Rejects the node as unsupported | `ExecuteCGVisitor`, `ValueCGVisitor`, `AddressCGVisitor` |

Code generation is split across three visitors that call each other: `ExecuteCGVisitor` runs statements, `ValueCGVisitor` pushes the value of an expression, and `AddressCGVisitor` pushes its address.

### Factory

`CGVisitorsFactory` creates the code generation visitors and connects them. `ValueCGVisitor` and `AddressCGVisitor` depend on each other, so the factory keeps that wiring out of `Main`, which only asks for an `ExecuteCGVisitor`.

### Singleton

- `IntType`, `CharType` and `DoubleType` have no state, so one shared instance of each is enough. This also lets types be compared directly.
- `ErrorHandler` gathers the semantic errors from every phase in one place.
- The three code generation visitors are also obtained through `getInstance()`.

### Composite

The AST is a tree of nodes that share the `ASTNode` interface. Expressions contain other expressions, and `if` and `while` contain other statements, so simple and compound nodes are handled the same way. Types are also nested: an `ArrayType` can hold another array or a `RecordType`.

## Generated code

Instructions work on the stack: they push operands, consume them and push the result. The suffix (`b`, `i`, `f`) indicates the type. This is the code for `return n * factorial(n - 1);`:

```text
#line	4
		' * return n * factorial(n - 1)
		push BP          push the address of n (BP + 4)
		pushi 4
		addi
		loadi            replace it with the value of n
		push BP
		pushi 4
		addi
		loadi
		pushi 1
		subi             n - 1, the argument
call factorial
		muli             n * result
		ret 2, 0, 2      bytes of return value, locals and parameters
```

The explanations on the right are not part of the output.

### Memory layout

Global variables use absolute addresses starting at 0 (`pusha`). Locals and parameters are addressed relative to `BP`:

| Position | Contents |
|---|---|
| `BP + 4` and above | Parameters; the last one is at `BP + 4` |
| `BP` to `BP + 3` | Reserved for call information |
| Below `BP` | Local variables, in declaration order |

## Design documentation

The `doc/` folder contains the formal design behind each phase.

### Attribute grammars (`doc/AG`)

Each file describes a semantic phase with the productions of the abstract grammar (`P`), the attributes added to the nodes (`A`) and the rules that compute them (`R`).

| File | Defines | Implemented in |
|---|---|---|
| `Identification.ag` | The definition each variable refers to | `IdentificationVisitor` |
| `LValue.ag` | Which expressions can be assigned to | `TypeCheckingVisitor` |
| `TypeCheck.ag` | Expression types and type rules | `TypeCheckingVisitor` and `ast/types` |
| `Offset.ag` | Memory offsets | `OffsetVisitor` |

### Code templates (`doc/CT`)

Code templates specify the MAPL instructions generated for each AST node. There is one file per template function, and each matches a visitor.

| File | Template function | Implemented in |
|---|---|---|
| `Execute.ct` | `execute[[ ]]`: runs a statement or definition | `ExecuteCGVisitor` |
| `Value.ct` | `value[[ ]]`: pushes the value of an expression | `ValueCGVisitor` |
| `Address.ct` | `address[[ ]]`: pushes the address of an expression | `AddressCGVisitor` |

For example, this is the template for `while`, slightly simplified:

```text
execute[[ While: statement -> expression statement* ]] =
        conditionLabel <:>
        value[[ expression ]]
        <jz > exitLabel
        statement*.forEach(stmt -> execute[[ stmt ]])
        <jmp > conditionLabel
        exitLabel <:>
```

### UML diagrams (`doc/UML`)

Class diagrams of the AST, editable with [draw.io](https://www.drawio.com/):

- `program.drawio`: the program and its definitions
- `statement.drawio`: statements
- `expression.drawio`: expressions
- `type.drawio`: types and `ErrorHandler`

The `doc/extensions` folder also holds notes and ideas for extending the language.

## Project structure

```text
src/
  Main.java           Compiler entry point
  LexicalMain.java    Prints the tokens of a file
  parser/             Cmm.g4 grammar and the code ANTLR generates from it
  ast/                AST nodes: definitions, statements, expressions and types
  semantic/           Identification, type checking and symbol table
  codegeneration/     Offset calculation and code generation
  errorhandler/       Collection of semantic errors
  test/               Symbol table test
doc/                  Attribute grammars, code templates and UML diagrams
inputs/               Sample programs; *-wrong and *-errors contain errors
outputs/              Generated code for some of the samples
```

## Tests

The programs in `inputs/tests/` cover the main language constructs. Most have a file with the same name in `outputs/` to compare the result against.

The symbol table has its own test, which needs assertions enabled (`-ea`):

```bash
javac -d out -cp "antlr-4.13.2-complete.jar:introspector-1.3.1.jar" -sourcepath src src/test/SymbolTableTest.java
java -ea -cp "out:antlr-4.13.2-complete.jar:introspector-1.3.1.jar" test.SymbolTableTest
```

## Known limitations

- **Precedence of unary `-` and `!`.** They apply to the whole expression that follows: `-a + b` is parsed as `-(a + b)`, and `!a && b` as `!(a && b)`. Use parentheses: `(-a) + b`.
- **`&&` and `||` have the same precedence** and associate to the left: `a || b && c` means `(a || b) && c`. Both operands are always evaluated (there is no short-circuiting).
- **Casts bind tighter than `.` and `[]`.** To convert a field, write `(double) (s.x)`.
- **Assignments used as expressions.** The right-hand side is evaluated twice: `a = b = f();` calls `f` twice.
- **Undefined identifiers.** Using an undefined variable or function ends in a `NullPointerException` instead of an error message.
- **Syntax errors.** ANTLR reports them, but they do not stop compilation: the result may be incomplete code or an exception.
- **`return;` without a value** is not supported, even in `void` functions.
