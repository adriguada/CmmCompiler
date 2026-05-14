import ast.Program;
import codegeneration.util.CGVisitorsFactory;
import codegeneration.CodeGenerator;
import codegeneration.ExecuteCGVisitor;
import codegeneration.OffsetVisitor;
import errorhandler.ErrorHandler;
import introspector.model.IntrospectorModel;
import introspector.view.IntrospectorView;
import parser.*;

import org.antlr.v4.runtime.*;
import semantic.IdentificationVisitor;
import semantic.TypeCheckingVisitor;

import java.io.IOException;

public class Main {
	
	public static void main(String... args) throws Exception {
		if (args.length<1) {
			System.err.println("Please, pass me the input file.");
			return;
		}

		// create a lexer that feeds off of input CharStream
		CharStream input = null;
		try {
			input = CharStreams.fromFileName(args[0]);
		} catch (IOException e) {
			System.err.println("Input file not found: " + args[0]);
		}

		CmmLexer lexer = new CmmLexer(input);

		// create a parser that feeds off the tokens buffer
		CommonTokenStream tokens = new CommonTokenStream(lexer); 
		CmmParser parser = new CmmParser(tokens);

		Program ast = parser.program().ast;

		// Traverse the tree
		IdentificationVisitor identificationVisitor = new IdentificationVisitor();
		ast.accept(identificationVisitor, null);

		TypeCheckingVisitor typeCheckingVisitor = new TypeCheckingVisitor();
		ast.accept(typeCheckingVisitor, null);

		OffsetVisitor offsetVisitor = new OffsetVisitor();
		ast.accept(offsetVisitor, null);

		if (ErrorHandler.getInstance().anyErrors())
			ErrorHandler.getInstance().showErrors(System.err);
		else {
			// * The AST is shown if no errors exist
			IntrospectorModel model=new IntrospectorModel(
					"Program", ast);
			new IntrospectorView("Introspector", model);

			// Write code to output file
			String inputFile = args[0];
			String outputFile = args[1];

			try (CodeGenerator cg = new CodeGenerator(inputFile, outputFile)) {
				ExecuteCGVisitor executeCGVisitor = CGVisitorsFactory.visitorForExecuteCG(cg);
				ast.accept(executeCGVisitor, null);
			} catch (Exception e) {
				System.err.println(e.getMessage());
			}
		}
	}

}
