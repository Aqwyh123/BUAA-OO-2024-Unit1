import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;

public class Function {
    private static final ArrayList<String> parameters = new ArrayList<>();
    private static final HashMap<String, String> functions = new HashMap<>();

    public static void define(ArrayList<String> functions) {
        for (String function : functions) {
            String[] parts = function.split("=");
            String index = parts[0].split("[{}]")[1];
            String value = parts[1];
            Function.functions.put(index, value);
        }
        String parametersList = functions.get(0).split("[()]")[1];
        Function.parameters.addAll(Arrays.asList(parametersList.split(",")));
    }

    public static Expression call(int index, ArrayList<Factor> arguments) {
        String value = functions.get(String.valueOf(index));
        if (value == null) {
            value = functions.get("n");
            value = value.replaceAll("n-1", String.valueOf(index - 1));
            value = value.replaceAll("n-2", String.valueOf(index - 2));
        }
        for (int i = 0; i < arguments.size(); i++) {
            value = value.replaceAll(parameters.get(i), "(" + arguments.get(i) + ")");
        }
        return new Parser(value).parseExpression();
    }
}
