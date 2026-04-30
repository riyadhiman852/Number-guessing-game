# Guess The Number Game

This project is a simple Java Swing based Guess The Number game created for internship practice in Java development.

## Features

- Random number generation from `1` to `100`
- Graphical user interface built with Swing
- User input with validation
- Hints for higher or lower guesses
- Limited attempts in each round
- Multiple rounds
- Score calculation based on how quickly the user guesses correctly
- Restart button to play again

## Rules

- The computer picks a random number between `1` and `100`
- You get `7` attempts in each round
- The game runs for `3` rounds
- If you guess correctly earlier, you get more points

## Project Structure

```text
src/com/numbergame/
  Main.java
```

## Project Type

- Desktop GUI application
- Built using Java Swing

## How to Run

Compile:

```powershell
javac -d out (Get-ChildItem -Recurse -Filter *.java | ForEach-Object { $_.FullName })
```

Run:

```powershell
java -cp out com.numbergame.Main
```

## Scoring

- Correct guess on 1st attempt: `70` points
- Correct guess on 2nd attempt: `60` points
- Correct guess on 3rd attempt: `50` points
- Correct guess on 4th attempt: `40` points
- Correct guess on 5th attempt: `30` points
- Correct guess on 6th attempt: `20` points
- Correct guess on 7th attempt: `10` points

This keeps the project fun, easy to understand, and suitable for beginner Java GUI practice.
