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

    @Override
    public String toString() {
        if (exponent.equals(BigInteger.ONE)) {
            return (isPositive ? "(" : "-(") + this.expression.toString() + ")";
        } else {
            return (isPositive ? "(" : "-(") + this.expression.toString() + ")^" + exponent;
        }
    }
}
