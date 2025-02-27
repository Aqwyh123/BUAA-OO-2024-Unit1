import java.math.BigInteger;

public class Parser {
    private final Lexer lexer;

    public Parser(Lexer lexer) {
        this.lexer = lexer;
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
        boolean isPositive = getSign();
        if (lexer.peek().getType() == Token.Type.VAR) {
            return parseVariableFactor(isPositive);
        } else if (lexer.peek().getType() == Token.Type.LPAREN) {
            return parseExpressionFactor(isPositive);
        } else {
            return parseNumberFactor(isPositive);
        }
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

    private boolean getSign() {
        if (lexer.peek().getType() == Token.Type.ADD) {
            lexer.next();
            return true;
        } else if (lexer.peek().getType() == Token.Type.SUB) {
            lexer.next();
            return false;
        }
        return true;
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
}
