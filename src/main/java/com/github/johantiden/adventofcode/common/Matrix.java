package com.github.johantiden.adventofcode.common;

import com.google.common.base.Preconditions;

import java.util.function.BiFunction;
import java.util.function.BinaryOperator;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.UnaryOperator;
import java.util.stream.Collectors;

public record Matrix<T>(JList<JList<T>> rows) {

    public static <T> Matrix<T> blend(Matrix<T> a, Matrix<T> b, BinaryOperator<T> blender) {
        if (a.width() != b.width() || a.height() != b.height()) {
            throw new IllegalArgumentException("Matrix.blend requires matrices of the same size! \n\ta:"+ a+ "\n\tb:"+b);
        }

        return a.allCoordinates()
                .map(c -> blender.apply(a.get(c), b.get(c)));
    }

    public static <T> Matrix<T> repeat(T value, int width, int height) {
        return of(Lists.repeat(Lists.repeat(value, width), height));
    }

    public Matrix<PointInt> allCoordinates() {
        return of(rows.mapWithCoordinates(pair -> pair.right().mapWithCoordinates(pair2 -> {
            Integer x = pair2.left();
            Integer y = pair.left();
            return new PointInt(x, y);
        })));
    }

    public static <A, B> Matrix<Pair<A, B>> zip(Matrix<A> a, Matrix<B> b) {
        return a.allCoordinates()
                .map(coordinate -> new Pair<>(a.get(coordinate), b.get(coordinate)));
    }

    public T get(PointInt coordinate) {
        return get(coordinate.x(), coordinate.y());
    }

    public Matrix<T> transpose() {
        JList<JList<T>> columns = getColumns();
        return new Matrix<>(columns);
    }

    private JList<JList<T>> getColumns() {
        int width = width();
        JList<Integer> columnIndices = Lists.range(width);

        return columnIndices
                .map(this::getColumn);
    }

    public JList<T> getColumn(int x) {
        int height = rows.size();
        JList<Integer> rowIndices = Lists.range(height);
        return rowIndices
                .map(y -> rows.get(y).get(x));
    }

    public <R> Matrix<R> map(Function<T, R> mapper) {
        return of(rows.map(row -> row.map(mapper)));
    }

    public <R> Matrix<R> mapWithCoordinates(Function<Pair<PointInt, T>, R> mapper) {
        return zip(allCoordinates(), this).map(mapper);
    }

    public static <T> Matrix<T> of(JList<JList<T>> inner) {

        for (int i = 0; i < inner.size(); i++) {
            JList<T> a = inner.get(i);
            for (int j = 0; j < inner.size(); j++) {
                JList<T> b = inner.get(j);
                Preconditions.checkArgument(a.size() == b.size(), "All inner lists must have the same size, row " + i + " and " + j + " have different size.");
            }
        }
        return new Matrix<>(inner);
    }

    public <R> JList<R> reduceColumns(Function<JList<T>, R> reducer) {
        return getColumns().map(reducer);
    }

    public <R> JList<R> reduceRows(Function<JList<T>, R> reducer) {
        return rows.map(reducer);
    }

    public <R> R reduce(Function<JList<T>, R> reducer) {
        return reducer.apply(flatten());
    }

    public static int sum(Matrix<Integer> intMatrix) {
        return intMatrix.reduceRows(row -> row.reduce(0, Integer::sum)).reduce(0, Integer::sum);
    }

    public JList<T> flatten() {
        return rows.flatMap(row -> row);
    }

    public boolean anyRowMatches(Predicate<JList<T>> rowPredicate) {
        return rows.anyMatch(rowPredicate);
    }

    public boolean anyColumnMatches(Predicate<JList<T>> rowPredicate) {
        return getColumns().anyMatch(rowPredicate);
    }

    public boolean allRowsMatches(Predicate<JList<T>> rowPredicate) {
        return rows.allMatches(rowPredicate);
    }

    public boolean allMatches(Predicate<T> predicate) {
        return allRowsMatches(row -> row.allMatches(predicate));
    }

    public int height() {
        return rows.size();
    }

    public int width() {
        if (rows.isEmpty()) {
            return 0;
        }
        return rows.get(0).size();
    }

    public JList<T> getRow(int index) {
        return rows.get(index);
    }

    public Matrix<T> getRows(JList<Integer> indices) {
        return of(indices.map(this::getRow));
    }

    public Matrix<T> getColumns(JList<Integer> indices) {
        return of(indices.map(this::getColumn)).transpose();
    }

    public Matrix<T> filterRows(Predicate<JList<T>> rowPredicate) {
        return of(rows.filter(rowPredicate));
    }

    public JList<T> filter(Predicate<T> predicate) {
        return flatten().filter(predicate);
    }

    public T get(int x, int y) {
        return getRow(y).get(x);
    }

    public Matrix<T> with(int x, int y, T value) {
        return of(rows.with(y, row -> row.with(x, value)));
    }

    public Matrix<T> with(PointInt coordinate, T value) {
        return with(Math.toIntExact(coordinate.x()), Math.toIntExact(coordinate.y()), value);
    }

    public Matrix<T> with(PointInt coordinate, UnaryOperator<T> valueReplacer) {
        return with(Math.toIntExact(coordinate.x()), Math.toIntExact(coordinate.y()), valueReplacer);
    }

    public Matrix<T> with(int x, int y, UnaryOperator<T> valueReplacer) {
        return of(rows.with(y, row -> row.with(x, valueReplacer)));
    }

    /**
     * Analoguous to 'tail' but in the horizontal direction i.e. we will be dropping the leftmost column.
     */
    public Matrix<T> tailRight() {
        return of(rows.map(JList::tail));
    }

    public <R> Matrix<R> convolution(Matrix<BiFunction<T, T, R>> kernel, Convolution convolution, Function<Matrix<R>, R> windowReducer, R rZero, T tZero) {
        if (convolution != Convolution.PRESERVE_SIZE) {
            throw new UnsupportedOperationException();
        }

        int kernelRadiusX = kernel.width() / 2;
        int kernelRadiusY = kernel.height() / 2;

        Matrix<Matrix<R>> windows = mapWithCoordinates(pair -> {
            PointInt centerPositionInMatrix = pair.left();
            T centerValue = pair.right();

            Matrix<R> window = repeat(rZero, kernel.width(), kernel.height());
            window = window.mapWithCoordinates(pair2 -> {
                PointInt coordinateInKernel = pair2.left();
                T neighborValue = getOrDefault(
                        centerPositionInMatrix.x() + coordinateInKernel.x() - kernelRadiusX,
                        centerPositionInMatrix.y() + coordinateInKernel.y() - kernelRadiusY,
                        tZero
                );
                return kernel.get(coordinateInKernel.x(), coordinateInKernel.y()).apply(centerValue, neighborValue);
            });
            return window;
        });

        return windows.map(windowReducer);
    }

    public Matrix<Matrix<T>> slidingWindows(int windowWidth, int windowHeight, T zero) {
        return mapWithCoordinates(pair -> {
            PointInt coordinateInMatrix = pair.left();

            Matrix<T> window = repeat(zero, windowWidth, windowHeight);
            window = window.mapWithCoordinates(pair2 -> {
                PointInt coordinateInKernel = pair2.left();
                return getOrDefault(
                        coordinateInMatrix.x() + coordinateInKernel.x(),
                        coordinateInMatrix.y() + coordinateInKernel.y(),
                        zero
                );
            });
            return window;
        });
    }

    public T getOrDefault(PointInt coordinate, T defaultValue) {
        return getOrDefault(Math.toIntExact(coordinate.x()), Math.toIntExact(coordinate.y()), defaultValue);
    }

    public T getOrDefault(int x, int y, T defaultValue) {
        if (isInside(x, y)) {
            return get(x, y);
        } else {
            return defaultValue;
        }
    }

    public int countIf(Predicate<T> predicate) {
        Matrix<Integer> map = map(predicate::test)
                .map(b -> b ? 1 : 0);
        return sum(map);
    }

    public boolean isInside(PointInt coordinate) {
        return isInside(Math.toIntExact(coordinate.x()), Math.toIntExact(coordinate.y()));
    }

    public boolean isInside(int x, int y) {
        return x >= 0 && y >= 0 && x < width() && y < height();
    }

    public Matrix<T> selectRows(JList<Integer> indices) {
        JList<JList<T>> newMatrix = indices.map(this::getRow);
        return new Matrix<>(newMatrix);
    }

    public Matrix<T> selectColumns(JList<Integer> indices) {
        if (indices.isEmpty()) {
            throw new IllegalArgumentException("You can't select \"no columns\"");
        }
        JList<JList<T>> newMatrix = indices.map(this::getColumn);
        return new Matrix<>(newMatrix)
                .transpose();
    }

    public enum Convolution {
        SHRINK_WITH_KERNEL,
        PRESERVE_SIZE
    }

    @Override
    public String toString() {
        return "Matrix{" +width()+"x"+height()
                + rows +
                '}';
    }

    public String toStringDense() {
        return rows()
                .map(row -> row.stream().map(Object::toString).collect(Collectors.joining()))
                .stream().collect(Collectors.joining("\n"));
    }

}
