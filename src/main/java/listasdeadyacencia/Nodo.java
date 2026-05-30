
package listasdeadyacencia;

import java.util.LinkedList;

/**@author ROMA
 */
public class Nodo {
     int valor;
    LinkedList<Integer> adyacentes;

    public Nodo(int valor) {
        this.valor = valor;
        this.adyacentes = new LinkedList<>();
    }
}
