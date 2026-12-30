package ar.edu.itba.eda.graphs;

import java.util.*;
import java.util.function.Predicate;

abstract public class AdjacencyListGraph<V, E> implements GraphService<V, E> {

    private boolean isSimple;
    protected boolean isDirected;
    private boolean acceptSelfLoop;
    private boolean isWeighted;
    protected String type;

    // HashMap no respeta el orden de insercion. En el testing considerar eso
    private Map<V,Collection<InternalEdge>> adjacencyList= new HashMap<>();

    // respeta el orden de llegada y facilita el testing
    //  private Map<V,Collection<InternalEdge>> adjacencyList= new LinkedHashMap<>();

    protected   Map<V,  Collection<AdjacencyListGraph<V, E>.InternalEdge>> getAdjacencyList() {
        return adjacencyList;
    }

    // guarda el eje respetando si el grafo es dirigido o no
    protected void storeEdge(V aVertex, V otherVertex, E theEdge) {
        getAdjacencyList().get(aVertex).add(new InternalEdge(theEdge, otherVertex));

        if (!isDirected)
            getAdjacencyList().get(otherVertex).add(new InternalEdge(theEdge, aVertex));
    }

    protected AdjacencyListGraph(boolean isSimple, boolean isDirected, boolean acceptSelfLoop, boolean isWeighted) {
        this.isSimple = isSimple;
        this.isDirected = isDirected;
        this.acceptSelfLoop= acceptSelfLoop;
        this.isWeighted = isWeighted;

        this.type = String.format("%s %sWeighted %sGraph with %sSelfLoop",
                isSimple ? "Simple" : "Multi", isWeighted ? "" : "Non-",
                isDirected ? "Di" : "", acceptSelfLoop? "":"No ");
    }

    @Override
    public String getType() {
        return type;
    }

    @Override
    public void addVertex(V aVertex) {

        if (aVertex == null )
        throw new IllegalArgumentException(Messages.getString("addVertexParamCannotBeNull"));

        // no edges yet
        getAdjacencyList().putIfAbsent(aVertex,
                new ArrayList<InternalEdge>());
    }

    @Override
    public int numberOfVertices() {
        return getVertices().size();
    }

    @Override
    public Collection<V> getVertices() {
        return getAdjacencyList().keySet() ;
    }

    @Override
    public int numberOfEdges() {
        int total = 0;

        for (Collection<InternalEdge> edges : getAdjacencyList().values())
            total += edges.size();

        // en no dirigido cada eje esta guardado en ambos extremos !!!!!
        return isDirected ? total : total / 2;
    }

    @Override
    public void addEdge(V aVertex, V otherVertex, E theEdge) {

        // validation!!!!
        if (aVertex == null || otherVertex == null || theEdge == null)
            throw new IllegalArgumentException(Messages.getString("addEdgeParamCannotBeNull"));

        // es con peso? debe tener implementado el metodo double getWeight()
        if (isWeighted) {
            // reflection
            Class<? extends Object> c = theEdge.getClass();
            try {
                c.getDeclaredMethod("getWeight");
            } catch (NoSuchMethodException | SecurityException e) {
                throw new RuntimeException(
                        type + " is weighted but the method double getWeighed() is not declared in theEdge");
            }
        }

        if (! acceptSelfLoop && aVertex.equals(otherVertex)) {
            throw new RuntimeException(String.format("%s does not accept self loops between %s and %s" ,
                    type, aVertex, otherVertex) );
        }

        // if any of the vertex is not presented, the node is created automatically
        addVertex(aVertex);
        addVertex(otherVertex);

    }

    @Override
    public boolean removeVertex(V aVertex) {
        // saca el vertice y sus ejes salientes de una vez
        Collection<InternalEdge> ownEdges = getAdjacencyList().remove(aVertex);
        if (ownEdges == null)
            return false;

        if (isDirected) {
            // los ejes entrantes pueden estar en cualquier lista
            for (Collection<InternalEdge> edges : getAdjacencyList().values())
                edges.removeIf(internalEdge -> internalEdge.target.equals(aVertex));
        }
        else {
            // solo tocamos las listas de sus vecinos
            Set<V> neighbors = new HashSet<>();
            for (InternalEdge internalEdge : ownEdges)
                neighbors.add(internalEdge.target);

            for (V neighbor : neighbors)
                if (!neighbor.equals(aVertex))
                    getAdjacencyList().get(neighbor).removeIf(internalEdge -> internalEdge.target.equals(aVertex));
        }

        return true;
    }

    // borra los ejes aVertex-otherVertex cuyas propiedades cumplan matches
    protected boolean deleteEdges(V aVertex, V otherVertex, Predicate<E> matches) {
        if (aVertex == null || otherVertex == null)
            throw new IllegalArgumentException(Messages.getString("removeEdgeParamCannotBeNull"));

        Collection<InternalEdge> edges = getAdjacencyList().get(aVertex);
        if (edges == null || !getAdjacencyList().containsKey(otherVertex))
            return false;

        boolean removed = edges.removeIf(
                internalEdge -> internalEdge.target.equals(otherVertex) && matches.test(internalEdge.edge));

        // en no dirigido tambien esta guardado del otro lado
        if (removed && !isDirected)
            getAdjacencyList().get(otherVertex).removeIf(
                    internalEdge -> internalEdge.target.equals(aVertex) && matches.test(internalEdge.edge));

        return removed;
    }

    @Override
    public void dump() {
        System.out.println(type);

        System.out.println("Vertexes:");
        StringBuilder vertexes = new StringBuilder();
        for (V aVertex : getVertices())
            vertexes.append(String.format("(%s) ", aVertex));
        System.out.println(vertexes.toString().trim());

        System.out.println("Edges:");
        String connector = isDirected ? "->" : "--";
        for (Map.Entry<V, Collection<InternalEdge>> entry : getAdjacencyList().entrySet())
            for (InternalEdge internalEdge : entry.getValue())
                System.out.println(String.format("(%s) %s (%s) %s",
                        entry.getKey(), connector, internalEdge.target, internalEdge.edge));
    }

    //para grafos only:
    @Override
    public int degree(V aVertex) {
        if (isDirected)
            throw new UnsupportedOperationException(Messages.getString("degreeGraphParameterError"));

        checkVertexExists(aVertex);

        // lazos guardados dos veces => ya cuentan doble
        return getAdjacencyList().get(aVertex).size();
    }

    //para digrafos only:
    @Override
    public int inDegree(V aVertex) {
        if (!isDirected)
            throw new UnsupportedOperationException(Messages.getString("inDegreeGraphParameterError"));

        checkVertexExists(aVertex);

        // hay que mirar todas las listas: quien apunta a aVertex
        int count = 0;
        for (Collection<InternalEdge> edges : getAdjacencyList().values())
            for (InternalEdge internalEdge : edges)
                if (internalEdge.target.equals(aVertex))
                    count++;

        return count;
    }

    @Override
    public int outDegree(V aVertex) {
        if (!isDirected)
            throw new UnsupportedOperationException(Messages.getString("outDegreeGraphParameterError"));

        checkVertexExists(aVertex);

        return getAdjacencyList().get(aVertex).size();
    }

    private void checkVertexExists(V aVertex) {
        if (aVertex == null || !getAdjacencyList().containsKey(aVertex))
            throw new IllegalArgumentException(Messages.getString("vertexParamError"));
    }

    // ---------- BFS ----------

    @Override
    public Iterable<V> getBFS(V vertex) {
        checkVertexExists(vertex);

        // cada llamada a iterator() arranca un recorrido nuevo
        return () -> new Iterator<V>() {
            private final Queue<V> queue = new ArrayDeque<>(List.of(vertex));
            private final Set<V> visited = new HashSet<>(List.of(vertex));

            @Override
            public boolean hasNext() {
                return !queue.isEmpty();
            }

            @Override
            public V next() {
                if (!hasNext())
                    throw new NoSuchElementException();

                V current = queue.poll();
                for (InternalEdge internalEdge : getAdjacencyList().get(current))
                    if (visited.add(internalEdge.target))   // marca al encolar
                        queue.add(internalEdge.target);

                return current;
            }
        };
    }

    @Override
    public void printBFS(V vertex) {
        for (V aVertex : getBFS(vertex))
            System.out.print(aVertex + " ");
        System.out.println();
    }

    // ---------- DFS recursivo ----------

    @Override
    public void printDFS(V vertex) {
        checkVertexExists(vertex);
        printDFS(vertex, new HashSet<>());
        System.out.println();
    }

    private void printDFS(V current, Set<V> visited) {
        visited.add(current);
        System.out.print(current + " ");

        for (InternalEdge internalEdge : getAdjacencyList().get(current))
            if (!visited.contains(internalEdge.target))
                printDFS(internalEdge.target, visited);
    }

    // ---------- DFS iterativo ----------

    @Override
    public Iterable<V> getDFS(V vertex) {
        checkVertexExists(vertex);

        return () -> new Iterator<V>() {
            private final Deque<V> stack = new ArrayDeque<>(List.of(vertex));
            private final Set<V> visited = new HashSet<>();

            @Override
            public boolean hasNext() {
                // descarta los que ya se visitaron por otro camino
                while (!stack.isEmpty() && visited.contains(stack.peek()))
                    stack.pop();
                return !stack.isEmpty();
            }

            @Override
            public V next() {
                if (!hasNext())
                    throw new NoSuchElementException();

                V current = stack.pop();
                visited.add(current);   // marca al desapilar

                // apila al reves para visitar en el mismo orden que el recursivo
                List<InternalEdge> edges = new ArrayList<>(getAdjacencyList().get(current));
                for (int i = edges.size() - 1; i >= 0; i--)
                    if (!visited.contains(edges.get(i).target))
                        stack.push(edges.get(i).target);

                return current;
            }
        };
    }

    class InternalEdge {
        E edge;
        V target;

        InternalEdge(E propEdge, V target) {
            this.target = target;
            this.edge = propEdge;
        }

        @Override
        public boolean equals(Object obj) {
            @SuppressWarnings("unchecked")
            InternalEdge aux = (InternalEdge) obj;

            return ((edge == null && aux.edge == null) || (edge != null && edge.equals(aux.edge)))
                    && target.equals(aux.target);
        }

        @Override
        public int hashCode() {
            return target.hashCode();
        }

        @Override
        public String toString() {
            return String.format("-[%s]-(%s)", edge, target);
        }
    }

}
