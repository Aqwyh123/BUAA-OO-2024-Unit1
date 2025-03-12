public class DifferentialFactor implements Factor {
    private final boolean isPositive;
    private final String variable;
    private final Expression argument;

    public DifferentialFactor(boolean isPositive, String variable, Expression argument) {
        this.isPositive = isPositive;
        this.variable = variable;
        this.argument = argument;
    }

    public boolean isPositive() {
        return isPositive;
    }

    public String getVariable() {
        return variable;
    }

    public Expression getArgument() {
        return argument;
    }

    @Override
    public String toString() {
        return (isPositive ? "d" : "-d") + variable + "(" + argument + ")";
    }
}
