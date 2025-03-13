import java.math.BigInteger;

public class ExpressionFactor implements Factor {
    private final boolean isPositive;
    private final Expression expression;
    private final BigInteger exponent;

    public ExpressionFactor(boolean isPositive, Expression expression, BigInteger exponent) {
        this.isPositive = isPositive;
        this.expression = expression;
        this.exponent = exponent;
    }

    public boolean isPositive() {
        return isPositive;
    }

    public Expression getExpression() {
        return expression;
    }

    public BigInteger getExponent() {
        return exponent;
    }

    @Override
    public Factor clone() {
        return new ExpressionFactor(isPositive, expression.clone(), exponent);
    }

    @Override
    public String toString() {
        return (isPositive ? "(" : "-(") + this.expression.toString() + ")^" + exponent;
    }

    @Override
    public Term differentiate(String variable) {
        Term derivative = new Term();
        if (exponent.equals(BigInteger.ZERO)) {
            derivative.addFactor(new NumberFactor(BigInteger.ZERO));
        } else {
            derivative.addFactor(new NumberFactor(exponent));
            BigInteger outerExp = exponent.subtract(BigInteger.ONE);
            derivative.addFactor(new ExpressionFactor(isPositive, expression.clone(), outerExp));
            Expression innerExpr = expression.differentiate(variable);
            derivative.addFactor(new ExpressionFactor(true, innerExpr, BigInteger.ONE));
        }
        return derivative;
    }
}
