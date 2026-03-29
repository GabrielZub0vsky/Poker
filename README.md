# Poker - Three Card Stud Game Client

A Java-based Three Card Stud poker game client that communicates with a remote dealer server using a socket-based protocol.

## Overview

This project implements an automated poker player for Three Card Stud, a variant of poker where each player receives three cards. The client connects to a remote dealer server, interprets game commands, and makes intelligent betting decisions based on hand strength and visible opponent cards.

## Features

- **Socket-Based Communication**: Connects to a remote dealer server via TCP sockets
- **Game Protocol**: Implements a command-based protocol for game interactions including login, betting, status updates, and game completion
- **Card Management**: Robust `Card` class supporting standard playing card representations with values (2-14) and suits (Spades, Hearts, Clubs, Diamonds)
- **Intelligent Betting**: `BetCommand` class analyzes hand strength and makes strategic betting decisions:
  - Aggressive betting on three of a kind
  - Moderate betting on pairs
  - Conservative play with high cards (Ace/King) when opponents show weak cards
  - Fold when insufficient chips or weak hand conditions
- **Test & Production Modes**: Support for both socket-based networking and local testing via DataInputStream/DataOutputStream

## Project Structure

```
src/
├── Poker.java           # Main entry point - establishes socket connection and starts game
├── GameProtocol.java    # Handles communication protocol with dealer
├── BetCommand.java      # Parses dealer commands and determines betting strategy
└── Card.java            # Represents individual playing cards with value and suit
```

## Classes

### Poker.java
The main application class that:
- Establishes a socket connection to the remote dealer server
- Initializes input/output streams
- Creates and runs the `GameProtocol` handler

**Usage:**
```bash
java Poker <server_address> <port>
```

### GameProtocol.java
Manages the communication protocol between the player and dealer by:
- Interpreting incoming commands: `login`, `bet1`, `bet2`, `status`, `done`
- Responding to login requests with player credentials
- Delegating betting decisions to `BetCommand`
- Handling game status and completion messages

### BetCommand.java
Implements the poker strategy by:
- Parsing dealer commands to extract chip count, pot size, current bet, player cards, and visible opponent cards
- Analyzing hand strength (three of a kind, pairs, high cards)
- Returning appropriate betting amounts or fold signals
- Constants:
  - `FOLD = -1`: Signal to fold the hand
  - `TOOMUCH = 120`: Threshold above which the player folds (prevents overbetting)

### Card.java
Represents playing cards with:
- **Card Values**: 2-9, 10, Jack (11), Queen (12), King (13), Ace (14)
- **Card Suits**: Spades, Hearts, Clubs, Diamonds
- **Constructors**:
  - `Card(int value, String suit)`: Create card from numeric value and suit letter
  - `Card(String representation)`: Create card from string like "As" (Ace of Spades) or "10h" (10 of Hearts)
- **Methods**:
  - `Value()`: Returns numeric value of the card
  - `Suit()`: Returns single-letter suit representation
  - `sameValue(Card)`: Check if two cards have the same value
  - `equals(Object)`: Check card equality (value and suit)

## Game Protocol Commands

The player responds to the following dealer commands:

| Command | Response | Description |
|---------|----------|-------------|
| `login` | `<username>:<password>` | Initial authentication |
| `bet1:<chips>:<pot>:<amount>:cards:up:opcards` | `bet:<amount>` or `fold` | First betting round |
| `bet2:<chips>:<pot>:<amount>:cards:up:opcards` | `bet:<amount>` or `fold` | Second betting round |
| `status:<message>` | (printed to console) | Game status update |
| `done:<message>` | (printed to console) | Game completion |

## Betting Strategy

The player uses the following heuristics to determine bets:

1. **Three of a Kind**: Bet maximum (current bet + 10 chips)
2. **Pair**: Bet moderate amount (current bet + 5 chips)
3. **High Card (Ace/King)**: Match opponent's bet if they show no Ace/King
4. **Weak Hand**: Fold if insufficient chips or bet too high (≥120 chips)
5. **Zero Bet**: Check if everyone has weak cards

## Building and Running

### Compile
```bash
javac src/*.java
```

### Run
```bash
java -cp src/ Poker localhost 9999
```

Replace `localhost` and `9999` with your actual dealer server address and port.

## Testing

The project includes `TestPoker.java` for unit testing card parsing and game logic validation.

## Author

Gabriel Zubovsky

## License

This project is provided as-is for educational purposes.
