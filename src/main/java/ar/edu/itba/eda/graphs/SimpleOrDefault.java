package ar.edu.itba.eda.graphs;

public class SimpleOrDefault<V,E> extends AdjacencyListGraph<V,E> {

    protected SimpleOrDefault(boolean isDirected, boolean acceptSelfLoops, boolean isWeighted) {
        super(true, isDirected, acceptSelfLoops, isWeighted);

    }

    @Override
    public void addEdge(V aVertex, V otherVertex, E theEdge) {

        // validacion y creacion de vertices si fuera necesario
        super.addEdge(aVertex, otherVertex, theEdge);

        // simple: a lo sumo un eje entre el par (sin importar sus propiedades)
        for (InternalEdge internalEdge : getAdjacencyList().get(aVertex)) {
            if (internalEdge.target.equals(otherVertex))
                throw new IllegalArgumentException(String.format(
                        Messages.getString("addEdgeSimpleOrDefaultError"), aVertex, otherVertex));
        }

        storeEdge(aVertex, otherVertex, theEdge);
    }

    @Override
    public boolean removeEdge(V aVertex, V otherVertex) {
        return deleteEdges(aVertex, otherVertex, edge -> true);
    }

    @Override
    public boolean removeEdge(V aVertex, V otherVertex, E theEdge) {
        if (theEdge == null)
            throw new IllegalArgumentException(Messages.getString("removeEdgeParamCannotBeNull"));

        // simple: a lo sumo hay uno, las propiedades no importan
        return removeEdge(aVertex, otherVertex);
    }

}
