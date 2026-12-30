package ar.edu.itba.eda.lists;

// lista simplemente encadenada, no acepta repetidos (false e ignora) ni nulls (exception)
public class SortedLinkedList<T extends Comparable<? super T>> implements SortedListService<T> {

    private Node root;

    // insert resuelto todo en la clase SortedLinkedList, iterativo
    @Override
    public boolean insert(T data) {

        if (data == null)
            throw new IllegalArgumentException("data cannot be null");

        Node prev = null;
        Node current = root;

        while (current != null && current.data.compareTo(data) < 0) {
            // avanzo
            prev = current;
            current = current.next;
        }

        // repetido?
        if (current != null && current.data.compareTo(data) == 0) {
            System.err.println(String.format("Insertion failed. %s repeated", data));
            return false;
        }

        Node aux = new Node(data, current);
        // es el lugar para colocarlo
        if (current == root) {
            // el primero es un caso especial: cambia root
            root = aux;
        } else {
            // nodo interno
            prev.next = aux;
        }

        return true;
    }

    // find resuelto todo en la clase SortedLinkedList, iterativo
    @Override
    public boolean find(T data) {
        if (data == null)
            return false;

        Node current = root;
        while (current != null && current.data.compareTo(data) < 0) {
            current = current.next;
        }
        return current != null && current.data.compareTo(data) == 0;
    }

    // remove resuelto todo en la clase SortedLinkedList, iterativo
    @Override
    public boolean remove(T data) {
        if (data == null)
            return false;

        Node prev = null;
        Node current = root;

        while (current != null && current.data.compareTo(data) < 0) {
            prev = current;
            current = current.next;
        }

        // no lo encontro
        if (current == null || current.data.compareTo(data) != 0)
            return false;

        // lo encontro: lo desconecto
        if (current == root) {
            root = current.next;
        } else {
            prev.next = current.next;
        }

        return true;
    }

    // delete resuelto todo en la clase SortedLinkedList, recursivo
    //  @Override
    public boolean remove2(T data) {
        if (data == null)
            return false;

        boolean[] rta = new boolean[1];
        root = removeRec(data, root, rta);
        return rta[0];
    }

    public Node removeRec(T data, Node current, boolean[] rta) {
        if (current == null) {
            // no lo encontre
            rta[0] = false;
            return null;
        }

        int cmp = current.data.compareTo(data);

        if (cmp == 0) {
            // lo encontre: lo saco devolviendo el siguiente en su lugar
            rta[0] = true;
            return current.next;
        }

        if (cmp > 0) {
            // ya me pase de donde deberia estar: no esta
            rta[0] = false;
            return current;
        }

        // todavia no llegue: sigo buscando mas adelante
        current.next = removeRec(data, current.next, rta);
        return current;
    }

    // delete resuelto delegando al nodo
//  @Override
    public boolean remove3(T data) {
        if (data == null || root == null)
            return false;

        boolean[] rta = new boolean[1];
        root = root.remove(data, rta);
        return rta[0];
    }

    @Override
    public boolean isEmpty() {
        return root == null;
    }

    @Override
    public int size() {
        int rta = 0;

        Node current = root;

        while (current != null) {
            // avanzo
            rta++;
            current = current.next;
        }
        return rta;
    }

    @Override
    public void dump() {
        Node current = root;

        while (current != null) {
            // avanzo
            System.out.println(current.data);
            current = current.next;
        }
    }

    @Override
    public boolean equals(Object other) {
        if (other == null || !(other instanceof SortedLinkedList))
            return false;

        @SuppressWarnings("unchecked")
        SortedLinkedList<T> auxi = (SortedLinkedList<T>) other;

        Node current = root;
        Node currentOther = auxi.root;
        while (current != null && currentOther != null) {
            if (current.data.compareTo(currentOther.data) != 0)
                return false;

            // por ahora si, avanzo ambas
            current = current.next;
            currentOther = currentOther.next;
        }

        return current == null && currentOther == null;

    }

    // -1 si no lo encontro
    protected int getPos(T data) {
        Node current = root;
        int pos = 0;

        while (current != null) {
            if (current.data.compareTo(data) == 0)
                return pos;

            // avanzo
            current = current.next;
            pos++;
        }
        return -1;
    }

    @Override
    public T getMin() {
        if (root == null)
            return null;

        return root.data;
    }

    @Override
    public T getMax() {

        if (root == null)
            return null;

        Node current = root;

        while (current.next != null) {
            // avanzo
            current = current.next;
        }

        return current.data;
    }

    private final class Node {
        private T data;
        private Node next;

        private Node(T data, Node next) {
            this.data = data;
            this.next = next;
        }

        // remove delegado: este nodo se borra a si mismo (o delega en el siguiente)
        // y devuelve cual deberia quedar en su lugar
        private Node remove(T data, boolean[] rta) {
            int cmp = this.data.compareTo(data);

            if (cmp == 0) {
                // soy yo: me saco devolviendo el siguiente
                rta[0] = true;
                return this.next;
            }

            if (cmp > 0 || this.next == null) {
                // ya me pase de donde deberia estar, o no hay mas lista: no esta
                rta[0] = false;
                return this;
            }

            // todavia no llegue: delego en el siguiente
            this.next = this.next.remove(data, rta);
            return this;
        }
    }

    public static void main(String[] args) {
        SortedLinkedList<String> l = new SortedLinkedList<>();

        System.out.println("lista " + (l.isEmpty() ? "" : "NO") + " vacia");
        System.out.println(l.size());
        System.out.println(l.getMin());
        System.out.println(l.getMax());
        System.out.println();

        System.out.println(l.insert("hola"));
        l.dump();
        System.out.println();

        System.out.println("lista " + (l.isEmpty() ? "" : "NO") + " vacia");
        System.out.println();

        System.out.println(l.insert("tal"));
        l.dump();
        System.out.println();

        System.out.println(l.insert("ah"));
        l.dump();
        System.out.println();

        System.out.println(l.insert("veo"));
        l.dump();
        System.out.println();

        System.out.println(l.insert("bio"));
        l.dump();
        System.out.println();

        System.out.println(l.insert("tito"));
        l.dump();

    }
}
