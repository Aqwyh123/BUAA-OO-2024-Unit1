import java.util.ArrayList;

public class Evaluator {
    public static String evaluate(String input) {
        String inputProcessed = input.replaceAll("[ \t]+", "");
        Parser parser = new Parser(inputProcessed);
        Expression expression = parser.parseExpression();
        Polynomial polynomial = Convertor.convert(expression);
        return polynomial.toString();
    }

    public static String evaluate(String input, ArrayList<String> functions) {
        String inputProcessed = input.replaceAll("[ \t]+", "");
        functions.replaceAll(s -> s.replaceAll("[ \t]+", ""));
        Function.define(functions);
        Parser parser = new Parser(inputProcessed);
        Expression expression = parser.parseExpression();
        Polynomial polynomial = Convertor.convert(expression);
        return polynomial.toString();
    }
}
