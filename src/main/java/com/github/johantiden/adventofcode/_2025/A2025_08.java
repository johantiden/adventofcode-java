package com.github.johantiden.adventofcode._2025;

import com.github.johantiden.adventofcode.common.Input;
import com.github.johantiden.adventofcode.common.JList;
import com.github.johantiden.adventofcode.common.Lists;
import com.github.johantiden.adventofcode.common.Pair;
import com.github.johantiden.adventofcode.common.Point3dLong;
import com.github.johantiden.adventofcode.common.graph.Graph;

import java.util.Comparator;
import java.util.concurrent.ExecutionException;
import javax.annotation.Nonnull;

public final class A2025_08 {
    public static String EXAMPLE = """
            162,817,812
            57,618,57
            906,360,560
            592,479,940
            352,342,300
            466,668,158
            542,29,236
            431,825,988
            739,650,466
            52,470,668
            216,146,977
            819,987,18
            117,168,530
            805,96,715
            346,949,466
            970,615,88
            941,993,340
            862,61,35
            984,92,344
            425,690,689
            """;
    static final String REAL = Input.readWholeFileAsString("/A2025_08.input.txt");


    public static long a(String input, int numberOfConnections) {
        JList<Point3dLong> points = Input.splitRows(input)
                .map(A2025_08::parseRow);

        JList<Integer> indices = Lists.range(points.size());
        JList<Pair<Integer, Integer>> triangularProduct = Lists.triangularProduct(indices, indices, false);
        JList<Pair<Integer, Integer>> allPossibleConnectionsSorted = triangularProduct
                .sorted(Comparator.comparing(pair -> Point3dLong.distance(points.get(pair.left()), points.get(pair.right()))));
        Graph<Point3dLong> graph = createConnections(numberOfConnections, allPossibleConnectionsSorted, points);

        return calculateResult(graph);
    }

    @Nonnull
    private static Graph<Point3dLong> createConnections(int numberOfConnections, JList<Pair<Integer, Integer>> allPossibleConnectionsSorted, JList<Point3dLong> points) {
        JList<Pair<Integer, Integer>> connectionsToMake = allPossibleConnectionsSorted
                .head(numberOfConnections);

        Graph<Point3dLong> graph = new Graph<>(points, JList.of());

        return createConnections(points, connectionsToMake, graph);
    }

    private static Graph<Point3dLong> createConnections(JList<Point3dLong> points, JList<Pair<Integer, Integer>> connectionsToMake, Graph<Point3dLong> graph) {
        for (int i = 0; i < connectionsToMake.size(); i++) {
            Pair<Integer, Integer> newEdge = connectionsToMake.get(i);
            graph = graph.withUndirectedEdge(points.get(newEdge.left()), points.get(newEdge.right()));
        }
        return graph;
    }

    private static long calculateResult(Graph<Point3dLong> graph) {
        JList<Graph<Point3dLong>> split = graph.splitIntoConnected();
        return calculateResult(split);
    }

    private static Integer calculateResult(JList<Graph<Point3dLong>> split) {
        JList<Integer> threeLargest = split
                .map(Graph::size)
                .sorted(Comparator.<Integer>naturalOrder().reversed())
                .head(3);
        Integer product = threeLargest
                .reduce((a, b) -> a * b);
        return product;
    }

    @Nonnull
    private static Point3dLong parseRow(String row) {
        JList<String> split = Input.split(",", row);
        return new Point3dLong(Long.parseLong(split.get(0)), Long.parseLong(split.get(1)), Long.parseLong(split.get(2)));
    }

    public static long b(String input) throws ExecutionException {
        JList<Point3dLong> nodes = Input.splitRows(input)
                .map(A2025_08::parseRow);

        JList<Integer> indices = Lists.range(nodes.size());
        JList<Pair<Integer, Integer>> triangularProduct = Lists.triangularProduct(indices, indices, false);
        JList<Pair<Integer, Integer>> allPossibleConnectionsSorted = triangularProduct
                .sorted(Comparator.comparing(pair -> Point3dLong.distance(nodes.get(pair.left()), nodes.get(pair.right()))));
        int i = 1;
        Graph<Point3dLong> graph = new Graph<>(nodes, JList.of());

        while (true) {
            Pair<Integer, Integer> connectionToMake = allPossibleConnectionsSorted.get(i);
            JList<Pair<Integer, Integer>> connectionsToMake = JList.of(connectionToMake);

            graph = createConnections(nodes, connectionsToMake, graph);
            JList<Graph<Point3dLong>> split = graph.splitIntoConnected();
            System.out.println("i: " +i+", " + split.size() + " groups left");
            if (split.size() == 1) {
                Pair<Point3dLong, Point3dLong> lastConnectionUsed = connectionToMake
                        .map(nodes::get, nodes::get);
                return lastConnectionUsed.left().x() * lastConnectionUsed.right().x();
            }
            i++;
        }
    }
}
