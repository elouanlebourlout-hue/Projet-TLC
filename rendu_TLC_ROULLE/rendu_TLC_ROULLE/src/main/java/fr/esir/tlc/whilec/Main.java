package fr.esir.tlc.whilec;

import fr.esir.tlc.whilec.ast.AstPrinter;
import fr.esir.tlc.whilec.backend.CBackend;
import fr.esir.tlc.whilec.parser.WhileLexer;
import fr.esir.tlc.whilec.parser.WhileParser;
import fr.esir.tlc.whilec.semantic.SemanticAnalyzer;
import fr.esir.tlc.whilec.semantic.SemanticException;
import fr.esir.tlc.whilec.semantic.SymbolTable;
import fr.esir.tlc.whilec.tac.TacGenerator;
import fr.esir.tlc.whilec.tac.TacOptimizer;
import fr.esir.tlc.whilec.tac.TacProgram;
import org.antlr.runtime.ANTLRFileStream;
import org.antlr.runtime.CommonTokenStream;
import org.antlr.runtime.tree.CommonTree;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

/**
 * Point d'entree en ligne de commande du compilateur While (whilec).
 */
public class Main {

    public static void main(String[] args) {
        String inputPath = null;
        String outputPath = "out.c";
        boolean dumpAst = false;
        boolean dumpSym = false;
        boolean dumpTac = false;
        boolean optimize = true;

        for (int i = 0; i < args.length; i++) {
            switch (args[i]) {
                case "-o":
                case "--output":
                    if (i + 1 >= args.length) {
                        System.err.println("Erreur : chemin manquant apres " + args[i]);
                        System.exit(1);
                    }
                    outputPath = args[++i];
                    break;
                case "--ast":
                    dumpAst = true;
                    break;
                case "--sym":
                    dumpSym = true;
                    break;
                case "--tac":
                    dumpTac = true;
                    break;
                case "--no-opt":
                    optimize = false;
                    break;
                case "-h":
                case "--help":
                    printUsage();
                    System.exit(0);
                    break;
                default:
                    if (args[i].startsWith("-")) {
                        System.err.println("Option inconnue : " + args[i]);
                        printUsage();
                        System.exit(1);
                    }
                    inputPath = args[i];
                    break;
            }
        }

        if (inputPath == null) {
            System.err.println("Erreur : aucun fichier source .while fourni.");
            printUsage();
            System.exit(1);
        }

        try {
            ANTLRFileStream input = new ANTLRFileStream(inputPath, "UTF-8");
            WhileLexer lexer = new WhileLexer(input);
            CommonTokenStream tokens = new CommonTokenStream(lexer);
            WhileParser parser = new WhileParser(tokens);

            WhileParser.program_return result = parser.program();
            if (lexer.hasLexerError() || parser.hasSyntaxError()) {
                System.err.println("Echec de la compilation : erreurs lexicales ou syntaxiques.");
                System.exit(2);
            }

            CommonTree ast = (CommonTree) result.getTree();
            if (dumpAst) {
                System.out.println("=== AST ===");
                System.out.println(AstPrinter.format(ast));
            }

            SemanticAnalyzer analyzer = new SemanticAnalyzer();
            SymbolTable symTable = analyzer.analyze(ast);
            if (dumpSym) {
                System.out.println("=== TABLE DES SYMBOLES ===");
                symTable.getFunctions().forEach(System.out::println);
                System.out.println("Symboles litteraux : " + symTable.getLiteralSymbols());
            }

            TacGenerator tacGen = new TacGenerator(symTable);
            TacProgram tacProgram = tacGen.generate(ast);

            if (optimize) {
                new TacOptimizer().optimize(tacProgram);
            }
            if (dumpTac) {
                System.out.println("=== CODE 3 ADRESSES" + (optimize ? " (OPTIMISE)" : "") + " ===");
                System.out.println(tacProgram);
            }

            CBackend backend = new CBackend();
            String cCode = backend.emit(tacProgram);
            Files.writeString(Path.of(outputPath), cCode, StandardCharsets.UTF_8);

        } catch (SemanticException se) {
            for (String err : se.getErrors()) {
                System.err.println(err);
            }
            System.exit(3);
        } catch (Exception e) {
            System.err.println("Erreur interne du compilateur : " + e.getMessage());
            System.exit(4);
        }
    }

    private static void printUsage() {
        System.out.println(
            "Usage : java -jar whilec.jar <fichier.while> [options]\n" +
            "Options :\n" +
            "  -o, --output <fichier.c>   Fichier C de sortie (defaut: out.c)\n" +
            "  --ast                      Affiche l'AST genere\n" +
            "  --sym                      Affiche la table des symboles\n" +
            "  --tac                      Affiche le code 3 adresses (TAC)\n" +
            "  --no-opt                   Desactive les optimisations TAC\n" +
            "  -h, --help                 Affiche cette aide"
        );
    }
}
