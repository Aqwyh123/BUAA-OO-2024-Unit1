import java.math.BigInteger;

public class NumberFactor implements Factor {
    private final BigInteger value;

    public NumberFactor(BigInteger value) {
        this.value = value;
    }

    @Override
    public String toString() {
        return value.toString();
    }
}
