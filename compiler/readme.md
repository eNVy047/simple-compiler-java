# 🚀 Simple Modular Compiler

This project implements a modular compiler pipeline including a Lexer, Parser, TAC Generator, and DAG Optimizer.

## 📁 Project Structure
- `compiler/`: Source code directory.
- `compiler/class/`: Compiled `.class` files.

## 🔨 How to Run

### 1. Compile the code
Run the following command from the project root directory:
```bash
javac -d compiler/class compiler/*.java
```


### 2. Run the Compiler
Once compiled, you can run the main compiler using this command:
```bash
java -cp compiler/class compiler.MainCompiler
```

## 📝 Components
- **Lexer**: Tokenizes the input string.
- **Parser**: Builds an Abstract Syntax Tree (AST).
- **TAC Generator**: Generates Three-Address Code from the AST.
- **DAG Optimizer**: Performs Common Subexpression Elimination (CSE).
- **Main Compiler**: Orchestrates the entire process.



### Run the Compiler
Once compiled, you can run the main compiler using this command:
```bash
javac -d compiler/class compiler/*.java && java -cp compiler/class compiler.MainCompiler
```