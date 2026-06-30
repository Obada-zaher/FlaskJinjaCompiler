# Flask Jinja Compiler

This project is a mini compiler for a simplified Flask/Jinja/HTML/CSS language.

It performs:

- Lexical Analysis
- Syntax Analysis
- AST Construction
- Symbol Table Construction
- Semantic Analysis
- Code Generation

The generated output is a runnable Flask web app with product pages and navigation.

## Project Structure

- `src/compiler`: main compiler source code, including AST, visitor, symbol table, semantic analysis, and code generation.
- `src/antlr`: generated ANTLR Java lexer/parser files.
- `grammars`: ANTLR grammar files, `WebLangLexer.g4` and `WebLangParser.g4`.
- `samples`: valid and invalid `.web` files for testing.
- `dependencies`: required external jar files, including `antlr-4.13.2-complete.jar`.
- `generated/flask_app`: generated Flask application output.

## Requirements

- Java JDK
- IntelliJ IDEA
- ANTLR jar included in `dependencies`
- Python
- Flask

## Run the Compiler in IntelliJ

1. Open the project folder in IntelliJ IDEA.
2. Mark `src` as Sources Root if needed.
3. Add `dependencies/antlr-4.13.2-complete.jar` as a library if needed.
4. Run `src/compiler/Main.java`.

## Test the Valid Sample

Run `Main.java` with:

```text
samples/valid_sample.web
```

Expected result:

- Parsing success
- AST printed
- Symbol Table printed
- Semantic Analysis success
- Flask app generated

## Test the Invalid Sample

Run `Main.java` with:

```text
samples/invalid_sample.web
```

Expected result:

- Semantic errors printed
- Code generation skipped

## Run the Generated Flask App

```bat
cd generated/flask_app
python -m pip install flask
python app.py
```

Open:

[http://127.0.0.1:5000/products](http://127.0.0.1:5000/products)

## Generated Web App Features

- Products list
- Add product
- Product details
- Delete product
- Navigation
- CSS styling

## Generated Output Files

- `generated/flask_app/app.py`
- `generated/flask_app/templates/base.html`
- `generated/flask_app/templates/products.html`
- `generated/flask_app/templates/product_details.html`
- `generated/flask_app/templates/add_product.html`
- `generated/flask_app/static/style.css`

## Troubleshooting

Problem: `org.antlr.v4.runtime` not found

Solution: add `dependencies/antlr-4.13.2-complete.jar` as an IntelliJ library.

Problem: `--enable-preview` error

Solution: remove `--enable-preview` from IntelliJ compiler and run settings.

Problem: restricted native access warnings in IntelliJ

You may see warnings like:

```text
WARNING: A restricted method in java.lang.System has been called
WARNING: java.lang.System::load has been called by com.intellij.rt.execution.application.AppMainV2
WARNING: Use --enable-native-access=ALL-UNNAMED to avoid a warning
```

These warnings usually appear when running with very new JDK versions such as JDK 24 or JDK 25 through IntelliJ IDEA. They come from IntelliJ's Java launcher/native library loading, not from this compiler project, and they are not Lexer, Parser, AST, Symbol Table, Semantic Analysis, or Code Generation errors.

Recommended IntelliJ solution:

1. Open the Run Configuration for `Main`.
2. Choose `Modify options`.
3. Enable `Add VM options`.
4. Add:

```text
--enable-native-access=ALL-UNNAMED
```

Alternative solution: use JDK 21 LTS instead of JDK 24/25 for cleaner console output.

Problem: Flask not found

Solution:

```bat
python -m pip install flask
```

Problem: `generated` folder not updated

Solution: run `Main.java` again and make sure Semantic Analysis has no errors.
