import java.math.BigInteger;

public class Convertor {
    public static Polynomial convert(Expression expression) {
        Polynomial polynomial = new Polynomial(BigInteger.ZERO);
        for (Term term : expression.getTerms()) {
            polynomial = polynomial.add(convert(term));
        }
        return polynomial;
    }

    private static Polynomial convert(Term term) {
        Polynomial polynomial = new Polynomial(BigInteger.ONE);
        for (Factor factor : term.getFactors()) {
            if (factor instanceof NumberFactor) {
                polynomial = polynomial.multiply(convert((NumberFactor) factor));
            } else if (factor instanceof VariableFactor) {
                polynomial = polynomial.multiply(convert((VariableFactor) factor));
            } else if (factor instanceof TriangleFactor) {
                polynomial = polynomial.multiply(convert((TriangleFactor) factor));
            } else if (factor instanceof ExpressionFactor) {
                polynomial = polynomial.multiply(convert((ExpressionFactor) factor));
            } else if (factor instanceof FunctionFactor) {
                polynomial = polynomial.multiply(convert((FunctionFactor) factor));
            } else if (factor instanceof DifferentialFactor) {
                polynomial = polynomial.multiply(convert((DifferentialFactor) factor));
            }
        }
        return polynomial;
    }

    private static Monomial convert(NumberFactor numberFactor) {
        return new Monomial(numberFactor.getValue());
    }

    private static Monomial convert(VariableFactor variableFactor) {
        boolean isPositive = variableFactor.isPositive();
        BigInteger coefficient = isPositive ? BigInteger.ONE : BigInteger.ONE.negate();
        String variable = variableFactor.getName();
        return new Monomial(coefficient, variable, variableFactor.getExponent());
    }

    private static Polynomial convert(ExpressionFactor expressionFactor) {
        Polynomial polynomial = convert(expressionFactor.getExpression());
        polynomial = polynomial.pow(expressionFactor.getExponent());
        polynomial = expressionFactor.isPositive() ? polynomial : polynomial.negate();
        return polynomial;
    }

    private static Monomial convert(TriangleFactor triangleFactor) {
        boolean isPositive = triangleFactor.isPositive();
        BigInteger coefficient = isPositive ? BigInteger.ONE : BigInteger.ONE.negate();
        String name = triangleFactor.getName();
        Polynomial argument = convert(triangleFactor.getArgument());
        BigInteger exponent = triangleFactor.getExponent();
        return new Monomial(coefficient, name, argument, exponent);
    }

    private static Polynomial convert(FunctionFactor functionFactor) {
        boolean isPositive = functionFactor.isPositive();
        Polynomial polynomial = convert(functionFactor.getValue());
        polynomial = isPositive ? polynomial : polynomial.negate();
        return polynomial;
    }

    private static Polynomial convert(DifferentialFactor differentialFactor) {
        boolean isPositive = differentialFactor.isPositive();
        Polynomial polynomial = convert(differentialFactor.getValue());
        polynomial = isPositive ? polynomial : polynomial.negate();
        return polynomial;
    }
}
