/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package practicacolas;

/**
 * esta es la clase principal para realizar las pruebas
 * de funcionamiento de la estructura de datos Cola.
 * @author serna
 */
public class PracticaColas {

    /**
     *  Metodo principal que ejecuta las pruebas
     * de las operaciones de la cola
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        Cola cola = new Cola();

        System.out.println("aqui Verifico si la cola esta vacia");
        System.out.println("esta vacia?: " + cola.isEmpty());
        System.out.println("aqui insertamos elementos en la cola");
        cola.enqueue(10);
        cola.enqueue(20);
        cola.enqueue(30);
        cola.enqueue(40);
        cola.enqueue(90);
        cola.enqueue(70);
        cola.enqueue(60);
        cola.enqueue(110);
        cola.enqueue(100);
        System.out.println("el tamanio es: " + cola.size());
        System.out.println("\n aqui consulto el primer elemento");
        System.out.println("dato del frente: " + cola.peek());
        System.out.println("\n aqui elimino los primeros elementos");
        int eliminado = cola.dequeue();
        System.out.println("dato eliminado: " + eliminado);
        eliminado = cola.dequeue();
        System.out.println("dato eliminado: " + eliminado);
        System.out.println("este es el nuevo dato del frente: " + cola.peek());
        System.out.println("el tamanio ahora es : " + cola.size());
        System.out.println("\n aqui elimino los elementos restantes");
        System.out.println("dato eliminado: " + cola.dequeue());
        System.out.println("dato eliminado: " + cola.dequeue());
        System.out.println("dato eliminado: " + cola.dequeue());
        System.out.println("dato eliminado: " + cola.dequeue());
        System.out.println("dato eliminado: " + cola.dequeue());
        System.out.println("dato eliminado: " + cola.dequeue());
        System.out.println("\n aqui muestro el estado final de la cola");
        System.out.println("la cola esta vacia?: " + cola.isEmpty());
        System.out.println("el tamanio de la cola ahora es " + cola.size());

    }
    
}
