public class DifferentialFactor implements Factor {
    private final boolean isPositive;
    private final Expression value;

    private DifferentialFactor(boolean isPositive, Expression value) {
        this.isPositive = isPositive;
        this.value = value;
    }

    public DifferentialFactor(boolean isPositive, String variable, Expression expression) {
        this.isPositive = isPositive;
        this.value = expression.differentiate(variable);
    }

    public boolean isPositive() {
        return isPositive;
    }

    public Expression getValue() {
        return value;
    }

    @Override
    public Factor clone() {
        return new DifferentialFactor(isPositive, value.clone());
    }

    @Override
    public String toString() {
        return (isPositive ? "(" : "-(") + value + ")";
    }

    @Override
    public Term differentiate(String variable) {
        Term derivative = new Term();
        derivative.addFactor(new DifferentialFactor(isPositive, value.differentiate(variable)));
        return derivative;
    }
}
