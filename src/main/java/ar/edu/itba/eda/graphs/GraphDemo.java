package ar.edu.itba.eda.graphs;

import ar.edu.itba.eda.graphs.GraphService.*;

public class GraphDemo {
    public static void main(String[] args) {

        // Caso A: simple, no dirigido, sin lazos, sin peso
        GraphService<Character, EmptyEdgeProp> a = new GraphBuilder<Character, EmptyEdgeProp>()
                .withMultiplicity(Multiplicity.SIMPLE)
                .withDirected(EdgeMode.UNDIRECTED)
                .withAcceptSelfLoop(SelfLoop.NO)
                .withAcceptWeight(Weight.NO)
                .build();
        a.addEdge('E', 'B', new EmptyEdgeProp());
        a.addEdge('A', 'B', new EmptyEdgeProp());
        a.addEdge('F', 'B', new EmptyEdgeProp());
        a.addVertex('D');
        a.addVertex('G');
        a.addEdge('E', 'F', new EmptyEdgeProp());
        a.addEdge('F', 'A', new EmptyEdgeProp());
        a.addEdge('F', 'G', new EmptyEdgeProp());
        a.addEdge('U', 'G', new EmptyEdgeProp());
        a.addEdge('T', 'U', new EmptyEdgeProp());
        a.addEdge('C', 'G', new EmptyEdgeProp());
        System.out.println("A: " + a.numberOfEdges()); // 9

        // Caso B: igual que A pero aceptando lazos
        GraphService<Character, EmptyEdgeProp> b = new GraphBuilder<Character, EmptyEdgeProp>()
                .withMultiplicity(Multiplicity.SIMPLE)
                .withDirected(EdgeMode.UNDIRECTED)
                .withAcceptSelfLoop(SelfLoop.YES)
                .withAcceptWeight(Weight.NO)
                .build();
        b.addEdge('E', 'B', new EmptyEdgeProp());
        b.addEdge('A', 'B', new EmptyEdgeProp());
        b.addEdge('F', 'B', new EmptyEdgeProp());
        b.addVertex('D');
        b.addVertex('G');
        b.addEdge('E', 'F', new EmptyEdgeProp());
        b.addEdge('F', 'A', new EmptyEdgeProp());
        b.addEdge('F', 'G', new EmptyEdgeProp());
        b.addEdge('U', 'G', new EmptyEdgeProp());
        b.addEdge('T', 'U', new EmptyEdgeProp());
        b.addEdge('C', 'G', new EmptyEdgeProp());
        b.addEdge('F', 'F', new EmptyEdgeProp());
        System.out.println("B: " + b.numberOfEdges()); // 10

        // Caso C: multi, no dirigido, con lazos y peso
        GraphService<Character, WeightedEdge> c = new GraphBuilder<Character, WeightedEdge>()
                .withMultiplicity(Multiplicity.MULTIPLE)
                .withDirected(EdgeMode.UNDIRECTED)
                .withAcceptSelfLoop(SelfLoop.YES)
                .withAcceptWeight(Weight.YES)
                .build();
        c.addEdge('E', 'B', new WeightedEdge(3));
        c.addEdge('A', 'B', new WeightedEdge(1));
        c.addEdge('F', 'B', new WeightedEdge(2));
        c.addVertex('D');
        c.addVertex('G');
        c.addEdge('E', 'F', new WeightedEdge(-2));
        c.addEdge('F', 'A', new WeightedEdge(8));
        c.addEdge('F', 'G', new WeightedEdge(2));
        c.addEdge('U', 'G', new WeightedEdge(-10));
        c.addEdge('T', 'U', new WeightedEdge(8));
        c.addEdge('C', 'G', new WeightedEdge(1));
        c.addEdge('G', 'U', new WeightedEdge(0));
        c.addEdge('F', 'F', new WeightedEdge(3));
        c.addEdge('F', 'F', new WeightedEdge(2));
        System.out.println("C: " + c.numberOfEdges()); // 12

        // Caso D: multi, dirigido, con lazos y peso
        GraphService<Character, WeightedEdge> d = new GraphBuilder<Character, WeightedEdge>()
                .withMultiplicity(Multiplicity.MULTIPLE)
                .withDirected(EdgeMode.DIRECTED)
                .withAcceptSelfLoop(SelfLoop.YES)
                .withAcceptWeight(Weight.YES)
                .build();
        d.addVertex('D');
        d.addVertex('G');
        d.addEdge('G', 'F', new WeightedEdge(2));
        d.addEdge('U', 'G', new WeightedEdge(-10));
        d.addEdge('U', 'G', new WeightedEdge(0));
        d.addEdge('F', 'F', new WeightedEdge(3));
        d.addEdge('F', 'F', new WeightedEdge(2));
        System.out.println("D: " + d.numberOfEdges()); // 5

        // 1.3 Caso B (grafo d: multi dirigido)
        System.out.println("inDegree G: " + d.inDegree('G'));   // 2
        System.out.println("outDegree G: " + d.outDegree('G')); // 1
        System.out.println("inDegree F: " + d.inDegree('F'));   // 3
        System.out.println("outDegree F: " + d.outDegree('F')); // 2

        // 1.3 Caso C (grafo c: multi no dirigido)
        System.out.println("degree G: " + c.degree('G')); // 4
        System.out.println("degree F: " + c.degree('F')); // 8

        // 1.3 Caso A (grafo d): degree en dirigido => excepcion
        try {
            d.degree('G');
            System.out.println("ERROR: deberia haber lanzado excepcion");
        } catch (UnsupportedOperationException e) {
            System.out.println("OK, excepcion: " + e.getMessage());
        }

        // 1.4 Caso A: multi dirigido
        GraphService<Character, WeightedEdge> ra = new GraphBuilder<Character, WeightedEdge>()
                .withMultiplicity(Multiplicity.MULTIPLE)
                .withDirected(EdgeMode.DIRECTED)
                .withAcceptSelfLoop(SelfLoop.YES)
                .withAcceptWeight(Weight.YES)
                .build();
        ra.addVertex('D');
        ra.addVertex('G');
        ra.addEdge('G', 'F', new WeightedEdge(2));
        ra.addEdge('U', 'G', new WeightedEdge(-10));
        ra.addEdge('U', 'G', new WeightedEdge(0));
        ra.addEdge('F', 'F', new WeightedEdge(3));
        ra.addEdge('F', 'F', new WeightedEdge(2));
        System.out.println("remove G: " + ra.removeVertex('G'));     // true
        System.out.println("vertices: " + ra.getVertices());          // D, F, U (cualquier orden)
        System.out.println("edges: " + ra.numberOfEdges());           // 2 (los lazos de F)
        System.out.println("outDegree U: " + ra.outDegree('U'));      // 0
        System.out.println("remove G otra vez: " + ra.removeVertex('G')); // false

        // 1.4 Caso B: borrar un vertice aislado
        GraphService<Character, WeightedEdge> rb = new GraphBuilder<Character, WeightedEdge>()
                .withMultiplicity(Multiplicity.MULTIPLE)
                .withDirected(EdgeMode.DIRECTED)
                .withAcceptSelfLoop(SelfLoop.YES)
                .withAcceptWeight(Weight.YES)
                .build();
        rb.addVertex('D');
        rb.addVertex('U');
        rb.addEdge('F', 'F', new WeightedEdge(3));
        rb.addEdge('F', 'F', new WeightedEdge(2));
        System.out.println("remove D: " + rb.removeVertex('D')); // true
        System.out.println("vertices: " + rb.getVertices());     // U, F
        System.out.println("edges: " + rb.numberOfEdges());      // 2

        // 1.4 Caso C: multi no dirigido
        GraphService<Character, WeightedEdge> rc = new GraphBuilder<Character, WeightedEdge>()
                .withMultiplicity(Multiplicity.MULTIPLE)
                .withDirected(EdgeMode.UNDIRECTED)
                .withAcceptSelfLoop(SelfLoop.YES)
                .withAcceptWeight(Weight.YES)
                .build();
        rc.addVertex('D');
        rc.addVertex('G');
        rc.addEdge('G', 'F', new WeightedEdge(2));
        rc.addEdge('U', 'G', new WeightedEdge(-10));
        rc.addEdge('U', 'G', new WeightedEdge(0));
        rc.addEdge('F', 'F', new WeightedEdge(3));
        rc.addEdge('F', 'F', new WeightedEdge(2));
        System.out.println("remove G: " + rc.removeVertex('G')); // true
        System.out.println("edges: " + rc.numberOfEdges());      // 2
        System.out.println("degree F: " + rc.degree('F'));       // 4 (solo los 2 lazos)
        System.out.println("degree U: " + rc.degree('U'));       // 0

        // 1.5 Simple no dirigido
        GraphService<Character, WeightedEdge> s = new GraphBuilder<Character, WeightedEdge>()
                .withMultiplicity(Multiplicity.SIMPLE)
                .withDirected(EdgeMode.UNDIRECTED)
                .withAcceptWeight(Weight.YES)
                .build();
        s.addEdge('E', 'B', new WeightedEdge(3));
        s.addEdge('A', 'B', new WeightedEdge(1));
        System.out.println(s.removeEdge('B', 'E'));                      // true (sentido inverso al alta)
        System.out.println(s.numberOfEdges());                           // 1
        System.out.println(s.degree('E'));                               // 0
        System.out.println(s.removeEdge('B', 'E'));                      // false (ya no esta)
        System.out.println(s.removeEdge('A', 'B', new WeightedEdge(99))); // true (simple ignora el peso)

        // 1.5 Multi no dirigido
        GraphService<Character, WeightedEdge> m = new GraphBuilder<Character, WeightedEdge>()
                .withMultiplicity(Multiplicity.MULTIPLE)
                .withDirected(EdgeMode.UNDIRECTED)
                .withAcceptSelfLoop(SelfLoop.YES)
                .withAcceptWeight(Weight.YES)
                .build();
        m.addEdge('U', 'G', new WeightedEdge(-10));
        m.addEdge('U', 'G', new WeightedEdge(0));
        m.addEdge('F', 'F', new WeightedEdge(3));
        m.addEdge('F', 'F', new WeightedEdge(2));
        System.out.println(m.removeEdge('G', 'U', new WeightedEdge(0))); // true
        System.out.println(m.numberOfEdges());                          // 3
        System.out.println(m.degree('U'));                              // 1
        System.out.println(m.removeEdge('F', 'F', new WeightedEdge(3))); // true
        System.out.println(m.degree('F'));                              // 2 (queda un lazo)
        System.out.println(m.removeEdge('U', 'G', new WeightedEdge(5))); // false (ningun eje pesa 5)
        try {
            m.removeEdge('U', 'G');
            System.out.println("ERROR: deberia haber lanzado excepcion");
        } catch (UnsupportedOperationException e) {
            System.out.println("OK: " + e.getMessage());
        }

        // 1.5 Multi dirigido: borra todas las apariciones iguales y respeta el sentido
        GraphService<Character, WeightedEdge> md = new GraphBuilder<Character, WeightedEdge>()
                .withMultiplicity(Multiplicity.MULTIPLE)
                .withDirected(EdgeMode.DIRECTED)
                .withAcceptWeight(Weight.YES)
                .build();
        md.addEdge('U', 'G', new WeightedEdge(5));
        md.addEdge('U', 'G', new WeightedEdge(5));
        md.addEdge('U', 'G', new WeightedEdge(7));
        System.out.println(md.removeEdge('G', 'U', new WeightedEdge(7))); // false (G -> U no existe)
        System.out.println(md.removeEdge('U', 'G', new WeightedEdge(5))); // true
        System.out.println(md.numberOfEdges());                          // 1 (se fueron los dos de peso 5)

        s.addEdge('E', 'B', new WeightedEdge(3));
        s.addEdge('A', 'B', new WeightedEdge(1));
        s.dump();

        // Ejercicio 2
        a.printBFS('A');   // A B F E G U C T
        a.printDFS('A');   // A B E F G U T C

        for (Character v : a.getBFS('A'))
            System.out.print(v + " ");
        System.out.println();   // igual que printBFS

        for (Character v : a.getDFS('A'))
            System.out.print(v + " ");
        System.out.println();   // igual que printDFS

        // dirigido y multi: desde U solo se llega por las flechas
        d.printBFS('U');   // U G F
        d.printDFS('U');   // U G F

        try {
            a.printBFS('Z');
        } catch (IllegalArgumentException e) {
            System.out.println("OK: " + e.getMessage());   // vertex parameter does not exists
        }

    }
}
