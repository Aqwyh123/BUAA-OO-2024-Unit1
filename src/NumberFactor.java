import java.math.BigInteger;

public class NumberFactor implements Factor {
    private final BigInteger value;

    public NumberFactor(BigInteger value) {
        this.value = value;
    }

    public BigInteger getValue() {
        return value;
    }

    @Override
    public Factor clone() {
        return new NumberFactor(value);
    }

    @Override
    public String toString() {
        return value.toString();
    }

    @Override
    public Term differentiate(String variable) {
        Term derivative = new Term();
        derivative.addFactor(new NumberFactor(BigInteger.ZERO));
        return derivative;
    }
}
