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
    public String toString() {
        return (isPositive ? "(" : "-(") + this.expression.toString() + ")^" + exponent;
    }
}
