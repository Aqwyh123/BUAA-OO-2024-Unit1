import org.junit.Assert;
import org.junit.Test;


public class TestClass {

    @Test
    public void example1() {
        Lexer lexer = new Lexer("1");
        Parser parser = new Parser(lexer);
        Expression expr = parser.parseExpression();
        Assert.assertEquals("1", expr.toString());
    }

    @Test
    public void example2() {
        Lexer lexer = new Lexer("x");
        Parser parser = new Parser(lexer);
        Expression expr = parser.parseExpression();
        Assert.assertEquals("x", expr.toString());
    }
}
