/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package apretonv1.Estructuras;

/**
 * Nodo del árbol binario de búsqueda (ABB). Guarda un valor y sus dos hijos.
 *
 * @author a_d_a_h
 * @param <T> tipo del valor que guarda el nodo
 */
public class NodoABB <T> {
    /** Dato guardado en el nodo. */
    private T valor;
    /** Hijo izquierdo (valores menores). */
    private NodoABB<T> izquierdo;
    /** Hijo derecho (valores mayores). */
    private NodoABB<T> derecho;

    /**
     * Crea un nodo vacío.
     */
    public NodoABB() {
    }

    /**
     * Crea un nodo con un valor y sin hijos.
     *
     * @param valor dato a guardar
     */
    public NodoABB(T valor) {
        this.valor = valor;
    }

    /**
     * Regresa el valor del nodo.
     *
     * @return valor guardado
     */
    public T getValor() {
        return valor;
    }

    /**
     * Cambia el valor del nodo.
     *
     * @param valor nuevo valor
     */
    public void setValor(T valor) {
        this.valor = valor;
    }

    /**
     * Regresa el hijo izquierdo.
     *
     * @return nodo izquierdo, o null si no tiene
     */
    public NodoABB<T> getIzquierdo() {
        return izquierdo;
    }

    /**
     * Cambia el hijo izquierdo.
     *
     * @param izquierdo nuevo nodo izquierdo
     */
    public void setIzquierdo(NodoABB<T> izquierdo) {
        this.izquierdo = izquierdo;
    }

    /**
     * Regresa el hijo derecho.
     *
     * @return nodo derecho, o null si no tiene
     */
    public NodoABB<T> getDerecho() {
        return derecho;
    }

    /**
     * Cambia el hijo derecho.
     *
     * @param derecho nuevo nodo derecho
     */
    public void setDerecho(NodoABB<T> derecho) {
        this.derecho = derecho;
    }

    /**
     * Dice si el nodo es hoja.
     *
     * @return true si el nodo no tiene hijos
     */
    public boolean esHoja() {
        return izquierdo == null && derecho == null;
    }
}
