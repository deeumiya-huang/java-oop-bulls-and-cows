# Bulls and Cows: Object-Oriented Java Implementation
***

## Project Overview
This project is a Java-based implementation of the classic logic game **Bulls and Cows**. The application supports multiple player types, including **interactive human players**, **file-based players**, and three levels of **AI players**.(Note: These are implemented via rule-based logic rather than Machine Learning models—no GPUs required! lol)
***

## How to play
* Choose two types of player for each game, then the game will start!
* The core objective is to guess the opponent's 4-digit secret code (no repeating digits) within seven attempts.
## Demo
![Demo](docs/demo.gif)
***

## Features
*   **Diverse Player Modes**: Support for Human vs. Computer and Computer vs. Computer matchups.
*   **AI Difficulty Levels**:
    *   **Easy AI**: Generates random valid codes with no strategy.
    *   **Medium AI**: Randomly guesses but remembers past moves to avoid duplicates.
    *   **Hard AI (Consistency Strategy)**: Uses an intelligent pruning algorithm. It maintains a list of all possible candidates and eliminates codes that are inconsistent with previous "Bulls & Cows" feedback.
*   **File Integration**:
    *   **Input**: Read secret codes and guess sequences from a text file.
    *   **Output**: Save comprehensive game logs, including every guess, results per round, and the final winner to a `.txt` file.
*   **Validation**: Integrated error handling to ensure all manual and file-based inputs are 4-digit unique numerical sequences.

## Architecture & Design
This project emphasizes **Object-Oriented Programming (OOP)** principles to promote code reuse and maintainability:

*   **Inheritance**: Utilizes an abstract `Player` class as a blueprint for `HumanPlayer`, `AIPlayer`, and `FilePlayer`.
*   **Encapsulation**: Game engine logic is decoupled from individual player implementations.
*   **Design Patterns**: The Hard AI utilizes a consistency strategy that acts similarly to a filtering pattern.

The initial design was planned using **PlantUML**. The diagram source can be found in `docs/` directory.

***
## Author
* **Ching-shing (Deeumiya) Huang** 

## License
This project is licensed under the MIT License