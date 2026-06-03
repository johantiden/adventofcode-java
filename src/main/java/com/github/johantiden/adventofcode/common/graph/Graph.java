package com.github.johantiden.adventofcode.common.graph;

import com.github.johantiden.adventofcode.common.JList;
import com.github.johantiden.adventofcode.common.JSet;
import com.github.johantiden.adventofcode.common.Lists;
import com.github.johantiden.adventofcode.common.Pair;

import java.util.Comparator;

public record Graph<T>(JList<T> nodes, JList<Pair<T, T>> edges) {
    public Graph<T> withUndirectedEdge(T from, T to) {
        JList<Pair<T, T>> newEdges = edges.plus(new Pair<>(from, to));
        return new Graph<>(nodes, newEdges);
    }

    public JList<Graph<T>> splitIntoConnected() {
        if (nodes.isEmpty()) {
            return JList.of();
        }

        T first = nodes.getFirst();
        JSet<T> allNeighbors = findNeighborsRecursive(JSet.of(), first);
        JList<Integer> indices = allNeighbors.map(nodes::indexOf).sorted(Comparator.naturalOrder());
        Graph<T> firstSubGraph = selectNodes(indices);

        JList<Integer> complementIndices = Lists.range(nodes.size()).minusAll(indices);
        if (complementIndices.isEmpty()) {
            return JList.of(firstSubGraph);
        } else {
            Graph<T> complementGraph = selectNodes(complementIndices);
            return JList.of(firstSubGraph).plusAll(complementGraph.splitIntoConnected());
        }
    }

    public Graph<T> selectNodes(JList<Integer> indices) {
        JList<T> newNodes = nodes.select(indices);
        JList<Pair<T, T>> newEdges = edges.filter(p ->
                newNodes.contains(p.left()) ||
                        newNodes.contains(p.right()));
        return new Graph<>(newNodes, newEdges);
    }

    private JSet<T> findNeighborsRecursive(JSet<T> set, T node) {
        if (set.contains(node)) {
            return set;
        }
        set = set.plus(node);

        JSet<T> immediateNeighbors = getImmediateNeighbors(node);
        for (T t : immediateNeighbors.iterable()) {
            set = set.plusAll(findNeighborsRecursive(set, t));
        }

        return set;
    }

    public JSet<T> getImmediateNeighbors(T node) {
        JList<Pair<T, T>> edgesOfInterest = findEdgesOfInterest(node);
        return JSet.of(node)
                .plusAll(edgesOfInterest.map(Pair::left))
                .plusAll(edgesOfInterest.map(Pair::right))
                .minus(node);
    }

    private JList<Pair<T, T>> findEdgesOfInterest(T node) {
        return edges.filter(p -> p.left().equals(node) || p.right().equals(node));
    }

    public int size() {
        return nodes.size();
    }
}
