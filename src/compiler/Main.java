package compiler;

import antlr.WebLangLexer;
import antlr.WebLangParser;
import compiler.generator.CodeGenerationResult;
import compiler.generator.CodeGenerator;
import compiler.generator.GeneratedFile;
import compiler.semantic.SemanticAnalyzer;
import compiler.semantic.SemanticError;
import compiler.symboltable.SymbolTable;
import compiler.symboltable.SymbolTableBuilder;
import compiler.visitor.ASTBuilderVisitor;
import org.antlr.v4.runtime.BaseErrorListener;
import org.antlr.v4.runtime.CharStreams;
import org.antlr.v4.runtime.CommonTokenStream;
import org.antlr.v4.runtime.RecognitionException;
import org.antlr.v4.runtime.Recognizer;
import org.antlr.v4.runtime.Token;
import org.antlr.v4.runtime.Vocabulary;
import org.antlr.v4.runtime.tree.ParseTree;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

public class Main {
    private static final String DEFAULT_INPUT_FILE = "samples/valid_sample.web";
    private static final Path GENERATED_OUTPUT_DIRECTORY = Paths.get("generated", "flask_app");
    private static final boolean PRINT_SOURCE_CODE = true;
    private static final boolean PRINT_TOKENS = false;
    private static final boolean PRINT_PARSE_TREE = false;
    private static final boolean PRINT_AST = true;
    private static final boolean PRINT_SYMBOL_TABLE = true;

    public static void main(String[] args) {
        String selectedInput = args.length > 0 ? args[0] : DEFAULT_INPUT_FILE;

        printHeader();
        System.out.println("Input file: " + selectedInput);
        System.out.println();

        try {
            Path inputPath = Paths.get(selectedInput);
            List<String> lines = Files.readAllLines(inputPath, StandardCharsets.UTF_8);

            if (PRINT_SOURCE_CODE) {
                printSectionTitle("[1] Source Code");
                printSourceWithLineNumbers(lines);
            }

            boolean frontEndSucceeded = runLexerParserAndAst(inputPath);
            printFinalSummary(frontEndSucceeded);
        } catch (NoSuchFileException exception) {
            System.err.println("Error: File not found.");
            System.err.println("Path: " + selectedInput);
            System.err.println("Make sure the file exists and run the program from the project root.");
            System.exit(1);
        } catch (IOException exception) {
            System.err.println("Error: Could not read the selected input file.");
            System.err.println("Path: " + selectedInput);
            System.err.println("Details: " + exception.getMessage());
            System.exit(1);
        }
    }

    private static void printHeader() {
        System.out.println("============================================================");
        System.out.println("FLASK / JINJA COMPILER");
        System.out.println("======================");
        System.out.println();
    }

    private static void printSectionTitle(String title) {
        System.out.println("============================================================");
        System.out.println(title);
        System.out.println("============================================================");
    }

    private static void printSourceWithLineNumbers(List<String> lines) {
        for (int index = 0; index < lines.size(); index++) {
            System.out.printf("%4d | %s%n", index + 1, lines.get(index));
        }

        System.out.println();
    }

    private static boolean runLexerParserAndAst(Path inputPath) throws IOException {
        WebLangLexer lexer = new WebLangLexer(CharStreams.fromPath(inputPath, StandardCharsets.UTF_8));
        CountingErrorListener lexerErrorListener = new CountingErrorListener();
        lexer.removeErrorListeners();
        lexer.addErrorListener(lexerErrorListener);

        CommonTokenStream tokens = new CommonTokenStream(lexer);
        tokens.fill();

        if (PRINT_TOKENS) {
            printSectionTitle("Lexer Tokens");
            printTokens(tokens, lexer.getVocabulary());
            System.out.println();
        }

        tokens.seek(0);
        WebLangParser parser = new WebLangParser(tokens);
        CountingErrorListener parserErrorListener = new CountingErrorListener();
        parser.removeErrorListeners();
        parser.addErrorListener(parserErrorListener);

        ParseTree tree = parser.program();
        int syntaxErrorCount = lexerErrorListener.getErrorCount() + parserErrorListener.getErrorCount();

        printSectionTitle("[2] Parsing Result");
        if (syntaxErrorCount == 0) {
            System.out.println("Parsing completed successfully.");
        } else {
            System.out.println("Parsing completed with " + syntaxErrorCount + " syntax error(s).");
        }
        System.out.println();

        if (PRINT_PARSE_TREE) {
            printSectionTitle("ANTLR Parse Tree");
            System.out.println(tree.toStringTree(parser));
            System.out.println();
        }

        if (syntaxErrorCount > 0) {
            System.out.println("AST, Symbol Table, and Semantic Analysis generation skipped because parsing failed.");
            System.out.println();
            return false;
        }

        ASTBuilderVisitor astBuilder = new ASTBuilderVisitor();
        astBuilder.visit(tree);

        if (PRINT_AST) {
            printSectionTitle("[3] Python AST");
            astBuilder.getPythonRoot().printTree();
            System.out.println();

            printSectionTitle("[4] Template AST");
            astBuilder.getTemplateRoot().printTree();
            System.out.println();
        }

        SymbolTableBuilder symbolTableBuilder = new SymbolTableBuilder();
        SymbolTable symbolTable = symbolTableBuilder.build(
                astBuilder.getPythonRoot(),
                astBuilder.getTemplateRoot()
        );

        if (PRINT_SYMBOL_TABLE) {
            printSectionTitle("[5] Symbol Table");
            symbolTable.print();
            System.out.println();
        }

        SemanticAnalyzer semanticAnalyzer = new SemanticAnalyzer();
        List<SemanticError> semanticErrors = semanticAnalyzer.analyze(
                astBuilder.getPythonRoot(),
                astBuilder.getTemplateRoot(),
                symbolTable
        );

        printSectionTitle("[6] Semantic Analysis");
        if (semanticErrors.isEmpty()) {
            System.out.println("Semantic Analysis completed successfully. No semantic errors found.");
            System.out.println();
        } else {
            System.out.println("Semantic Analysis found " + semanticErrors.size() + " issue(s):");
            System.out.println();
            semanticAnalyzer.printErrors();
            System.out.println("Code Generation skipped because semantic errors were found.");
            System.out.println();
            return false;
        }

        printSectionTitle("[7] Code Generation");
        CodeGenerator codeGenerator = new CodeGenerator();
        CodeGenerationResult result = codeGenerator.generate(
                astBuilder.getPythonRoot(),
                astBuilder.getTemplateRoot(),
                symbolTable
        );
        result.writeAll(GENERATED_OUTPUT_DIRECTORY);
        result.printSummary();
        for (GeneratedFile file : result.getFiles()) {
            System.out.println("Path: " + GENERATED_OUTPUT_DIRECTORY.resolve(file.getRelativePath()));
        }
        System.out.println();

        return result.isSuccess();
    }

    private static void printFinalSummary(boolean frontEndSucceeded) {
        System.out.println("============================================================");
        if (frontEndSucceeded) {
            System.out.println("Compilation pipeline completed successfully.");
            System.out.println("Generated Flask app is ready.");
        } else {
            System.out.println("Compilation front-end completed with issues.");
            System.out.println("Fix reported issues before Code Generation.");
        }
        System.out.println("============================================================");
    }

    private static void printTokens(CommonTokenStream tokens, Vocabulary vocabulary) {
        for (Token token : tokens.getTokens()) {
            if (token.getType() == Token.EOF) {
                continue;
            }

            String tokenName = vocabulary.getSymbolicName(token.getType());
            if (tokenName == null) {
                tokenName = vocabulary.getDisplayName(token.getType());
            }

            System.out.printf("%4d:%-3d %-20s %s%n",
                    token.getLine(),
                    token.getCharPositionInLine(),
                    tokenName,
                    token.getText()
            );
        }
    }

    private static class CountingErrorListener extends BaseErrorListener {
        private int errorCount;

        @Override
        public void syntaxError(
                Recognizer<?, ?> recognizer,
                Object offendingSymbol,
                int line,
                int charPositionInLine,
                String message,
                RecognitionException exception
        ) {
            errorCount++;
            System.err.println("Syntax error at line " + line + ":" + charPositionInLine + " - " + message);
        }

        public int getErrorCount() {
            return errorCount;
        }
    }
}
