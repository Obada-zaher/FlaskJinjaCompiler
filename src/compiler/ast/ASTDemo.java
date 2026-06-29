package compiler.ast;

public class ASTDemo {
    public static PythonProgramNode createPythonDemoAst() {
        PythonProgramNode program = new PythonProgramNode(1);

        program.addChild(new ImportNode("flask", "Flask", 1));
        program.addChild(new FlaskAppNode("app", "__name__", 2));

        AssignmentNode productsAssignment = new AssignmentNode("products", 3);
        ListNode productsList = new ListNode(3);
        productsList.addChild(createProductDict("Laptop", "1000", 4));
        productsList.addChild(createProductDict("Phone", "500", 5));
        productsAssignment.addChild(productsList);
        program.addChild(productsAssignment);

        RouteNode route = new RouteNode("/products", "products_page", 7);
        FunctionNode function = new FunctionNode("products_page", 8);
        ReturnNode returnNode = new ReturnNode(9);
        FunctionCallNode renderTemplate = new FunctionCallNode("render_template", 9);
        renderTemplate.addChild(new LiteralNode("\"products.html\"", 9));

        KeyValueNode productsArgument = new KeyValueNode("products", 9);
        productsArgument.addChild(new VariableNode("products", 9));
        renderTemplate.addChild(productsArgument);
        returnNode.addChild(renderTemplate);
        function.addChild(returnNode);
        route.addChild(function);
        program.addChild(route);

        return program;
    }

    public static TemplateProgramNode createTemplateDemoAst() {
        TemplateProgramNode program = new TemplateProgramNode(1);

        HtmlElementNode html = new HtmlElementNode("html", 1);
        HtmlElementNode head = new HtmlElementNode("head", 2);
        HtmlElementNode title = new HtmlElementNode("title", 3);
        title.addChild(new HtmlTextNode("Products", 3));

        CssBlockNode cssBlock = new CssBlockNode(4);
        CssRuleNode productRule = new CssRuleNode(".product", 5);
        productRule.addChild(new CssDeclarationNode("color", "blue", 6));
        productRule.addChild(new CssDeclarationNode("margin", "10px", 7));
        cssBlock.addChild(productRule);

        head.addChild(title);
        head.addChild(cssBlock);

        HtmlElementNode body = new HtmlElementNode("body", 10);
        HtmlElementNode div = new HtmlElementNode("div", 11);
        div.addChild(new HtmlAttributeNode("class", "container", 11));

        HtmlElementNode h1 = new HtmlElementNode("h1", 12);
        h1.addChild(new HtmlTextNode("Product List", 12));

        HtmlElementNode ul = new HtmlElementNode("ul", 13);
        JinjaForNode loop = new JinjaForNode("product", "products", 14);
        HtmlElementNode li = new HtmlElementNode("li", 15);
        li.addChild(new JinjaExpressionNode("product.name", 15));
        loop.addChild(li);
        ul.addChild(loop);

        JinjaIfNode ifNode = new JinjaIfNode("products", 18);
        HtmlElementNode availableText = new HtmlElementNode("p", 19);
        availableText.addChild(new HtmlTextNode("Products Available", 19));
        ifNode.addChild(availableText);
        ifNode.addChild(new HtmlTextNode("else: No products available", 20));

        div.addChild(h1);
        div.addChild(ul);
        div.addChild(ifNode);
        body.addChild(div);

        html.addChild(head);
        html.addChild(body);
        program.addChild(html);

        return program;
    }

    public static void printDemoTrees() {
        System.out.println("Demo Python AST tree:");
        createPythonDemoAst().printTree();
        System.out.println();

        System.out.println("Demo Template AST tree:");
        createTemplateDemoAst().printTree();
        System.out.println();
    }

    private static DictNode createProductDict(String name, String price, int lineNumber) {
        DictNode product = new DictNode(lineNumber);

        KeyValueNode namePair = new KeyValueNode("name", lineNumber);
        namePair.addChild(new LiteralNode("\"" + name + "\"", lineNumber));

        KeyValueNode pricePair = new KeyValueNode("price", lineNumber);
        pricePair.addChild(new LiteralNode(price, lineNumber));

        product.addChild(namePair);
        product.addChild(pricePair);
        return product;
    }
}
