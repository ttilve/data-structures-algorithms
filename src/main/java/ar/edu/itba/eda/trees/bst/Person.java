package ar.edu.itba.eda.trees.bst;

public class Person implements Comparable<Person> {

    private final int legajo;
    private final String nombre;

    public Person(int legajo, String nombre) {
        this.legajo = legajo;
        this.nombre = nombre;
    }

    public int getLegajo() {
        return legajo;
    }

    public String getNombre() {
        return nombre;
    }

    // el BST ordena por legajo
    @Override
    public int compareTo(Person other) {
        return Integer.compare(legajo, other.legajo);
    }

    @Override
    public String toString() {
        return legajo + "\n" + nombre;
    }
}
