import java.util.ArrayList;

public class FunctionFactor implements Factor {
    private final boolean isPositive;
    private final Expression value;

    private FunctionFactor(boolean isPositive, Expression value) {
        this.isPositive = isPositive;
        this.value = value;
    }

    public FunctionFactor(boolean isPositive, String name, int index, ArrayList<Factor> arguments) {
        this.isPositive = isPositive;
        this.value = Function.call(name, index, arguments);
    }

    public FunctionFactor(boolean isPositive, String name, ArrayList<Factor> arguments) {
        this.isPositive = isPositive;
        this.value = Function.call(name, arguments);
    }

    public boolean isPositive() {
        return isPositive;
    }

    public Expression getValue() {
        return value;
    }

    @Override
    public Factor clone() {
        return new FunctionFactor(isPositive, value.clone());
    }

    @Override
    public String toString() {
        return (isPositive ? "(" : "-(") + value.toString() + ")";
    }

    @Override
    public Term differentiate(String variable) {
        Term derivative = new Term();
        derivative.addFactor(new FunctionFactor(isPositive, value.differentiate(variable)));
        return derivative;
    }
}
