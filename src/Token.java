public class Token {
    public enum Type {
        NUM, VAR, ADD, SUB, MUL, POW, LPAREN, RPAREN
    }

    private final Type type;
    private final String content;

    public Token(Type type, String content) {
        this.type = type;
        this.content = content;
    }

    public Type getType() {
        return type;
    }

    public String getContent() {
        return content;
    }
}
