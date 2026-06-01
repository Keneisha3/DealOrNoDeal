# Deal Or No Deal

A Java Swing version of the game show *Deal or No Deal*, built as a programming
project. The player is welcomed in the console, reads the instructions, then
picks one of 23 briefcases in a pop-up window.

## Requirements

- Java (JDK) 8 or newer

## How to run

From inside the project folder (so the briefcase images load correctly):

```bash
javac -d bin src/DealOrNoDeal.java
java -cp bin DealOrNoDeal
```

> The briefcase images are loaded by relative path (`briefcases (1).jpg` …),
> so the program must be run from this folder or the pictures won't show.

## Project structure

- `src/DealOrNoDeal.java` — the game source code
- `briefcases (1..23).jpg` — the 23 briefcase images
