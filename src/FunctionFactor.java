import java.util.ArrayList;

public class FunctionFactor implements Factor {
    private final boolean isPositive;
    private final Expression value;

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
    public String toString() {
        return (isPositive ? "(" : "-(") + value.toString() + ")";
    }
}
