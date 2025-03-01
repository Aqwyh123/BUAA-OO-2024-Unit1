import java.math.BigInteger;

public class Convert {
    private static Monomial convert(NumberFactor numberFactor) {
        return new Monomial(numberFactor.getValue(), "x", BigInteger.ZERO);
    }

    private static Monomial convert(VariableFactor variableFactor) {
        boolean isPositive = variableFactor.isPositive();
        BigInteger coefficient = isPositive ? BigInteger.ONE : BigInteger.ONE.negate();
        String variable = variableFactor.getVariable();
        return new Monomial(coefficient, variable, variableFactor.getExponent());
    }

    private static Polynomial convert(ExpressionFactor expressionFactor) {
        Polynomial polynomial = convert(expressionFactor.getExpression());
        polynomial = polynomial.pow(expressionFactor.getExponent());
        polynomial = expressionFactor.isPositive() ? polynomial : polynomial.negate();
        return polynomial;
    }

    private static Polynomial convert(Term term) {
        Polynomial polynomial = new Polynomial(BigInteger.ONE);
        for (Factor factor : term.getFactors()) {
            if (factor instanceof NumberFactor) {
                polynomial = polynomial.multiply(convert((NumberFactor) factor));
            } else if (factor instanceof VariableFactor) {
                polynomial = polynomial.multiply(convert((VariableFactor) factor));
            } else if (factor instanceof ExpressionFactor) {
                polynomial = polynomial.multiply(convert((ExpressionFactor) factor));
            }
        }
        return polynomial;
    }

    public static Polynomial convert(Expression expression) {
        Polynomial polynomial = new Polynomial(BigInteger.ZERO);
        for (Term term : expression.getTerms()) {
            polynomial = polynomial.add(convert(term));
        }
        return polynomial;
    }
}
