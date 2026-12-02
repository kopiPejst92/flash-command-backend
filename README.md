## FlashCommand: Flashcards for Learning Commands Platform 🚀

Backend application developed in **Spring Boot** for support in learning developer tools, programming languages, offerring FlashCards as form of storing the commands and options

## 🛠 Tech Stack
- **Java 21** & **Spring Boot 3.2.**
- **MapStruct** (mappping DTO <-> Entity)
- **Apache Kafka** (event publication eq.'FlashCardCreatedEvent') WIP
- **Validation API** ('jakarta.validation') WIP
- **Maven** 

## 🏗 Architectire

## 🚀 Run locally

1. Run MySQL database and Kafka server (eq. through Docker Compose)
2. Clone repository
3. Configure applicatiom properties
4. Run applicsation by command:
```bash
   mvn clean spring-boot:run
   ```

### Command Parsing (Strategy Pattern)
Input raw syntaxes are parsed into structured `CommandDTO` (with Arguments) objects using **Strategy Pattern** :
- `Command Parser` defines the contract (`supports()` and `parse()`), so the strategies are interchangeable
- Concrete implementations (such as `CLICommandParser`etc.) encapsulate parsing logic depending on input format
- Context `MasterCommandParser` resolves matching between `CommandParser` and concrete strategy without modification of inner logic
