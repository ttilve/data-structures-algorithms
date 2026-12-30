package ar.edu.itba.eda.graphs.center;

import ar.edu.itba.eda.graphs.EmptyEdgeProp;
import java.util.*;

public class UndirectedGraph<V, E> {

    private final Map<V, Collection<InternalEdge>> adjacencyList = new HashMap<>();

    public UndirectedGraph() {
    }

    protected Map<V, Collection<InternalEdge>> getAdjacencyList() {
        return adjacencyList;
    }

    public void addVertex(V aVertex) {
        if (aVertex == null)
            throw new IllegalArgumentException("el vertice no puede ser null");
        adjacencyList.putIfAbsent(aVertex, new ArrayList<>());
    }

    public void addEdge(V aVertex, V otherVertex, E theEdge) {
        if (aVertex == null || otherVertex == null || theEdge == null)
            throw new IllegalArgumentException("los vertices o ejes no pueden ser null");
        if (aVertex.equals(otherVertex))
            throw new RuntimeException("no se aceptan Loops");

        addVertex(aVertex);
        addVertex(otherVertex);

        if (existsEdge(aVertex, otherVertex))
            throw new RuntimeException("no se aceptan multiples ejes entre dos vertices");

        adjacencyList.get(aVertex).add(new InternalEdge(theEdge, otherVertex));
        adjacencyList.get(otherVertex).add(new InternalEdge(theEdge, aVertex));
    }

    private boolean existsEdge(V aVertex, V otherVertex) {
        for (InternalEdge internalEdge : adjacencyList.get(aVertex))
            if (internalEdge.target.equals(otherVertex))
                return true;
        return false;
    }

    public int numberOfVertices() {
        return adjacencyList.size();
    }

    public int numberOfEdges() {
        int entries = 0;
        for (Collection<InternalEdge> edges : adjacencyList.values())
            entries += edges.size();
        return entries / 2;
    }

    public Set<V> getVertices() {
        return adjacencyList.keySet();
    }

    public void dump() {
        System.out.println("Vertices:");
        for (V vertex : adjacencyList.keySet())
            System.out.print("(" + vertex + ") ");
        System.out.println();
        System.out.println("Edges:");
        for (Map.Entry<V, Collection<InternalEdge>> entry : adjacencyList.entrySet())
            for (InternalEdge internalEdge : entry.getValue())
                System.out.println(String.format("(%s) -- (%s) %s", entry.getKey(),
                        internalEdge.target, internalEdge.propEdge));
    }

    class InternalEdge {
        final E propEdge;
        final V target;

        InternalEdge(E propEdge, V target) {
            this.propEdge = propEdge;
            this.target = target;
        }

        @Override
        public String toString() {
            return String.format("-> %s %s", target, propEdge);
        }
    }

    public Set<V> center() {
        Set<V> center = new HashSet<>();
        int minEccentricity = Integer.MAX_VALUE;

        for (V source : adjacencyList.keySet()) {
            int eccentricity = excentricidad(source);

            if (eccentricity < minEccentricity) { // si encuentro una excentricidad menor que la anterior actualizo el centro
                minEccentricity = eccentricity;
                center.clear();
                center.add(source);
            } else if (eccentricity == minEccentricity) {
                center.add(source);
            }
        }

        return center;
    }

    private int excentricidad(V source) { //hago un bfs desde source, la excentricidad es la mayor de la distancias
        Map<V, Integer> distance = new HashMap<>();
        Queue<V> queue = new LinkedList<>();

        distance.put(source, 0);
        queue.add(source);
        int max = 0;

        while (!queue.isEmpty()) {
            V current = queue.remove();
            int d = distance.get(current);
            max = Math.max(max, d);

            for (InternalEdge edge : adjacencyList.get(current)) {
                if (!distance.containsKey(edge.target)) {
                    distance.put(edge.target, d + 1);
                    queue.add(edge.target);
                }
            }
        }

        return max;
    }

    public static void main(String[] args) {
        UndirectedGraph<String, EmptyEdgeProp> g = new UndirectedGraph<>();

        g.addEdge("A", "B", new EmptyEdgeProp() );
        g.addEdge("B", "F", new EmptyEdgeProp() );
        g.addEdge("B", "C", new EmptyEdgeProp() );
        g.addEdge("C", "D", new EmptyEdgeProp() );
        g.addEdge("D", "E", new EmptyEdgeProp() );
        g.addEdge("A", "C", new EmptyEdgeProp() );
        g.addEdge("F", "D", new EmptyEdgeProp() );

        g.dump();

        Set<String> res = g.center();
        System.out.println(res);
    }

}
