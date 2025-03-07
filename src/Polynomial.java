import java.math.BigInteger;
import java.util.ArrayList;

public class Polynomial implements Cloneable {
    private final ArrayList<Monomial> monomials = new ArrayList<>();

    private Polynomial() {
    }

    public Polynomial(BigInteger constant) {
        monomials.add(new Monomial(constant));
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
    public boolean equals(Object obj) {
        if (obj == null || obj.getClass() != this.getClass()) {
            return false;
        }
        Polynomial other = (Polynomial) obj;
        if (monomials.size() != other.monomials.size()) {
            return false;
        }
        for (Monomial monomial : monomials) {
            boolean found = false;
            for (Monomial otherMonomial : other.monomials) {
                if (monomial.equals(otherMonomial)) {
                    found = true;
                    break;
                }
            }
            if (!found) {
                return false;
            }
        }
        return true;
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

    public boolean isSingle() {
        if (monomials.size() == 1) {
            return monomials.get(0).isSingle();
        } else if (monomials.size() == 2) {
            Monomial first = monomials.get(0);
            Monomial last = monomials.get(1);
            boolean isFirstZero = first.getCoefficient().equals(BigInteger.ZERO);
            boolean isLastZero = last.getCoefficient().equals(BigInteger.ZERO);
            return isFirstZero && last.isSingle() || isLastZero && first.isSingle();
        } else {
            return false;
        }
    }

    public Polynomial add(Monomial addend) {
        Polynomial sum = clone();
        for (Monomial monomial : sum.monomials) {
            if (monomial.canAdd(addend)) {
                sum.monomials.set(monomials.indexOf(monomial), monomial.add(addend));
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
        if (multiplier.getCoefficient().equals(BigInteger.ZERO)) {
            return new Polynomial(BigInteger.ZERO);
        }
        Polynomial product = clone();
        product.monomials.replaceAll(monomial -> monomial.multiply(multiplier));
        return product;
    }

    public Polynomial multiply(Polynomial multiplier) {
        Polynomial product = new Polynomial(BigInteger.ZERO);
        for (Monomial monomial : multiplier.monomials) {
            product = product.add(this.multiply(monomial));
        }
        return product;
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
