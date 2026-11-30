/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package apretonv1.Estructuras;

/**
 *
 * @author a_d_a_h
 */
public class NodoABB <T> {
    private T valor;
    private NodoABB<T> izquierdo;
    private NodoABB<T> derecho;

    public NodoABB() {
    }

    public NodoABB(T valor) {
        this.valor = valor;
    }

    public T getValor() {
        return valor;
    }

    public void setValor(T valor) {
        this.valor = valor;
    }

    public NodoABB<T> getIzquierdo() {
        return izquierdo;
    }

    public void setIzquierdo(NodoABB<T> izquierdo) {
        this.izquierdo = izquierdo;
    }

    public NodoABB<T> getDerecho() {
        return derecho;
    }

    public void setDerecho(NodoABB<T> derecho) {
        this.derecho = derecho;
    }

    /**
     * @return true si el nodo no tiene hijos
     */
    public boolean esHoja() {
        return izquierdo == null && derecho == null;
    }
}
