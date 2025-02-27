import java.util.ArrayList;
import java.util.Iterator;

public class Term {
    private final ArrayList<Factor> factors = new ArrayList<>();

    public void addFactor(Factor factor) {
        factors.add(factor);
    }

    @Override
    public String toString() {
        Iterator<Factor> iter = factors.iterator();
        StringBuilder sb = new StringBuilder();
        sb.append(iter.next().toString());
        if (iter.hasNext()) {
            do {
                sb.append(" ");
                sb.append(iter.next().toString());
                sb.append("*");
            } while (iter.hasNext());
        }
        return sb.toString();
    }

    public ArrayList<Factor> getFactors() {
        return factors;
    }

    //    @Override
    //    public String toString() {
    //        StringBuilder sb = new StringBuilder();
    //        for (Factor factor : factors) {
    //            sb.append(factor.toString());
    //            sb.append("*");
    //        }
    //        sb.deleteCharAt(sb.length() - 1);
    //        return sb.toString();
    //    }
}
