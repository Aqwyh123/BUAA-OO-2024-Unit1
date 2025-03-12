import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.regex.Pattern;
import java.util.regex.Matcher;

public class Function {
    private static final HashMap<String, ArrayList<String>> parameters = new HashMap<>();
    private static final HashMap<String, Pattern> patterns = new HashMap<>();
    private static final HashMap<String, String> functions = new HashMap<>();

    public static void define(String function) {
        String functionName = function.split("[()]")[0];
        ArrayList<String> parameters = getParameters(function);
        Function.parameters.put(functionName, parameters);
        Function.patterns.put(functionName, getPattern(parameters));
        String value = function.split("=")[1];
        Function.functions.put(functionName, value);
    }

    public static void define(ArrayList<String> functions) {
        String functionName = functions.get(0).split("[{}]")[0];
        ArrayList<String> parameters = getParameters(functions.get(0));
        Function.parameters.put(functionName, parameters);
        Function.patterns.put(functionName, getPattern(parameters));
        for (String function : functions) {
            String[] parts = function.split("=");
            String index = parts[0].split("[{}]")[1];
            String value = parts[1];
            Function.functions.put(index, value);
        }
    }

    public static Expression call(String name, ArrayList<Factor> arguments) {
        ArrayList<String> argumentsString = new ArrayList<>();
        for (Factor argument : arguments) {
            argumentsString.add(argument.toString());
        }
        String value = assign(name, Function.functions.get(name), argumentsString);
        return new Parser(value).parseExpression();
    }

    public static Expression call(String name, int index, ArrayList<Factor> arguments) {
        String value = Function.functions.get(String.valueOf(index));
        if (value == null) {
            value = Function.functions.get("n");
            value = value.replaceAll("n-1", String.valueOf(index - 1));
            value = value.replaceAll("n-2", String.valueOf(index - 2));
            Function.functions.put(String.valueOf(index), value);
        }
        ArrayList<String> argumentsString = new ArrayList<>();
        for (Factor argument : arguments) {
            argumentsString.add(argument.toString());
        }
        value = assign(name, value, argumentsString);
        return new Parser(value).parseExpression();
    }

    private static ArrayList<String> getParameters(String function) {
        String[] parameters = function.split("[()]")[1].split(",");
        return new ArrayList<>(Arrays.asList(parameters));
    }

    private static Pattern getPattern(ArrayList<String> parameters) {
        StringBuilder pattern = new StringBuilder();
        for (int i = 0; i < parameters.size(); i++) {
            pattern.append(parameters.get(i));
            if (i < parameters.size() - 1) {
                pattern.append("|");
            }
        }
        return Pattern.compile(pattern.toString());
    }

    private static String assign(String name, String value, ArrayList<String> arguments) {
        ArrayList<String> parameters = Function.parameters.get(name);
        Matcher matcher = Function.patterns.get(name).matcher(value);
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
        return valueBuilder.toString();
    }
}
