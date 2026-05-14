package recorrido_arbol;

public class Main {

    public static void main(String[] args) {

        NodoArbol<Integer> tree = new NodoArbol<Integer>();

        tree.setDato(45);

        NodoArbol[] arrNodoArbol = {
            new NodoArbol(23, null),
            new NodoArbol(11, null)
        };

        tree.setHijo(arrNodoArbol);

        tree.preOrden();

        tree.getHijo()[0].setDato(50);
        tree.getHijo()[1].setDato(-50);
    }
}