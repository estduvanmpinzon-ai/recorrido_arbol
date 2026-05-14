package recorrido_arbol;

public class NodoArbol<T> {

    private T dato;
    private NodoArbol[] hijo;

    // Constructor con parámetros
    public NodoArbol(T dato, NodoArbol[] hijo) {
        this.dato = dato;
        this.hijo = hijo;
    }

    // Constructor vacío
    public NodoArbol() {

    }

    // Getter de dato
    public T getDato() {
        return dato;
    }

    // Getter de hijo
    public NodoArbol[] getHijo() {
        return hijo;
    }

    // Setter de dato
    public void setDato(T dato) {
        this.dato = dato;
    }

    // Setter de hijo
    public void setHijo(NodoArbol[] hijo) {
        this.hijo = hijo;
    }

    // Método preOrden
    public void preOrden() {

        System.out.print(this.dato);

        if (hijo == null)
            return;

        for (NodoArbol n : hijo) {

            if (n != null) {
                System.out.print(", ");
                n.preOrden();
            }
        }
    }
}