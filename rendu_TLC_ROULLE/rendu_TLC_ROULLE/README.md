# Compilateur While (`whilec`) — Projet TLC

Compilateur complet du langage **While** vers **C99**, générant des exécutables natifs via `gcc`.

## Hiérarchie du projet

```text
rendu_TLC_ROULLE/
├── grammar/
│   └── While.g                  # Grammaire ANTLR 3 décorée pour la génération de l'AST
├── src/
│   └── main/
│       ├── antlr3/.../While.g   # Copie utilisée par le plugin Maven ANTLR 3.5.3
│       └── java/fr/esir/tlc/whilec/
│           ├── Main.java        # Point d'entrée CLI
│           ├── ast/             # Patron Visiteur (AstVisitor) et afficheur (AstPrinter)
│           ├── semantic/        # Table des symboles et analyseur sémantique 2 passes
│           ├── tac/             # Code 3 adresses (TAC), générateur et optimiseur peephole
│           └── backend/         # Générateur de code C99 (CBackend)
├── runtime/
│   ├── while_runtime.h          # En-tête de la bibliothèque runtime While
│   └── while_runtime.c          # Implémentation (arène mémoire, arbres, parseur CLI, pretty-printer)
├── tests/
│   ├── valid/                   # 8 programmes While valides
│   ├── invalid/                 # 8 programmes While invalides (syntaxe et sémantique)
│   └── run_tests.sh             # Script de validation automatisée
├── docs/
│   ├── Documentation_utilisateur_While.docx
│   └── Rapport_projet_TLC.docx
├── compile.sh                   # Script de compilation complet (.while -> exécutable)
├── pom.xml                      # Configuration Maven (Java 17 + ANTLR 3.5.3)
└── README.md
```

## Prérequis

- **Java 17+** (`java`, `javac`)
- **Apache Maven 3.8+** (`mvn`)
- **GCC** (`gcc` supportant C99)

## Compiler le compilateur

```bash
mvn package
```

Cette commande génère automatiquement le lexer/parser ANTLR 3.5.3 à partir de `While.g`, compile les sources Java et produit le JAR autonome `target/whilec.jar`.

## Compiler et exécuter un programme While

```bash
./compile.sh tests/valid/arith.while -o arith
./arith 7 3
# 10
# 4
# 21
```

### Options de compilation

| Option | Rôle |
| :--- | :--- |
| `-o, --output <nom>` | Nom de l'exécutable généré (défaut : `a.out`) |
| `--ast` | Affiche l'AST généré |
| `--sym` | Affiche la table des symboles |
| `--tac` | Affiche le code 3 adresses (TAC) |
| `--no-opt` | Désactive les optimisations peephole sur le TAC |
| `--keep-c` | Conserve le fichier `.c` intermédiaire |

## Lancer la suite de tests

```bash
./tests/run_tests.sh
```
