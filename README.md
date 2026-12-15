# Wordle in Java

A command-line version of the word game Wordle, written in Java. You pick a puzzle number, then have six tries to guess the hidden five-letter word. After each guess, every letter is colored in the terminal:

- **Green**: right letter, right spot
- **Yellow**: the letter is in the word, but in a different spot
- **Red**: the letter is not in the word

Guesses are checked against a dictionary of 12,972 valid words, and the answers come from a list of 2,315 puzzle words.

## Running it

You need a Java JDK (version 11 or newer). From the project folder:

```bash
javac -d out src/*.java
java -cp out Main
```

Run it from the project folder, because the game reads `answers.txt` and `dictionary.txt` from the current directory.

## How it's built

| Class | What it does |
|---|---|
| `Main` | Runs the game loop: picks the puzzle, reads guesses, reports the result |
| `WordleGame` | Holds the answer and a 6×5 grid of guesses, scores each guess, and tracks win/loss |
| `WordleLetter` | One letter of a guess and its color, with ANSI color output for the terminal |
| `WordBank` | Loads puzzle answers and checks guesses against the dictionary |
| `Tester` | Manual checks for `WordBank` and `WordleLetter` |

## Background

Built in November 2023 as a lab for a programming course at the University of Texas at El Paso. The course provided the method signatures and word lists; the game logic is my own implementation.
