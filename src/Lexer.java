public class Lexer {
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
            StringBuilder sb = new StringBuilder();
            while (index < input.length() && Character.isDigit(input.charAt(index))) {
                sb.append(input.charAt(index));
                index++;
            }
            curToken = new Token(Token.Type.NUM, sb.toString());
        }
    }
}
