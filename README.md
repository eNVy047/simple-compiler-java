# SimpleGravityCompiler

SimpleGravityCompiler is a beginner-friendly, modular mini-compiler built in Java for educational purposes. It processes a custom language called **GravityLang**.

## Features
- **Lexical Analysis**: Custom lexer to convert source code into tokens.
- **Syntax Analysis**: Parser that understands variable declarations and basic arithmetic.
- **Symbol Table**: Manages variable values during execution.
- **Educational Design**: Minimalistic code with no external dependencies.

## GravityLang Syntax
Currently, GravityLang supports integer declarations and addition:
```java
int x = 10;
int y = 20;
int z = x + y;
```

## How to Run

### Interactive Lexer (New!)
To test the token generation interactively:
1. Compile: `javac Lexer.java Token.java`
2. Run: `java Lexer`
3. Enter code like `int x = 10;` to see tokens.

### Full Compiler
To compile and run the full project:

1. **Navigate to the project directory**:
   ```bash
   cd "/Users/narayanverma/Documents/compiler design/SimpleGravityCompiler"
   ```

2. **Compile the Java files**:
   ```bash
   javac *.java
   ```

3. **Run the compiler**:
   ```bash
   java SimpleGravityCompiler
   ```

## Project Structure
- `Token.java`: Defines the building blocks (tokens).
- `Lexer.java`: Converts code into a list of tokens.
- `Parser.java`: Executes logic based on tokens.
- `SimpleGravityCompiler.java`: The main entry point.
