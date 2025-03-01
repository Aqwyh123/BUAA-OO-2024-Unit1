import java.math.BigInteger;
import java.util.ArrayList;

public class Polynomial implements Cloneable {
    private final ArrayList<Monomial> monomials = new ArrayList<>();

    private Polynomial() {
    }

    public Polynomial(BigInteger constant) {
        monomials.add(new Monomial(constant, "x", BigInteger.ZERO));
    }

    @Override
    public Polynomial clone() {
        Polynomial polynomial = new Polynomial();
        for (Monomial monomial : monomials) {
            polynomial.monomials.add(monomial.clone());
        }
        return polynomial;
    }

    @Override
    public String toString() {
        int positivePosition = -1;
        for (int i = 0; i < monomials.size(); i++) {
            if (monomials.get(i).getCoefficient().compareTo(BigInteger.ZERO) > 0) {
                positivePosition = i;
                break;
            }
        }
        StringBuilder sb = new StringBuilder();
        sb.append(positivePosition != -1 ? monomials.get(positivePosition) : "");
        for (int i = 0; i < monomials.size(); i++) {
            BigInteger coefficient = monomials.get(i).getCoefficient();
            if (i == positivePosition || coefficient.equals(BigInteger.ZERO)) {
                continue;
            }
            sb.append(coefficient.compareTo(BigInteger.ZERO) > 0 ? "+" : "");
            sb.append(monomials.get(i));
        }
        return sb.length() == 0 ? "0" : sb.toString();
    }

    public Polynomial add(Monomial addend) {
        Polynomial sum = clone();
        for (int i = 0; i < sum.monomials.size(); i++) {
            Monomial monomial = sum.monomials.get(i);
            if (monomial.canAdd(addend)) {
                sum.monomials.set(i, monomial.add(addend));
                return sum;
            }
        }
        sum.monomials.add(addend);
        return sum;
    }

    public Polynomial add(Polynomial addend) {
        Polynomial sum = clone();
        for (Monomial monomial : addend.monomials) {
            sum = sum.add(monomial);
        }
        return sum;
    }

    public Polynomial negate() {
        Polynomial negated = clone();
        negated.monomials.replaceAll(Monomial::negate);
        return negated;
    }

    public Polynomial multiply(Monomial multiplier) {
        Polynomial product = clone();
        product.monomials.replaceAll(monomial -> monomial.multiply(multiplier));
        return product;
    }

    public Polynomial multiply(Polynomial multiplier) {
        Polynomial result = new Polynomial(BigInteger.ZERO);
        for (Monomial monomialMultiplier : multiplier.monomials) {
            result = result.add(this.multiply(monomialMultiplier));
        }
        return result;
    }

    public Polynomial pow(BigInteger exponent) {
        Polynomial power = clone();
        if (exponent.equals(BigInteger.ZERO)) {
            return new Polynomial(BigInteger.ONE);
        }
        for (BigInteger i = BigInteger.ONE; i.compareTo(exponent) < 0; i = i.add(BigInteger.ONE)) {
            power = power.multiply(this);
        }
        return power;
    }
}
