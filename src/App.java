import java.util.*;

public class App {
    public static void main(String[] args) {
        // Crear algunos jugadores con diferentes puntajes
        Jugador<Integer> j1 = new Jugador<>(1, "Ana", 85);
        Jugador<Integer> j2 = new Jugador<>(2, "Luis", 92);
        Jugador<Integer> j3 = new Jugador<>(3, "Marta", 70);
        Jugador<Integer> j4 = new Jugador<>(4, "Juan", 95);
        Jugador<Integer> j5 = new Jugador<>(5, "Sofia", 80);
        Jugador<Integer> j6 = new Jugador<>(6, "Pedro", 88);

        // Crear AVL e insertar jugadores
        AVL<Jugador<Integer>> avl = new AVL<>();
        avl.insertar(j1);
        avl.insertar(j2);
        avl.insertar(j3);
        avl.insertar(j4);
        avl.insertar(j5);
        avl.insertar(j6);

        System.out.println("Jugadores en orden (por puntaje):");
        avl.inOrden();

        // Buscar los 3 mejores jugadores entre 80 y 95
        int p_min = 80;
        int p_max = 95;
        int k = 3;
        List<Jugador<Integer>> mejores = kMejoresEnRango(avl, p_min, p_max, k);

        System.out.println("\nLos " + k + " mejores jugadores con puntaje entre " + p_min + " y " + p_max + ":");
        for (Jugador<Integer> jugador : mejores) {
            System.out.println(jugador + " - Puntaje: " + jugador.getCalificacion());
        }
    }

    public static List<Jugador<Integer>> kMejoresEnRango(AVL<Jugador<Integer>> avl, int p_min, int p_max, int k) {

        List<Jugador<Integer>> resultado = new ArrayList<>();
        kMejoresEnRangoRec(avl.raiz, p_min, p_max, k, resultado);
        return resultado;
    }

    private static void kMejoresEnRangoRec(AVL<Jugador<Integer>>.Nodo<Jugador<Integer>> nodo, int p_min, int p_max, int k, List<Jugador<Integer>> resultado) {
        if (nodo == null || resultado.size() >= k) return;

        // Recorrido reverso para mayores primero
        if (nodo.elem.getCalificacion() <= p_max) {
            kMejoresEnRangoRec(nodo.der, p_min, p_max, k, resultado);
        }

        if (nodo.elem.getCalificacion() >= p_min && nodo.elem.getCalificacion() <= p_max && resultado.size() < k) {
            resultado.add(nodo.elem);
        }

        if (nodo.elem.getCalificacion() >= p_min) {
            kMejoresEnRangoRec(nodo.izq, p_min, p_max, k, resultado);
        }
    }
}
