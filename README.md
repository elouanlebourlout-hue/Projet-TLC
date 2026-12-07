# Projet TLC — Compilateur While (`whilec`)

Compilateur du langage **While** vers **C99**, produisant des exécutables natifs via `gcc`.

## Structure du dépôt

- [`rendu_TLC_ROULLE/rendu_TLC_ROULLE/`](rendu_TLC_ROULLE/rendu_TLC_ROULLE/) : code source complet du compilateur, runtime C, tests et documentation
  - `grammar/While.g` : grammaire ANTLR 3.5.3 décorée pour la génération d'AST
  - `src/main/java/fr/esir/tlc/whilec/` : point d'entrée CLI, visiteur AST, analyse sémantique (2 passes), génération & optimisation TAC, backend C99
  - `runtime/` : bibliothèque runtime C (`while_runtime.h`, `while_runtime.c`)
  - `tests/` : 8 programmes valides, 8 programmes invalides et script automatisé `run_tests.sh`
  - `docs/` :
    - `Documentation_utilisateur_While.docx`
    - `Rapport_projet_TLC.docx`
  - [`README.md`](rendu_TLC_ROULLE/rendu_TLC_ROULLE/README.md) : guide détaillé du compilateur
- `rendu_TLC_ROULLE.zip` : archive de rendu

## Prérequis

- **Java 17+** (`java`, `javac`)
- **Apache Maven 3.8+** (`mvn`)
- **GCC** (`gcc` avec support C99)

## Démarrage rapide

```bash
cd rendu_TLC_ROULLE/rendu_TLC_ROULLE
mvn package
```

Cette commande génère le lexer/parser ANTLR 3.5.3, compile le projet Java et crée le JAR autonome `target/whilec.jar`.

### Compiler et exécuter un programme While

**Linux / macOS / Git Bash :**
```bash
./compile.sh tests/valid/arith.while -o arith
./arith 7 3
# 10
# 4
# 21
```

**Windows (PowerShell) :**
```powershell
java -jar target\whilec.jar tests\valid\arith.while -o arith.c
gcc -std=c99 -O2 -Wall -Wextra -Iruntime arith.c runtime\while_runtime.c -o arith.exe
.\arith.exe 7 3
```
*(Si un environnement Conda est actif et entre en conflit avec les DLL de MSYS2, exécuter d'abord `$env:PATH = "C:\msys64\ucrt64\bin;$env:PATH"`.)*

### Options principales de `whilec`

| Option | Rôle |
| :--- | :--- |
| `-o, --output <nom>` | Fichier de sortie |
| `--ast` | Affiche l'AST généré |
| `--sym` | Affiche la table des symboles |
| `--tac` | Affiche le code 3 adresses (TAC) |
| `--no-opt` | Désactive les optimisations peephole |
| `--keep-c` *(via `compile.sh`)* | Conserve le fichier `.c` généré |

## Lancer les tests

Depuis `rendu_TLC_ROULLE/rendu_TLC_ROULLE/` (Bash) :
```bash
./tests/run_tests.sh
```
