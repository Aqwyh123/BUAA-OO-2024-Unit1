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
        StringBuilder sb = new StringBuilder();
        boolean hasCoefficient = !coefficient.equals(BigInteger.ONE) &&
                !coefficient.equals(BigInteger.ONE.negate()) ||
                degree.equals(BigInteger.ZERO);
        boolean hasVariable = !degree.equals(BigInteger.ZERO);
        boolean hasDegree = !degree.equals(BigInteger.ZERO) && !degree.equals(BigInteger.ONE);
        if (hasCoefficient) {
            sb.append(coefficient);
        } else if (coefficient.equals(BigInteger.ONE.negate())) {
            sb.append("-");
        }
        if (hasVariable) {
            if (hasCoefficient) {
                sb.append("*");
            }
            sb.append(variable);
        }
        if (hasDegree) {
            sb.append("^");
            sb.append(degree);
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
