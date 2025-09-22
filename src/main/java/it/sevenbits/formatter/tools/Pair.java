package it.sevenbits.formatter.tools;

import java.util.Objects;
/**
 * A simple generic pair class representing a pair of two values.
 *
 * @param <T> Type of the first element.
 * @param <U> Type of the second element.
 */
public final class Pair<T, U> {

    private final T first;
    private final U second;
    /**
     * Constructs a new Pair with the specified values.
     *
     * @param first  The first element of the pair.
     * @param second The second element of the pair.
     */
    public Pair(final T first, final U second) {
        this.first = first;
        this.second = second;
    }

    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        Pair<?, ?> pair = (Pair<?, ?>) o;
        return Objects.equals(first, pair.first) &&
                Objects.equals(second, pair.second);
    }

    @Override
    public int hashCode() {
        return Objects.hash(first, second);
    }
}
