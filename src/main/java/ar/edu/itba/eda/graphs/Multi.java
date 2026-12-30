package ar.edu.itba.eda.graphs;

public class Multi<V,E> extends AdjacencyListGraph<V,E> {

    protected Multi(boolean isDirected, boolean acceptSelfLoops, boolean isWeighted) {
        super(false, isDirected, acceptSelfLoops, isWeighted);

    }

    @Override
    public void addEdge(V aVertex, V otherVertex, E theEdge) {

        // validacion y creacion de vertices si fuera necesario
        super.addEdge(aVertex, otherVertex, theEdge);

        storeEdge(aVertex, otherVertex, theEdge);
    }

    @Override
    public boolean removeEdge(V aVertex, V otherVertex) {
        throw new UnsupportedOperationException(
                type + ": removeEdge without edge properties is ambiguous, use removeEdge(v1, v2, edge)");
    }

    @Override
    public boolean removeEdge(V aVertex, V otherVertex, E theEdge) {
        if (theEdge == null)
            throw new IllegalArgumentException(Messages.getString("removeEdgeParamCannotBeNull"));

        // borra todas las apariciones con esas propiedades
        return deleteEdges(aVertex, otherVertex, edge -> theEdge.equals(edge));
    }

}
