# Spongebob Maze (Java)

A small Java/Swing maze game. Guide the explorer through ASCII mazes, pick up Krabby Patties, dodge enemies, and reach the finish.

## What’s in the repo

- `src/` — Java source files
- `bin/` — compiled classes
- `mazes/` — text files for levels
- `assets/` — images (sprites/placeholders)

## How to run

From the project root:

```bash
# Compile
javac -d bin src/*.java

# Run
java -cp bin MazeProject
```

Notes:
- Run from the project root so the game can find files in `assets/` and `mazes/`.
- JDK 8+ is fine.

## Controls

- A / Left Arrow — rotate left
- D / Right Arrow — rotate right
- W / Up Arrow — move forward (in the direction you’re facing)

## Level/maze basics

Each level is an ASCII text file in `mazes/` with equal-length rows (a rectangle). The loader expects at least one `E` and one `F`.

Legend:
- `#` — wall
- space — open tile
- `E` — explorer start
- `F` — finish
- `P` — portal (random teleport on contact in later levels)
- `K` — Krabby Patty
- `O` — Plankton (enemy)
- `D` — Flying Dutchman (enemy)

Tips:
- Keep the outer border walls as `#`.
- All rows must be the same length.
- Include exactly one `E` and one `F`.

### Example (small) maze

```txt
########
#E   K #
# #### #
#   P  #
#  O  F#
########
```

## Adding/changing levels

This project looks for three levels by default: `mazes/maze1.txt`, `mazes/maze2.txt`, and `mazes/maze3.txt`.

- To change a level, edit the corresponding `mazes/mazeN.txt` and re-run.
- To add a new level (e.g., `maze4.txt`):
  1) Create `mazes/maze4.txt` with a valid rectangular maze.
  2) Open `src/MazeProject.java` and add a new case in the level switch to load `"mazes/maze4.txt"` when advancing past level 3. (Or refactor the level loading to read from a list.)

The loader will also prepend `mazes/` if you pass a bare file name, so `"maze2.txt"` works too.

## Assets

Images are expected in `assets/`. If some sprite files are missing, the game falls back to `assets/blank.png` in a few places so it still runs.

Suggested files:
- character: `assets/characterUp.png`, `assets/characterRight.png`, `assets/characterDown.png`, `assets/characterLeft.png`
- plankton: `assets/planktonUp.png`, `assets/planktonRight.png`, `assets/planktonDown.png`, `assets/planktonLeft.png`
- dutchman: `assets/dutchmanUp.png`, `assets/dutchmanRight.png`, `assets/dutchmanDown.png`, `assets/dutchmanLeft.png`
- items: `assets/finish.png`, `assets/portal.png`, `assets/krabbypatty.png`
- placeholder: `assets/blank.png`

## Troubleshooting

- Crash on start: check your maze file is rectangular and contains both `E` and `F`.
- Missing sprites: confirm you’re running from the project root and that image files exist in `assets/`.
- Can’t find a maze: verify `mazes/maze1.txt` exists.

## Structure

```
Maze Project/
  assets/
  bin/
  mazes/
  src/
    Explorer.java
    FlyingDutchman.java
    KrabbyPatty.java
    Location.java
    MazeElement.java
    MazeProject.java
    Plankton.java
    Portal.java
```
