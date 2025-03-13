public interface Factor extends Cloneable {
    Factor clone();

    String toString();

    Term differentiate(String variable);
}