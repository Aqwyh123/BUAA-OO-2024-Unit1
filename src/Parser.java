import java.math.BigInteger;
import java.util.ArrayList;

public class Parser {
    private final Lexer lexer;

    public Parser(String input) {
        this.lexer = new Lexer(input);
    }

    // +/- is handled by parseTerm
    public Expression parseExpression() {
        Expression expression = new Expression();
        do {
            expression.addTerm(parseTerm());
        } while (lexer.peek().getType() == Token.Type.ADD ||
                lexer.peek().getType() == Token.Type.SUB);
        return expression;
    }

    // +/- is handled by parseFactor
    private Term parseTerm() {
        Term term = new Term();
        term.addFactor(parseFactor());
        while (lexer.peek().getType() == Token.Type.MUL) {
            lexer.next();
            term.addFactor(parseFactor());
        }
        return term;
    }

    private Factor parseFactor() {
        boolean isPositive = true;
        if (lexer.peek().getType() == Token.Type.ADD) {
            lexer.next();
        } else if (lexer.peek().getType() == Token.Type.SUB) {
            lexer.next();
            isPositive = false;
        }
        if (lexer.peek().getType() == Token.Type.NUM) {
            return parseNumberFactor(isPositive);
        } else if (lexer.peek().getType() == Token.Type.VAR) {
            return parseVariableFactor(isPositive);
        } else if (lexer.peek().getType() == Token.Type.LPAREN) {
            return parseExpressionFactor(isPositive);
        } else if (lexer.peek().getType() == Token.Type.TRI) {
            return parseTriangleFactor(isPositive);
        } else if (lexer.peek().getType() == Token.Type.FUNC) {
            return parseFunctionFactor(isPositive);
        } else if (lexer.peek().getType() == Token.Type.DIFF) {
            return parseDifferentialFactor(isPositive);
        }
        return null;
    }

    private NumberFactor parseNumberFactor(boolean isPositive) {
        String number = (isPositive ? "" : "-") + lexer.peek().getContent();
        NumberFactor numberFactor = new NumberFactor(new BigInteger(number));
        lexer.next();
        return numberFactor;
    }

    private VariableFactor parseVariableFactor(boolean isPositive) {
        Token name = lexer.peek();
        lexer.next();
        return new VariableFactor(isPositive, name.getContent(), getExponent());
    }

    private ExpressionFactor parseExpressionFactor(boolean isPositive) {
        lexer.next(); // skip LPAREN
        Expression expression = parseExpression();
        lexer.next(); // skip RPAREN
        return new ExpressionFactor(isPositive, expression, getExponent());
    }

    private TriangleFactor parseTriangleFactor(boolean isPositive) {
        final Token name = lexer.peek();
        lexer.next();
        lexer.next(); // skip LPAREN
        Expression expression = parseExpression();
        lexer.next(); // skip RPAREN
        return new TriangleFactor(isPositive, name.getContent(), expression, getExponent());
    }

    private FunctionFactor parseFunctionFactor(boolean isPositive) {
        String name = lexer.peek().getContent();
        lexer.next();
        if (lexer.peek().getType() == Token.Type.LBRACE) {
            lexer.next(); // skip LBRACE
            final int index = Integer.parseInt(lexer.peek().getContent());
            lexer.next();
            lexer.next(); // skip RBRACE
            return new FunctionFactor(isPositive, name, index, getArguments());
        } else if (lexer.peek().getType() == Token.Type.LPAREN) {
            return new FunctionFactor(isPositive, name, getArguments());
        }
        return null;
    }

    private DifferentialFactor parseDifferentialFactor(boolean isPositive) {
        final String variable = lexer.peek().getContent().substring(1);
        lexer.next();
        lexer.next(); // skip LPAREN
        Expression expression = parseExpression();
        lexer.next(); // skip RPAREN
        return new DifferentialFactor(isPositive, variable, expression);
    }

    private BigInteger getExponent() {
        if (lexer.peek().getType() == Token.Type.POW) {
            lexer.next();
            if (lexer.peek().getType() == Token.Type.ADD) {
                lexer.next();
            }
            BigInteger exponent = new BigInteger(lexer.peek().getContent());
            lexer.next();
            return exponent;
        }
        return BigInteger.ONE;
    }

    private ArrayList<Factor> getArguments() {
        lexer.next(); // skip LPAREN
        ArrayList<Factor> arguments = new ArrayList<>();
        while (lexer.peek().getType() != Token.Type.RPAREN) {
            arguments.add(parseFactor());
            if (lexer.peek().getType() == Token.Type.COMMA) {
                lexer.next();
            }
        }
        lexer.next(); // skip RPAREN
        return arguments;
    }
}
