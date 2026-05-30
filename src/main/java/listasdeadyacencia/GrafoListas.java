/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package listasdeadyacencia;

import java.util.ArrayList;

/**@author ROMA
 */
public class GrafoListas {
    private ArrayList<Nodo> vertices;

    public GrafoListas() {
        vertices = new ArrayList<>();
    }

    // Agregar vértice
    public void agregarVertice(int valor) {
        vertices.add(new Nodo(valor));
    }

    // Agregar arco dirigido
    public void agregarArco(int origen, int destino) {
        vertices.get(origen).adyacentes.add(destino);
    }

    // Eliminar arco dirigido
    public void eliminarArco(int origen, int destino) {
        vertices.get(origen).adyacentes.remove(Integer.valueOf(destino));
    }

    // Grado saliente
    public int gradoSaliente(int v) {
        return vertices.get(v).adyacentes.size();
    }

    // Grado entrante
    public int gradoEntrante(int v) {
        int grado = 0;
        for (Nodo nodo : vertices) {
            if (nodo.adyacentes.contains(v)) {
                grado++;
            }
        }
        return grado;
    }

    // R(v): vértices alcanzables directamente
    public ArrayList<Integer> R(int v) {
        return new ArrayList<>(vertices.get(v).adyacentes);
    }

    // L(v): vértices que llegan directamente a v
    public ArrayList<Integer> L(int v) {
        ArrayList<Integer> list = new ArrayList<>();
        for (Nodo nodo : vertices) {
            if (nodo.adyacentes.contains(v)) {
                list.add(nodo.valor);
            }
        }
        return list;
    }

    // Rext(v): vértices alcanzables (DFS)
    public ArrayList<Integer> Rext(int v) {
        boolean[] visitado = new boolean[vertices.size()];
        ArrayList<Integer> list = new ArrayList<>();
        dfsR(v, visitado, list);
        list.remove(Integer.valueOf(v)); // quitar v si aparece
        return list;
    }

    private void dfsR(int v, boolean[] visitado, ArrayList<Integer> list) {
        visitado[v] = true;
        for (int ady : vertices.get(v).adyacentes) {
            if (!visitado[ady]) {
                list.add(ady);
                dfsR(ady, visitado, list);
            }
        }
    }

    // Lext(v): vértices que llegan a v (DFS inverso)
    public ArrayList<Integer> Lext(int v) {
        boolean[] visitado = new boolean[vertices.size()];
        ArrayList<Integer> list = new ArrayList<>();
        dfsL(v, visitado, list);
        list.remove(Integer.valueOf(v));
        return list;
    }

    private void dfsL(int v, boolean[] visitado, ArrayList<Integer> list) {
        visitado[v] = true;
        for (Nodo nodo : vertices) {
            if (nodo.adyacentes.contains(v) && !visitado[nodo.valor]) {
                list.add(nodo.valor);
                dfsL(nodo.valor, visitado, list);
            }
        }
    }

    // Mostrar lista de adyacencia
    public void mostrarListas() {
        System.out.println("Listas de Adyacencia:");
        for (Nodo nodo : vertices) {
            System.out.print(nodo.valor + ": ");
            for (int ady : nodo.adyacentes) {
                System.out.print(ady + " ");
            }
            System.out.println();
        }
    }
}
