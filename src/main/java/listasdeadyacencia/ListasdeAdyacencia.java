
package listasdeadyacencia;

/**@author ROMA
 */
public class ListasdeAdyacencia {

    public static void main(String[] args) {
       GrafoListas grafo = new GrafoListas();

        // Agregar vértices (a=0, b=1, ..., i=8)
        for (int i = 0; i < 9; i++) {
            grafo.agregarVertice(i);
        }

        // Agregar aristas
        grafo.agregarArco(0, 1); // a->b
        grafo.agregarArco(0, 2); // a->c
        grafo.agregarArco(1, 3); // b->d
        grafo.agregarArco(1, 4); // b->e
        grafo.agregarArco(2, 3); // c->d
        grafo.agregarArco(2, 6); // c->g
        grafo.agregarArco(3, 4); // d->e
        grafo.agregarArco(3, 5); // d->f
        grafo.agregarArco(3, 6); // d->g
        grafo.agregarArco(4, 7); // e->h
        grafo.agregarArco(5, 3); // f->d
        grafo.agregarArco(5, 8); // f->i
        grafo.agregarArco(6, 5); // g->f

        // Mostrar listas de adyacencia
        grafo.mostrarListas();

        // Ejemplo de uso
        System.out.println("Grado saliente de d: " + grafo.gradoSaliente(3));
        System.out.println("Grado entrante de d: " + grafo.gradoEntrante(3));
        System.out.println("R(d): " + grafo.R(3));
        System.out.println("L(d): " + grafo.L(3));
        System.out.println("Rext(d): " + grafo.Rext(3));
        System.out.println("Lext(d): " + grafo.Lext(3));
    }
}
