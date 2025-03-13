import java.util.ArrayList;

public class Expression implements Cloneable {
    private final ArrayList<Term> terms = new ArrayList<>();

    public ArrayList<Term> getTerms() {
        return terms;
    }

    public void addTerm(Term term) {
        terms.add(term);
    }

    public Expression merge(Expression expression) {
        Expression merged = clone();
        for (Term term : expression.getTerms()) {
            merged.addTerm(term.clone());
        }
        return merged;
    }

    @Override
    public Expression clone() {
        Expression expression = new Expression();
        for (Term term : terms) {
            expression.addTerm(term.clone());
        }
        return expression;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (Term term : terms) {
            sb.append(term.toString());
            sb.append("+");
        }
        sb.deleteCharAt(sb.length() - 1);
        return sb.toString();
    }

    public Expression differentiate(String variable) {
        Expression derivative = new Expression();
        for (Term term : terms) {
            derivative = derivative.merge(term.differentiate(variable));
        }
        return derivative;
    }
}
