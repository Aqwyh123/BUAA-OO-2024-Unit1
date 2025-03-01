import java.math.BigInteger;

public class Monomial implements Cloneable {
    private final BigInteger coefficient;
    private final String variable;
    private final BigInteger degree;

    public Monomial(BigInteger coefficient, String variable, BigInteger degree) {
        this.coefficient = coefficient;
        this.variable = variable;
        this.degree = degree;
    }

    @Override
    public Monomial clone() {
        return new Monomial(coefficient, variable, degree);
    }

    @Override
    public String toString() {
        BigInteger one = BigInteger.ONE;
        BigInteger zero = BigInteger.ZERO;
        boolean hasSign = coefficient.compareTo(zero) < 0;
        boolean hasCoefficient = !coefficient.abs().equals(one) || degree.equals(zero);
        boolean hasVariable = !degree.equals(zero);
        boolean hasDegree = !degree.equals(zero) && !degree.equals(one);
        StringBuilder sb = new StringBuilder();
        sb.append(hasSign ? "-" : "");
        sb.append(hasCoefficient ? coefficient.abs() : "");
        if (hasVariable) {
            sb.append(hasCoefficient ? "*" + variable : variable);
            sb.append(hasDegree ? "^" + degree : "");
        }
        return sb.toString();
    }

    public BigInteger getCoefficient() {
        return coefficient;
    }

    public boolean canAdd(Monomial monomial) {
        return degree.equals(BigInteger.ZERO) && monomial.degree.equals(BigInteger.ZERO) ||
                variable.equals(monomial.variable) && degree.equals(monomial.degree);
    }

    public Monomial add(Monomial monomial) {
        assert canAdd(monomial);
        return new Monomial(coefficient.add(monomial.coefficient), variable, degree);
    }

    public Monomial negate() {
        return new Monomial(coefficient.negate(), variable, degree);
    }

    public Monomial multiply(Monomial monomial) {
        assert variable.equals(monomial.variable);
        BigInteger newCoefficient = coefficient.multiply(monomial.coefficient);
        return new Monomial(newCoefficient, variable, degree.add(monomial.degree));
    }
}
