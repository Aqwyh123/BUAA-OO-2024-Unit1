import java.math.BigInteger;
import java.util.HashMap;

public class Monomial implements Cloneable {
    private final BigInteger coefficient;
    private final HashMap<String, BigInteger> variables = new HashMap<>();
    private final HashMap<Polynomial, BigInteger> sins = new HashMap<>();
    private final HashMap<Polynomial, BigInteger> coss = new HashMap<>();

    public Monomial(BigInteger coefficient) {
        this.coefficient = coefficient;
    }

    public Monomial(BigInteger coefficient, String variable, BigInteger degree) {
        this.coefficient = coefficient;
        if (!coefficient.equals(BigInteger.ZERO) && !degree.equals(BigInteger.ZERO)) {
            variables.put(variable, degree);
        }
    }

    public Monomial(BigInteger coefficient, String name, Polynomial argument, BigInteger degree) {
        boolean argumentIsZero = argument.equals(new Polynomial(BigInteger.ZERO));
        boolean hasSin = name.equals("sin") && !degree.equals(BigInteger.ZERO) && !argumentIsZero;
        boolean hasCos = name.equals("cos") && !degree.equals(BigInteger.ZERO) && !argumentIsZero;
        boolean sinZero = name.equals("sin") && !degree.equals(BigInteger.ZERO) && argumentIsZero;
        boolean coefficientIsZero = coefficient.equals(BigInteger.ZERO) || sinZero;
        this.coefficient = coefficientIsZero ? BigInteger.ZERO : coefficient;
        if (hasSin) {
            sins.put(argument, degree);
        } else if (hasCos) {
            coss.put(argument, degree);
        }
    }

    private Monomial(BigInteger coefficient, HashMap<String, BigInteger> variables,
        HashMap<Polynomial, BigInteger> sins, HashMap<Polynomial, BigInteger> coss) {
        this.coefficient = coefficient;
        this.variables.putAll(variables);
        this.sins.putAll(sins);
        this.coss.putAll(coss);
    }

    @Override
    public Monomial clone() {
        return new Monomial(coefficient, variables, sins, coss);
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == null || obj.getClass() != getClass()) {
            return false;
        }
        return coefficient.equals(((Monomial) obj).coefficient) && canAdd((Monomial) obj);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        boolean hasSign = coefficient.compareTo(BigInteger.ZERO) < 0;
        boolean hasOther = !variables.isEmpty() || !sins.isEmpty() || !coss.isEmpty();
        boolean hasCoefficient = !coefficient.abs().equals(BigInteger.ONE) || !hasOther;
        sb.append(hasSign ? "-" : "");
        sb.append(hasCoefficient ? coefficient.abs() : "");
        sb.append(hasCoefficient && hasOther ? "*" : "");
        for (String variable : variables.keySet()) {
            BigInteger degree = variables.get(variable);
            sb.append(variable);
            if (!degree.equals(BigInteger.ONE)) {
                sb.append("^");
                sb.append(degree);
            }
            sb.append("*");
        }
        for (Polynomial argument : sins.keySet()) {
            sb.append("sin(");
            sb.append(argument.isSingle() ? argument : "(" + argument + ")");
            sb.append(")");
            BigInteger degree = sins.get(argument);
            if (!degree.equals(BigInteger.ONE)) {
                sb.append("^");
                sb.append(degree);
            }
            sb.append("*");
        }
        for (Polynomial argument : coss.keySet()) {
            sb.append("cos(");
            sb.append(argument.isSingle() ? argument : "(" + argument + ")");
            sb.append(")");
            BigInteger degree = coss.get(argument);
            if (!degree.equals(BigInteger.ONE)) {
                sb.append("^");
                sb.append(degree);
            }
            sb.append("*");
        }
        return hasOther ? sb.substring(0, sb.length() - 1) : sb.toString();
    }

    public BigInteger getCoefficient() {
        return coefficient;
    }

    public boolean isSingle() {
        int otherSize = variables.size() + sins.size() + coss.size();
        boolean hasCoefficient = !coefficient.equals(BigInteger.ONE) || otherSize == 0;
        int allSize = hasCoefficient ? otherSize + 1 : otherSize;
        return allSize == 1;
    }

    public boolean canAdd(Monomial addend) {
        boolean varSizeEqual = variables.size() == addend.variables.size();
        boolean sinSizeEqual = sins.size() == addend.sins.size();
        boolean cosSizeEqual = coss.size() == addend.coss.size();
        if (!varSizeEqual || !sinSizeEqual || !cosSizeEqual) {
            return false;
        }
        for (String variable : variables.keySet()) {
            if (!variables.get(variable).equals(addend.variables.get(variable))) {
                return false;
            }
        }
        for (Polynomial argument : sins.keySet()) {
            boolean found = false;
            for (Polynomial otherArgument : addend.sins.keySet()) {
                BigInteger otherDegree = addend.sins.get(otherArgument);
                if (argument.equals(otherArgument) && sins.get(argument).equals(otherDegree)) {
                    found = true;
                    break;
                }
            }
            if (!found) {
                return false;
            }
        }
        for (Polynomial argument : coss.keySet()) {
            boolean found = false;
            for (Polynomial otherArgument : addend.coss.keySet()) {
                BigInteger otherDegree = addend.coss.get(otherArgument);
                if (argument.equals(otherArgument) && coss.get(argument).equals(otherDegree)) {
                    found = true;
                    break;
                }
            }
            if (!found) {
                return false;
            }
        }
        return true;
    }

    public Monomial add(Monomial addend) {
        if (coefficient.add(addend.coefficient).equals(BigInteger.ZERO)) {
            return new Monomial(BigInteger.ZERO);
        }
        return new Monomial(coefficient.add(addend.coefficient), variables, sins, coss);
    }

    public Monomial negate() {
        return new Monomial(coefficient.negate(), variables, sins, coss);
    }

    public Monomial multiply(Monomial multiplier) {
        if (coefficient.multiply(multiplier.coefficient).equals(BigInteger.ZERO)) {
            return new Monomial(BigInteger.ZERO);
        }
        HashMap<String, BigInteger> newVariables = new HashMap<>(variables);
        for (String variable : multiplier.variables.keySet()) {
            BigInteger degree = multiplier.variables.get(variable);
            if (newVariables.containsKey(variable)) {
                degree = degree.add(newVariables.get(variable));
            }
            newVariables.put(variable, degree);
        }
        HashMap<Polynomial, BigInteger> newSins = new HashMap<>(sins);
        for (Polynomial argument : multiplier.sins.keySet()) {
            BigInteger degree = multiplier.sins.get(argument);
            boolean found = false;
            for (Polynomial thisArgument : sins.keySet()) {
                if (argument.equals(thisArgument)) {
                    degree = degree.add(sins.get(thisArgument));
                    newSins.put(thisArgument, degree);
                    found = true;
                    break;
                }
            }
            if (!found) {
                newSins.put(argument, degree);
            }
        }
        HashMap<Polynomial, BigInteger> newCoss = new HashMap<>(coss);
        for (Polynomial argument : multiplier.coss.keySet()) {
            BigInteger degree = multiplier.coss.get(argument);
            boolean found = false;
            for (Polynomial thisArgument : coss.keySet()) {
                if (argument.equals(thisArgument)) {
                    degree = degree.add(coss.get(thisArgument));
                    newCoss.put(thisArgument, degree);
                    found = true;
                    break;
                }
            }
            if (!found) {
                newCoss.put(argument, degree);
            }
        }
        BigInteger newCoefficient = coefficient.multiply(multiplier.coefficient);
        return new Monomial(newCoefficient, newVariables, newSins, newCoss);
    }
}
