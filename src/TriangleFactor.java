import java.math.BigInteger;

public class TriangleFactor implements Factor {
    private final boolean isPositive;
    private final String name;
    private final Expression argument;
    private final BigInteger exponent;

    public TriangleFactor(boolean isPos, String name, Expression argument, BigInteger exponent) {
        this.isPositive = isPos;
        this.name = name;
        this.argument = argument;
        this.exponent = exponent;
    }

    public boolean isPositive() {
        return isPositive;
    }

    public String getName() {
        return name;
    }

    public Expression getArgument() {
        return argument;
    }

    public BigInteger getExponent() {
        return exponent;
    }

    @Override
    public Factor clone() {
        return new TriangleFactor(isPositive, name, argument.clone(), exponent);
    }

    @Override
    public String toString() {
        return (isPositive ? name : "-" + name) + "(" + argument + ")" + "^" + exponent;
    }

    @Override
    public Term differentiate(String variable) {
        Term derivative = new Term();
        if (exponent.equals(BigInteger.ZERO)) {
            derivative.addFactor(new NumberFactor(BigInteger.ZERO));
        } else {
            derivative.addFactor(new NumberFactor(exponent));
            BigInteger outerExp = exponent.subtract(BigInteger.ONE);
            derivative.addFactor(new TriangleFactor(isPositive, name, argument.clone(), outerExp));
            boolean midIsPos = name.equals("sin");
            String midName = name.equals("sin") ? "cos" : "sin";
            BigInteger midExp = BigInteger.ONE;
            derivative.addFactor(new TriangleFactor(midIsPos, midName, argument.clone(), midExp));
            Expression innerExpression = argument.differentiate(variable);
            derivative.addFactor(new ExpressionFactor(true, innerExpression, BigInteger.ONE));
        }
        return derivative;
    }
}
