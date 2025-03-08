import java.util.ArrayList;

public class FunctionFactor implements Factor {
    private final boolean isPositive;
    private final Expression value;

    public FunctionFactor(boolean isPositive, int index, ArrayList<Factor> arguments) {
        this.isPositive = isPositive;
        this.value = Function.call(index, arguments);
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
