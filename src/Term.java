import java.util.ArrayList;

public class Term implements Cloneable {
    private final ArrayList<Factor> factors = new ArrayList<>();

    public ArrayList<Factor> getFactors() {
        return factors;
    }

    public void addFactor(Factor factor) {
        factors.add(factor);
    }

    @Override
    public Term clone() {
        Term term = new Term();
        for (Factor factor : factors) {
            term.addFactor(factor.clone());
        }
        return term;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (Factor factor : factors) {
            sb.append(factor.toString());
            sb.append("*");
        }
        sb.deleteCharAt(sb.length() - 1);
        return sb.toString();
    }

    public Expression differentiate(String variable) {
        Expression derivative = new Expression();
        for (int i = 0; i < factors.size(); i++) {
            Term partDerivative = factors.get(i).differentiate(variable);
            for (int j = 0; j < factors.size(); j++) {
                if (i != j) {
                    partDerivative.addFactor(factors.get(j).clone());
                }
            }
            derivative.addTerm(partDerivative);
        }
        return derivative;
    }
}
