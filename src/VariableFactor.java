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

    public boolean isPositive() {
        return isPositive;
    }

    public String getVariable() {
        return name;
    }

    public BigInteger getExponent() {
        return exponent;
    }

    @Override
    public String toString() {
        return (isPositive ? name : "-" + name) + "^" + exponent;
    }
}
