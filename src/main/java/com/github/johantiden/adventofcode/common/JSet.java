package com.github.johantiden.adventofcode.common;

import java.util.Collection;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.BinaryOperator;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import javax.annotation.Nonnull;

public class JSet<T> {

    private final Set<T> inner;

    protected JSet(Set<T> inner) {
        this.inner = Objects.requireNonNull(inner);
    }

    public static <T> JSet<T> copyOf(Collection<T> list) {
        return new JSet<>(new HashSet<>(list));
    }

    public int size() {
        return inner.size();
    }

    public boolean isEmpty() {
        return inner.isEmpty();
    }

    public boolean contains(T o) {
        return inner.contains(o);
    }

    public boolean anyMatch(Predicate<T> predicate) {
        return inner.stream()
                .anyMatch(predicate);
    }

    public JSet<T> plus(T t) {
        HashSet<T> newInner = new HashSet<>(inner.size() + 1);

        newInner.addAll(inner);
        newInner.add(t);

        return new JSet<>(newInner);
    }

    public JSet<T> minus(T t) {
        HashSet<T> newInner = new HashSet<>(inner.size() + 1);

        newInner.addAll(inner);
        newInner.remove(t);

        return new JSet<>(newInner);
    }

    public JSet<T> minusAll(JSet<T> list) {
        return list.reduce(this, JSet::minus);
    }

    public boolean containsAll(@Nonnull JSet<T> list) {
        return list.allMatches(this::contains);
    }

    public JSet<T> plusAll(@Nonnull JSet<? extends T> list) {
        return plusAll(list.inner);
    }

    public JSet<T> plusAll(JList<T> list) {
        return plusAll(list.inner);
    }

    public JSet<T> plusAll(@Nonnull Collection<? extends T> c) {
        HashSet<T> newInner = new HashSet<>(inner.size() + 1);

        newInner.addAll(inner);
        newInner.addAll(c);

        return new JSet<>(newInner);
    }

    public static <T> JSet<T> of() {
        return new JSet<T>(Set.<T>of());
    }

    public static <T> JSet<T> of(T a) {
        return new JSet<>(Set.of(a));
    }

    public static <T> JSet<T> of(T a, T b) {
        return new JSet<>(Set.of(a, b));
    }

    public static <T> JSet<T> of(T a, T b, T c) {
        return new JSet<>(Set.of(a, b, c));
    }

    public static <T> JSet<T> of(T a, T b, T c, T d) {
        return new JSet<>(Set.of(a, b, c, d));
    }

    public static <T> JSet<T> of(T a, T b, T c, T d, T e) {
        return new JSet<>(Set.of(a, b, c, d, e));
    }

    public static <T> JSet<T> of(T a, T b, T c, T d, T e, T f) {
        return new JSet<>(Set.of(a, b, c, d, e, f));
    }


    public static <T> JSet<T> of(T a, T b, T c, T d, T e, T f, T g) {
        return new JSet<>(Set.of(a, b, c, d, e, f, g));
    }

    public static <T> JSet<T> of(T[] values) {
        Set<T> values1 = Set.<T>of(values);
        return new JSet<T>(values1);
    }

    public Stream<T> stream() {
        return inner.stream();
    }

    public void forEach(Consumer<T> consumer) {
        inner.forEach(consumer);
    }

    public JSet<T> filter(Predicate<T> filter) {
        Set<T> filtered = inner.stream().filter(filter).collect(Collectors.toSet());
        if (filtered.size() == size()) {
            return this;
        } else {
            return new JSet<>(filtered);
        }
    }

    public <R> JSet<R> map(Function<T, R> mapper) {
        return new JSet<>(inner.stream().map(mapper).collect(Collectors.toSet()));
    }

    public <R> JSet<R> mapMulti(BiConsumer<? super T, Consumer<R>> mapper) {
        return new JSet<R>(inner.stream().mapMulti(mapper).collect(Collectors.toSet()));
    }

    public T reduce(T identity, BinaryOperator<T> mapper) {
        return inner.stream().reduce(identity, mapper);
    }

    public <U> U reduce(U identity, BiFunction<U, T, U> mapper) {
        U value = identity;

        for (T t : inner) {
            value = mapper.apply(value, t);
        }

        return value;
    }

    public T reduce(BinaryOperator<T> mapper) {
        return inner.stream()
                .reduce(mapper)
                .orElseThrow();
    }

    @Override
    public String toString() {
        return "JList{size="+size()+", "+ inner +"}";
    }

    public T findOne(Predicate<T> predicate) {
        JSet<T> filtered = filter(predicate);
        if (filtered.size() != 1) {
            throw new IllegalStateException("findOne requires exactly one item to be found! size after filtering was " + filtered.size());
        }
        return filtered.findOne();
    }

    /**
     * Returns an Optional containing a matching value if (and only if) there is one and only one element matching the predicate.
     * Optional.empty() is returned otherwise.
     */
    public Optional<T> findOneOptional(Predicate<T> predicate) {
        JSet<T> filtered = filter(predicate);
        if (filtered.size() != 1) {
            return Optional.empty();
        } else {
            return Optional.of(filtered.findOne());
        }
    }

    public <U extends Comparable<? super U>> T min(Function<T, U> keyExtractor) {
        return min(Comparator.comparing(keyExtractor));
    }

    public T min(Comparator<T> comparator) {
        return stream()
                .min(comparator)
                .orElseThrow(() -> new RuntimeException("There was no first!"));
    }

    public <U extends Comparable<? super U>> T max(Function<T, U> keyExtractor) {
        return max(Comparator.comparing(keyExtractor));
    }

    public T max(Comparator<T> comparator) {
        return stream()
                .max(comparator)
                .orElseThrow(() -> new RuntimeException("There was no first!"));
    }

    public T median(Comparator<T> comparator) {
        JList<T> sorted = sorted(comparator);
        int middle = sorted.size() / 2;
        return sorted.get(middle);
    }

    public JList<T> sorted(Comparator<T> comparator) {
        return new JList<>(stream()
                .sorted(comparator)
                .toList());
    }

    public <R> JSet<R> flatMap(Function<T, JSet<R>> mapper) {
        return new JSet<>(
                inner.stream().flatMap(t -> mapper.apply(t).stream()).collect(Collectors.toSet())
        );
    }

    public boolean allMatches(Predicate<T> predicate) {
        return !anyMatch(predicate.negate());
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        JSet<?> jList = (JSet<?>) o;
        return inner.equals(jList.inner);
    }

    @Override
    public int hashCode() {
        return Objects.hash(inner);
    }

    public JSet<T> concat(JSet<T> after) {
        Set<T> newList = new HashSet<>(inner);
        newList.addAll(after.inner);
        return new JSet<>(newList);
    }

    public JSet<T> intersection(JSet<T> that) {
        return this.concat(that)
                .filter(this::contains)
                .filter(that::contains);
    }

    public T findOne() {
        return findOne(t -> true);
    }

    public Iterable<T> iterable() {
        return inner;
    }

    public long countIf(Predicate<T> predicate) {
        return filter(predicate).stream().count();
    }

}
