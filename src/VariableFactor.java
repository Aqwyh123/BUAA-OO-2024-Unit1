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

    public String getName() {
        return name;
    }

    public BigInteger getExponent() {
        return exponent;
    }

    @Override
    public Factor clone() {
        return new VariableFactor(isPositive, name, exponent);
    }

    @Override
    public String toString() {
        return (isPositive ? name : "-" + name) + "^" + exponent;
    }

    @Override
    public Term differentiate(String variable) {
        Term differentiate = new Term();
        if (exponent.equals(BigInteger.ZERO)) {
            differentiate.addFactor(new NumberFactor(BigInteger.ZERO));
        } else if (name.equals(variable)) {
            differentiate.addFactor(new NumberFactor(exponent));
            BigInteger newExponent = exponent.subtract(BigInteger.ONE);
            differentiate.addFactor(new VariableFactor(isPositive, name, newExponent));
        } else {
            differentiate.addFactor(new NumberFactor(BigInteger.ZERO));
        }
        return differentiate;
    }
}
