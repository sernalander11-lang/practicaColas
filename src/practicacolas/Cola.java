/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package practicacolas;

/**
 *
 * @author serna
 */
public class Cola {
    private Nodo frente;
    private Nodo final_;
    private int tamanio;
    /**
     * Constructor de la clase Cola.
     * Inicializa la cola vacia.
     */
    public Cola(){
        frente = null;
        final_=null;
        tamanio= 0;
        
    }
    /**
    * aqui inserto un nuevo elemento al final de la cola.
    * @param valor dato que se desea insertar
    */
    public void enqueue(int valor){
        Nodo nuevo = new Nodo(valor);
        if (frente== null){
            frente = nuevo;
            final_= nuevo;
        }else{
            final_.setSig(nuevo);
            final_=nuevo;
        }
        tamanio++;
    }
    /**
    * aqui elimino y devuelvo el primer elemento de la cola.
    * @return dato eliminado de la cola
    * @throws IllegalStateException si la cola esta vacia
    */
    public int dequeue(){
        if(isEmpty()){
            throw new IllegalStateException("la cola esta vacia");
        }
        int valor =frente.getDato();
        frente = frente.getSig();
        if (frente==null){
            final_= null;
        }
        tamanio--;
        return valor;
    }
    /**
    * aqui consulto el primer elemento de la cola sin eliminarlo.
    * @return dato que se encuentra al frente
    * @throws IllegalStateException si la cola esta vacia
    */
    public int peek(){
        if(isEmpty()){
            throw new IllegalStateException("la cola esta vacia");
        }
        return frente.getDato();
    }
    /**
    * aqui compruebo si la cola esta vacia.
    * @return true si esta vacia, false en caso contrario
    */
   public boolean isEmpty() {
       return frente == null;
   }
   /**
    * aqui obtengo la cantidad de los elementos almacenados en la cola.
    * @return tamanio actual de la cola
    */
   public int size() {
       return tamanio;
   }
   
}
