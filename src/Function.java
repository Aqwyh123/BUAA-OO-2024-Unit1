import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.regex.Pattern;
import java.util.regex.Matcher;

public class Function {
    private static Pattern parameterPattern = null;
    private static final ArrayList<String> parameters = new ArrayList<>();
    private static final HashMap<String, String> functions = new HashMap<>();

    public static void define(ArrayList<String> functions) {
        Function.parameters.clear();
        String parametersList = functions.get(0).split("[()]")[1];
        Function.parameters.addAll(Arrays.asList(parametersList.split(",")));

        StringBuilder pattern = new StringBuilder();
        for (int i = 0; i < Function.parameters.size(); i++) {
            pattern.append(Function.parameters.get(i));
            if (i < Function.parameters.size() - 1) {
                pattern.append("|");
            }
        }
        Function.parameterPattern = Pattern.compile(pattern.toString());

        Function.functions.clear();
        for (String function : functions) {
            String[] parts = function.split("=");
            String index = parts[0].split("[{}]")[1];
            String value = parts[1];
            Function.functions.put(index, value);
        }
    }

    public static Expression call(int index, ArrayList<Factor> arguments) {
        String value = functions.get(String.valueOf(index));
        if (value == null) {
            value = functions.get("n");
            value = value.replaceAll("n-1", String.valueOf(index - 1));
            value = value.replaceAll("n-2", String.valueOf(index - 2));
        }
        Matcher matcher = Function.parameterPattern.matcher(value);
        StringBuilder valueBuilder = new StringBuilder();
        int builderIndex = 0;
        while (matcher.find()) {
            valueBuilder.append(value, builderIndex, matcher.start());
            valueBuilder.append("(");
            valueBuilder.append(arguments.get(parameters.indexOf(matcher.group())));
            valueBuilder.append(")");
            builderIndex = matcher.end();
        }
        valueBuilder.append(value, builderIndex, value.length());
        return new Parser(valueBuilder.toString()).parseExpression();
    }
}
