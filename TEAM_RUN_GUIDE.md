# Team Run Guide

1. Download or clone the project.
2. Open the project folder in IntelliJ IDEA.
3. Mark `src` as Sources Root if IntelliJ does not do it automatically.
4. Add `dependencies/antlr-4.13.2-complete.jar` as a library if IntelliJ reports ANTLR errors.
5. Run `src/compiler/Main.java`.
6. Test the valid sample: `samples/valid_sample.web`.
7. Test the invalid sample: `samples/invalid_sample.web`.
8. Run the generated Flask app:

```bat
cd generated/flask_app
python -m pip install flask
python app.py
```

9. Open:

```text
http://127.0.0.1:5000/products
```
