import java.util.regex.Pattern;
import java.util.regex.Matcher;

public class Lexer {
    private static final Pattern numberPattern = Pattern.compile("\\d+");
    private static final Pattern wordPattern = Pattern.compile("[a-zA-Z]+");
    private static final Pattern addSubPattern = Pattern.compile("[+-]+");
    private final String input;
    private int index = 0;
    private Token curToken;

    public Lexer(String input) {
        this.input = input;
        this.next();
    }

    public Token peek() {
        return curToken;
    }

    public void next() {
        if (index >= input.length()) {
            return;
        }
        Matcher numberMatcher = numberPattern.matcher(input.substring(index));
        Matcher wordMatcher = wordPattern.matcher(input.substring(index));
        Matcher addSubMatcher = addSubPattern.matcher(input.substring(index));
        if (numberMatcher.lookingAt()) {
            String number = numberMatcher.group();
            curToken = new Token(Token.Type.NUM, number);
            index += number.length();
        } else if (wordMatcher.lookingAt()) {
            String letters = wordMatcher.group();
            switch (letters) {
                case "sin":
                case "cos":
                    curToken = new Token(Token.Type.TRI, letters);
                    break;
                case "f":
                case "g":
                case "h":
                    curToken = new Token(Token.Type.FUNC, letters);
                    break;
                case "dx":
                    curToken = new Token(Token.Type.DIFF, letters);
                    break;
                default:
                    curToken = new Token(Token.Type.VAR, letters);
                    break;
            }
            index += letters.length();
        } else if (addSubMatcher.lookingAt()) {
            String addSubs = addSubMatcher.group();
            boolean isPos = addSubs.replaceAll("\\+", "").length() % 2 == 0;
            curToken = new Token(isPos ? Token.Type.ADD : Token.Type.SUB, isPos ? "+" : "-");
            index += addSubs.length();
        } else if (input.charAt(index) == '*') {
            curToken = new Token(Token.Type.MUL, "*");
            index++;
        } else if (input.charAt(index) == '^') {
            curToken = new Token(Token.Type.POW, "^");
            index++;
        } else if (input.charAt(index) == '(') {
            curToken = new Token(Token.Type.LPAREN, "(");
            index++;
        } else if (input.charAt(index) == ')') {
            curToken = new Token(Token.Type.RPAREN, ")");
            index++;
        } else if (input.charAt(index) == '{') {
            curToken = new Token(Token.Type.LBRACE, "{");
            index++;
        } else if (input.charAt(index) == '}') {
            curToken = new Token(Token.Type.RBRACE, "}");
            index++;
        } else if (input.charAt(index) == ',') {
            curToken = new Token(Token.Type.COMMA, ",");
            index++;
        }
    }
}
