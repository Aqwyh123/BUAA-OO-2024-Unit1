import java.math.BigInteger;

public class TriangleFactor implements Factor {
    private final boolean isPositive;
    private final String name;
    private final Expression argument;
    private final BigInteger exponent;

    public TriangleFactor(boolean isPos, String name, Expression argument, BigInteger exponent) {
        this.isPositive = isPos;
        this.name = name;
        this.argument = argument;
        this.exponent = exponent;
    }

    public boolean isPositive() {
        return isPositive;
    }

    public String getName() {
        return name;
    }

    public Expression getArgument() {
        return argument;
    }

    public BigInteger getExponent() {
        return exponent;
    }

    @Override
    public String toString() {
        return (isPositive ? name : "-" + name) + "(" + argument + ")" + "^" + exponent;
    }
}
