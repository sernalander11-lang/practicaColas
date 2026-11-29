/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package practicacolas;

/**
 *clase que representa un nodo en la cola
 * almacena un dato entero y la referencia al siguiente nodo
 * @author serna
 */
public class Nodo {
    private int dato;
    private Nodo sig;
    /**
     *este es el constructor de la clase Nodo.
     * @param dato valor que almacenara el nodo
     */
    public Nodo(int dato) {
        this.dato = dato;
        sig = null;
    }
    /**
     * Obtiene el dato almacenado en el nodo.
     * @return dato del nodo
     */
    public int getDato(){
        return dato;
    }
    /**
     * aqui modifico el dato almacenado en el nodo.
     * @param dato nuevo valor del nodo
     */
     public void setDato(int dato){
        this.dato=dato;
    }
    /**
     * aqui obtengo la referencia al siguiente nodo.
     * @return siguiente nodo
     */
    public Nodo getSig(){
         return sig;
    }
    /**
     * aqui establesco la referencia al siguiente nodo
     * @param siguiente nodo que se enlaza
     */
    public void setSig(Nodo siguiente){
        sig= siguiente;
    }
    
}
