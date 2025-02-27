import java.math.BigInteger;
import java.util.ArrayList;

public class Polynomial implements Cloneable {
    private final ArrayList<Monomial> monomials = new ArrayList<>();

    public Polynomial() {
    }

    public Polynomial(Expression expression) {
        for (Term term : expression.getTerms()) {
            this.add(new Polynomial(term));
        }
    }

    public Polynomial(ExpressionFactor expressionFactor) {
        Expression expression = expressionFactor.getExpression();
        for (Term term : expression.getTerms()) {
            this.add(new Polynomial(term));
        }
        boolean isPositive = expressionFactor.isPositive();
        BigInteger signNumber = isPositive ? BigInteger.ONE : BigInteger.ONE.negate();
        BigInteger exponent = expressionFactor.getExponent();
        Monomial sign = new Monomial(signNumber, "x", BigInteger.ZERO);
        this.pow(exponent);
        this.multiply(sign);
    }

    public Polynomial(Term term) {
        this.add(new Monomial(BigInteger.ONE, "x", BigInteger.ZERO));
        for (Factor factor : term.getFactors()) {
            if (factor instanceof NumberFactor) {
                this.multiply(new Monomial((NumberFactor) factor));
            } else if (factor instanceof VariableFactor) {
                this.multiply(new Monomial((VariableFactor) factor));
            } else if (factor instanceof ExpressionFactor) {
                this.multiply(new Polynomial((ExpressionFactor) factor));
            }
        }
    }

    @Override
    public Polynomial clone() {
        Polynomial polynomial = new Polynomial();
        for (Monomial monomial : monomials) {
            polynomial.add(monomial.clone());
        }
        return polynomial;
    }

    @Override
    public String toString() {
        monomials.sort((o1, o2) -> o2.getCoefficient().compareTo(o1.getCoefficient()));
        StringBuilder sb = new StringBuilder();
        boolean first = true;
        for (Monomial monomial : monomials) {
            BigInteger coefficient = monomial.getCoefficient();
            if (coefficient.compareTo(BigInteger.ZERO) != 0) {
                if (!first && coefficient.compareTo(BigInteger.ZERO) < 0) {
                    sb.deleteCharAt(sb.length() - 1);
                }
                sb.append(monomial);
                sb.append("+");
                first = false;
            }
        }
        if (sb.length() == 0) {
            sb.append("0");
        } else {
            sb.deleteCharAt(sb.length() - 1);
        }
        return sb.toString();
    }

    private void add(Monomial addend) {
        for (Monomial augend : monomials) {
            if (augend.canAdd(addend)) {
                augend.add(addend);
                return;
            }
        }
        monomials.add(addend);
    }

    private void add(Polynomial addend) {
        for (Monomial monomial : addend.monomials) {
            this.add(monomial);
        }
    }

    private void multiply(Monomial multiplier) {
        for (Monomial multiplicand : monomials) {
            multiplicand.multiply(multiplier);
        }
    }

    private void multiply(Polynomial multiplier) {
        Polynomial original = clone();
        Polynomial result = new Polynomial();
        for (Monomial monomialMultiplier : multiplier.monomials) {
            Polynomial temp = original.clone();
            temp.multiply(monomialMultiplier);
            result.add(temp);
        }
        monomials.clear();
        monomials.addAll(result.monomials);
    }

    private void pow(BigInteger exponent) {
        if (exponent.equals(BigInteger.ZERO)) {
            monomials.clear();
            monomials.add(new Monomial(BigInteger.ONE, "x", BigInteger.ZERO));
            return;
        }
        Polynomial original = clone();
        for (BigInteger i = BigInteger.ONE; i.compareTo(exponent) < 0; i = i.add(BigInteger.ONE)) {
            this.multiply(original);
        }
    }
}
