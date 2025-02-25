import java.math.BigInteger;

public class VariableFactor implements Factor {
    private final boolean isPositive;
    private final String name;
    private final BigInteger exponent;

    public VariableFactor(boolean isPositive, String name, BigInteger exponent) {
        this.isPositive = isPositive;
        this.name = name;
        this.exponent = exponent;
    }

    @Override
    public String toString() {
        if (exponent.equals(BigInteger.ONE)) {
            return isPositive ? name : "-" + name;
        } else {
            return (isPositive ? name : "-" + name) + "^" + exponent;
        }
    }
}
