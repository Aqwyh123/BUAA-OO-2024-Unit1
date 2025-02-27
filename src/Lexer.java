import java.util.regex.Pattern;
import java.util.regex.Matcher;

public class Lexer {
    private static final Pattern numberPattern = Pattern.compile("\\d+");
    private final String input;
    private int index = 0;
    private Token curToken;

    public Lexer(String input) {
        this.input = input.replaceAll("[ \t]+", "");
        this.next();
    }

    public Token peek() {
        return curToken;
    }

    public void next() {
        if (index >= input.length()) {
            return;
        }
        if (input.charAt(index) == '(') {
            curToken = new Token(Token.Type.LPAREN, "(");
            index++;
        } else if (input.charAt(index) == ')') {
            curToken = new Token(Token.Type.RPAREN, ")");
            index++;
        } else if (input.charAt(index) == '+' || input.charAt(index) == '-') {
            boolean isPositive = input.charAt(index) == '+';
            index++;
            while (input.charAt(index) == '+' || input.charAt(index) == '-') {
                isPositive = (input.charAt(index) == '-') != isPositive;
                index++;
            }
            if (isPositive) {
                curToken = new Token(Token.Type.ADD, "+");
            } else {
                curToken = new Token(Token.Type.SUB, "-");
            }
        } else if (input.charAt(index) == '*') {
            curToken = new Token(Token.Type.MUL, "*");
            index++;
        } else if (input.charAt(index) == '^') {
            curToken = new Token(Token.Type.POW, "^");
            index++;
        } else if (input.charAt(index) == 'x') {
            curToken = new Token(Token.Type.VAR, "x");
            index++;
        } else {
            Matcher numberMatcher = numberPattern.matcher(input.substring(index));
            if (numberMatcher.find()) {
                String number = numberMatcher.group();
                index += number.length();
                curToken = new Token(Token.Type.NUM, number);
            } else {
                assert false;
            }
        }
    }
}
