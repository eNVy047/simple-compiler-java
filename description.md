# File Descriptions

Each file in the **SimpleGravityCompiler** project plays a specific role in the compilation and execution pipeline.

### 1. Token.java
- **Purpose**: Defines what constitutes a "word" or "symbol" in GravityLang.
- **Contents**: 
    - `type` (String): Describes the category (e.g., "KEYWORD", "OPERATOR").
    - `value` (String): The actual text (e.g., "int", "+").

### 2. Lexer.java
- **Purpose**: Performs Lexical Analysis (the first phase of a compiler).
- **Functionality**: It reads the raw string of code character by character and groups them into `Token` objects. For example, it sees '1', '0' and groups them into a `NUMBER` token with value `"10"`.

### 3. Parser.java
- **Purpose**: Performs Syntax Analysis and Execution.
- **Functionality**:
    - It ensures the tokens follow the correct order (e.g., you can't have `int = 10 x;`).
    - It uses a **Symbol Table** (a `Map<String, Integer>`) to keep track of variable values.
    - It performs calculations like additions.

### 4. SimpleGravityCompiler.java
- **Purpose**: The "Orchestrator".
- **Functionality**: It contains the `main` method. It takes a string of GravityLang code, feeds it to the Lexer, takes the resulting tokens, feeds them to the Parser, and finally prints the results.
