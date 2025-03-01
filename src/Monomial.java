import java.math.BigInteger;

public class Monomial implements Cloneable {
    private BigInteger coefficient;
    private final String variable;
    private BigInteger degree;

    public Monomial(BigInteger coefficient, String variable, BigInteger degree) {
        this.coefficient = coefficient;
        this.variable = variable;
        this.degree = degree;
    }

    public Monomial(NumberFactor numberFactor) {
        this.coefficient = numberFactor.getValue();
        this.variable = "x";
        this.degree = BigInteger.ZERO;
    }

    public Monomial(VariableFactor variableFactor) {
        this.coefficient = variableFactor.isPositive() ? BigInteger.ONE : BigInteger.ONE.negate();
        this.variable = variableFactor.getVariable();
        this.degree = variableFactor.getExponent();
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

    public void add(Monomial monomial) {
        coefficient = coefficient.add(monomial.coefficient);
    }

    public void multiply(Monomial monomial) {
        assert variable.equals(monomial.variable);
        coefficient = coefficient.multiply(monomial.coefficient);
        degree = degree.add(monomial.degree);
    }
}
