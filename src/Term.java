import java.util.ArrayList;

public class Term {
    private final ArrayList<Factor> factors = new ArrayList<>();

    public ArrayList<Factor> getFactors() {
        return factors;
    }

    public void addFactor(Factor factor) {
        factors.add(factor);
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
}
