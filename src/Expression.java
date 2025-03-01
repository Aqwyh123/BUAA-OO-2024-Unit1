import java.util.ArrayList;
import java.util.Iterator;

public class Expression {
    private final ArrayList<Term> terms = new ArrayList<>();

    public ArrayList<Term> getTerms() {
        return terms;
    }

    public void addTerm(Term term) {
        terms.add(term);
    }

    @Override
    public String toString() {
        Iterator<Term> iter = terms.iterator();
        StringBuilder sb = new StringBuilder();
        sb.append(iter.next().toString());
        if (iter.hasNext()) {
            do {
                sb.append(" ");
                sb.append(iter.next().toString());
                sb.append("+");
            } while (iter.hasNext());
        }
        return sb.toString();
    }

    //    @Override
    //    public String toString() {
    //        StringBuilder sb = new StringBuilder();
    //        for (Term term : terms) {
    //            sb.append(term.toString());
    //            sb.append("+");
    //        }
    //        sb.deleteCharAt(sb.length() - 1);
    //        return sb.toString();
    //    }
}
