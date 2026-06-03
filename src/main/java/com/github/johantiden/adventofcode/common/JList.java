package com.github.johantiden.adventofcode.common;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.BinaryOperator;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.UnaryOperator;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import javax.annotation.Nonnull;

public class JList<T> {

    final List<T> inner;

    protected JList(List<T> inner) {
        this.inner = Objects.requireNonNull(inner);
    }

    public static <T> JList<T> copyOf(Collection<T> list) {
        return new JList<>(new ArrayList<>(list));
    }

    public JList<T> with(int index, T value) {
        ArrayList<T> copy = new ArrayList<>(inner);
        copy.set(index, value);
        return new JList<>(copy);
    }

    public JList<T> with(int index, UnaryOperator<T> valueReplacer) {
        T newValue = valueReplacer.apply(inner.get(index));
        return with(index, newValue);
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

    public JList<T> plus(T t) {
        ArrayList<T> newInner = new ArrayList<>(inner.size() + 1);

        newInner.addAll(inner);
        newInner.add(t);

        return new JList<>(newInner);
    }

    public JList<T> plusFirst(T t) {
        ArrayList<T> newInner = new ArrayList<>(inner.size() + 1);

        newInner.add(t);
        newInner.addAll(inner);

        return new JList<>(newInner);
    }

    public JList<T> minus(T t) {
        ArrayList<T> newInner = new ArrayList<>(inner.size() + 1);

        newInner.addAll(inner);
        newInner.remove(t);

        return new JList<>(newInner);
    }

    public JList<T> minusLast() {
        ArrayList<T> newInner = new ArrayList<>(inner.size() + 1);

        newInner.addAll(inner);
        newInner.remove(inner.size() - 1);

        return new JList<>(newInner);
    }

    public JList<T> minusAll(JList<T> list) {
        return list.reduce(this, JList::minus);
    }

    public boolean containsAll(@Nonnull JList<T> list) {
        return list.allMatches(this::contains);
    }

    public JList<T> plusAll(@Nonnull JList<? extends T> list) {
        return plusAll(list.inner);
    }

    public JList<T> plusAll(@Nonnull Collection<? extends T> c) {
        ArrayList<T> newInner = new ArrayList<>(inner.size() + 1);

        newInner.addAll(inner);
        newInner.addAll(c);

        return new JList<>(newInner);
    }

    public T get(int index) {
        return inner.get(index);
    }

    public JList<T> getMultiple(JList<Integer> indices) {
        List<T> newInner = new ArrayList<>(inner.size());
        indices.forEach(i -> newInner.add(get(i)));
        return new JList<>(newInner);
    }

    public int indexOf(T o) {
        return inner.indexOf(o);
    }

    public int firstIndexOf(Predicate<T> filter) {
        for (int i = 0; i < inner.size(); i++) {
            if (filter.test(get(i))) {
                return i;
            }
        }
        return -1;
    }
    
    public int lastIndexOf(Predicate<T> filter) {
        for (int i = inner.size() - 1; i >= 0; i--) {
            if (filter.test(get(i))) {
                return i;
            }
        }
        return -1;
    }

    public static <T> JList<T> of() {
        return new JList<T>(List.<T>of());
    }

    public static <T> JList<T> of(T a) {
        return new JList<>(List.of(a));
    }

    public static <T> JList<T> of(T a, T b) {
        return new JList<>(List.of(a, b));
    }

    public static <T> JList<T> of(T a, T b, T c) {
        return new JList<>(List.of(a, b, c));
    }

    public static <T> JList<T> of(T a, T b, T c, T d) {
        return new JList<>(List.of(a, b, c, d));
    }

    public static <T> JList<T> of(T a, T b, T c, T d, T e) {
        return new JList<>(List.of(a, b, c, d, e));
    }

    public static <T> JList<T> of(T a, T b, T c, T d, T e, T f) {
        return new JList<>(List.of(a, b, c, d, e, f));
    }


    public static <T> JList<T> of(T a, T b, T c, T d, T e, T f, T g) {
        return new JList<>(List.of(a, b, c, d, e, f, g));
    }

    public static <T> JList<T> of(T[] values) {
        List<T> values1 = List.<T>of(values);
        return new JList<T>(values1);
    }

    public Stream<T> stream() {
        return inner.stream();
    }

    public void forEach(Consumer<T> consumer) {
        inner.forEach(consumer);
    }

    public JList<T> filter(Predicate<T> filter) {
        List<T> filtered = inner.stream().filter(filter).toList();
        if (filtered.size() == size()) {
            return this;
        } else {
            return new JList<>(filtered);
        }
    }

    public <R> JList<R> map(Function<T, R> mapper) {
        return new JList<>(inner.stream().map(mapper).toList());
    }

    public <R> JList<R> mapWithCoordinates(Function<Pair<Integer, T>, R> mapper) {
        JList<Pair<Integer, T>> zip = Lists.zip(Lists.range(size()), this);
        return zip.map(mapper);
    }

    public <R> JList<R> mapMulti(BiConsumer<? super T, Consumer<R>> mapper) {
        return new JList<R>(inner.stream().mapMulti(mapper).toList());
    }

    public <R> Matrix<R> mapToMatrix(Function<T, JList<R>> rows) {
        return Matrix.of(map(rows));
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
        JList<T> filtered = filter(predicate);
        if (filtered.size() != 1) {
            throw new IllegalStateException("findOne requires exactly one item to be found! size after filtering was " + filtered.size());
        }
        return filtered.get(0);
    }

    /**
     * Returns an Optional containing a matching value if (and only if) there is one and only one element matching the predicate.
     * Optional.empty() is returned otherwise.
     */
    public Optional<T> findOneOptional(Predicate<T> predicate) {
        JList<T> filtered = filter(predicate);
        if (filtered.size() != 1) {
            return Optional.empty();
        } else {
            return Optional.of(filtered.get(0));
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

    public <R> JList<R> flatMap(Function<T, JList<R>> mapper) {
        return new JList<>(
                inner.stream().flatMap(t -> mapper.apply(t).stream()).toList()
        );
    }

    public boolean allMatches(Predicate<T> predicate) {
        return !anyMatch(predicate.negate());
    }

    public JList<T> reversed() {
        ArrayList<T> list = new ArrayList<>();
        int size = size();
        for (int i = 0; i < size; i++) {
            list.add(get(size - i - 1));
        }
        return new JList<>(list);
    }

    public JList<T> tail() {
        return new JList<>(
                stream().skip(1).toList()
        );
    }

    public T head() {
        return get(0);
    }

    public JList<T> head(int maxSize) {
        return new JList<>(
                stream().limit(maxSize).toList()
        );
    }

    public T last() {
        return get(size() - 1);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        JList<?> jList = (JList<?>) o;
        return inner.equals(jList.inner);
    }

    @Override
    public int hashCode() {
        return Objects.hash(inner);
    }

    public JList<T> concat(JList<T> after) {
        ArrayList<T> newList = new ArrayList<>(inner);
        newList.addAll(after.inner);
        return new JList<>(newList);
    }

    public JList<T> intersection(JList<T> that) {
        return new JList<>(this.concat(that).stream()
                .filter(this::contains)
                .filter(that::contains)
                .distinct()
                .toList());
    }

    public JSet<T> distinct() {
        return new JSet<>(inner.stream().distinct().collect(Collectors.toSet()));
    }

    public T findOne() {
        return findOne(t -> true);
    }

    public Iterable<T> iterable() {
        return inner;
    }

    public JList<T> subString(int i) {
        List<T> newInner = inner.stream()
                .skip(i)
                .toList();
        return new JList<>(newInner);
    }

    public long countIf(Predicate<T> predicate) {
        return filter(predicate).stream().count();
    }

    public T getLast() {
        return get(size() - 1);
    }

    public T getFirst() {
        return get(0);
    }

    public JList<T> select(JList<Integer> indices) {
        return indices.map(this::get);
    }
}
