import java.util.ArrayList;

public class Evaluator {
    public static String evaluate(String input, ArrayList<String> ords, ArrayList<String> recs) {
        ords.replaceAll(s -> s.replaceAll("[ \t]+", ""));
        recs.replaceAll(s -> s.replaceAll("[ \t]+", ""));
        for (String ord : ords) {
            Function.define(ord);
        }
        if (!recs.isEmpty()) {
            Function.define(recs);
        }
        Parser parser = new Parser(input.replaceAll("[ \t]+", ""));
        Expression expression = parser.parseExpression();
        Polynomial polynomial = Convertor.convert(expression);
        return polynomial.toString();
    }
}
