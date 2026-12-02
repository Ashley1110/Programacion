/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package apretonv1.Estructuras;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.function.Predicate;

/**
 * Arbol binario de busqueda generico. El orden lo define el compareTo del
 * tipo almacenado (ProductoV1 compara por id_producto).
 * @author a_d_a_h
 * @param <T> tipo del dato, debe ser comparable consigo mismo
 */
public class ABB <T extends Comparable<T>>{
    private NodoABB <T> raiz;
    /**
     * metdodo constructor de la clase ABB
     */
    public ABB() {
    }
    /**
     * Metodo get de la variable raiz
     * @return raiz  
     */
    public NodoABB <T> getRaiz() {
        return raiz;
    }
    /**
     * Metodo set de la variable raiz
     * @param raiz 
     */
    public void setRaiz(NodoABB <T> raiz) {
        this.raiz = raiz;
    }
    
    /**
     * Metodo
     * @return raiz 
     */
    public boolean estaVacio() {
        return raiz == null;
    }
    
    /**
     * Metodo para insertar un valor. No admite repetidos (según compareTo).
     *
     * @param valor dato a insertar
     */
    public void insertar(T valor) {
        if (valor != null) {
            raiz = insertarRecursivo(raiz, valor);
        }
    }
    /**
     * 
     * @param nodo
     * @param valor
     * @return 
     */
    private NodoABB<T> insertarRecursivo(NodoABB<T> nodo, T valor) {
        if (nodo == null) {
            return new NodoABB<>(valor);
        }
        int cmp = valor.compareTo(nodo.getValor());
        if (cmp < 0) {
            nodo.setIzquierdo(insertarRecursivo(nodo.getIzquierdo(), valor));
        } else if (cmp > 0) {
            nodo.setDerecho(insertarRecursivo(nodo.getDerecho(), valor));
        }
        // si es igual no se repite en el árbol
        return nodo;
    }
    
    /**
     * Metodo que inserta todos los elementos de una lista (por ejemplo la 
     * que regresa ProductoDAO.listaProductos()).
     *
     * @param datos lista de elementos
     */
    public void cargar(List<T> datos) {
        for (T dato : datos) {
            insertar(dato);
        }
    }
    
    
     /**
     * Metodod que busca un elemento igual (segun compareTo) a la clave dada.
     * Para ProductoV1 basta una clave con el mismo id_producto.
     *
     * @param clave elemento con los datos de comparación
     * @return el elemento guardado en el árbol o null si no existe
     */
    public T buscar(T clave) {
        NodoABB<T> actual = raiz;
        while (actual != null) {
            int cmp = clave.compareTo(actual.getValor());
            if (cmp == 0) {
                return actual.getValor();
            }
            actual = (cmp < 0) ? actual.getIzquierdo() : actual.getDerecho();
        }
        return null;
    }
    /**
     * 
     * @param clave
     * @return 
     */
    public boolean existe(T clave) {
        return buscar(clave) != null;
    }
    /**
     * Metodo que hace una busqueda por un criterio que no es la llave 
     * (nombre, marca, etc.). Recorre en inorden, por lo que el resultado 
     * queda ordenado por llave.
     *
     * @param criterio condicion que deben cumplir los elementos
     * @return lista con los elementos que cumplen
     */
    public List<T> filtrar(Predicate<T> criterio) {
        List<T> resultado = new ArrayList<>();
        for (T dato : inorden()) {
            if (criterio.test(dato)) {
                resultado.add(dato);
            }
        }
        return resultado;
    }
    /**
     * 
     * @return raiz 
     */
    public T buscarMenor() {
        if (raiz == null) {
            return null;
        }
        return minimo(raiz).getValor();
    }
    /**
     * 
     * @return raiz 
     */
    public T buscarMayor() {
        if (raiz == null) {
            return null;
        }
        NodoABB<T> actual = raiz;
        while (actual.getDerecho() != null) {
            actual = actual.getDerecho();
        }
        return actual.getValor();
    }
    /**
     * 
     * @param nodo
     * @return 
     */
    private NodoABB<T> minimo(NodoABB<T> nodo) {
        while (nodo.getIzquierdo() != null) {
            nodo = nodo.getIzquierdo();
        }
        return nodo;
    }
    
    /**
     * Metodo que elimina el elemento igual a la clave.
     *
     * @param clave elemento con los datos de comparacion
     * @return true si se elimino, false si no se encontro
     */
    public boolean eliminar(T clave) {
        if (!existe(clave)) {
            return false;
        }
        raiz = eliminarRecursivo(raiz, clave);
        return true;
    }
    /**
     * 
     * @param nodo
     * @param clave
     * @return 
     */
    private NodoABB<T> eliminarRecursivo(NodoABB<T> nodo, T clave) {
        if (nodo == null) {
            return null; // no se encontro
        }
        int cmp = clave.compareTo(nodo.getValor());
        if (cmp < 0) {
            nodo.setIzquierdo(eliminarRecursivo(nodo.getIzquierdo(), clave));
        } else if (cmp > 0) {
            nodo.setDerecho(eliminarRecursivo(nodo.getDerecho(), clave));
        } else {
            // caso 1 y 2: sin hijos o con un solo hijo
            if (nodo.getIzquierdo() == null) {
                return nodo.getDerecho();
            }
            if (nodo.getDerecho() == null) {
                return nodo.getIzquierdo();
            }
            // caso 3: dos hijos -> se reemplaza por el sucesor inorden
            // (el menor del subárbol derecho) y se borra ese sucesor
            NodoABB<T> sucesor = minimo(nodo.getDerecho());
            nodo.setValor(sucesor.getValor());
            nodo.setDerecho(eliminarRecursivo(nodo.getDerecho(), sucesor.getValor()));
        }
        return nodo;
    }
    
    // Las versiones que regresan List sirven para llenar un JTable;
    // las que imprimen sirven para pruebas en consola.

    /** Ascendente (menor a mayor): izquierda, raiz, derecha. */
    public List<T> inorden() {
        List<T> lista = new ArrayList<>();
        inordenRecursivo(raiz, lista);
        return lista;
    }
    /**
     * 
     * @param nodo
     * @param lista 
     */
    private void inordenRecursivo(NodoABB<T> nodo, List<T> lista) {
        if (nodo != null) {
            inordenRecursivo(nodo.getIzquierdo(), lista);
            lista.add(nodo.getValor());
            inordenRecursivo(nodo.getDerecho(), lista);
        }
    }
    /** Descendente (mayor a menor): derecha, raiz, izquierda. */
    public List<T> descendente() {
        List<T> lista = new ArrayList<>();
        descendenteRecursivo(raiz, lista);
        return lista;
    }
    /**
     * 
     * @param nodo
     * @param lista 
     */
    private void descendenteRecursivo(NodoABB<T> nodo, List<T> lista) {
        if (nodo != null) {
            descendenteRecursivo(nodo.getDerecho(), lista);
            lista.add(nodo.getValor());
            descendenteRecursivo(nodo.getIzquierdo(), lista);
        }
    }

    /** Preorden: raiz, izquierda, derecha. */
    public List<T> preorden() {
        List<T> lista = new ArrayList<>();
        preordenRecursivo(raiz, lista);
        return lista;
    }
    /**
     * 
     * @param nodo
     * @param lista 
     */
    private void preordenRecursivo(NodoABB<T> nodo, List<T> lista) {
        if (nodo != null) {
            lista.add(nodo.getValor());
            preordenRecursivo(nodo.getIzquierdo(), lista);
            preordenRecursivo(nodo.getDerecho(), lista);
        }
    }
    /**
     * 
     * @return raiz 
     */
    public List<T> postorden() {
        List<T> lista = new ArrayList<>();
        postordenRecursivo(raiz, lista);
        return lista;
    }
    /**
     * 
     * @param nodo
     * @param lista 
     */
    private void postordenRecursivo(NodoABB<T> nodo, List<T> lista) {
        if (nodo != null) {
            postordenRecursivo(nodo.getIzquierdo(), lista);
            postordenRecursivo(nodo.getDerecho(), lista);
            lista.add(nodo.getValor());
        }
    }
    /**
     * 
     * @return raiz 
     */
    public List<T> anchura() {
        List<T> lista = new ArrayList<>();
        if (raiz == null) {
            return lista;
        }
        Queue<NodoABB<T>> cola = new LinkedList<>();
        cola.add(raiz);
        while (!cola.isEmpty()) {
            NodoABB<T> actual = cola.poll();
            lista.add(actual.getValor());
            if (actual.getIzquierdo() != null) {
                cola.add(actual.getIzquierdo());
            }
            if (actual.getDerecho() != null) {
                cola.add(actual.getDerecho());
            }
        }
        return lista;
    }
    
    /**
     * @return altura del arbol (vacio = 0, solo raiz = 1)
     */
    public int altura() {
        return alturaRecursiva(raiz);
    }
    /**
     * 
     * @param nodo
     * @return 
     */
    private int alturaRecursiva(NodoABB<T> nodo) {
        if (nodo == null) {
            return 0;
        }
        return 1 + Math.max(alturaRecursiva(nodo.getIzquierdo()),
                            alturaRecursiva(nodo.getDerecho()));
    }
    /**
     * Metodo 
     */
    public void imprimirArbol() {
        imprimirRecursivo(raiz, 0);
    }
    /**
     * 
     * @param nodo
     * @param nivel 
     */
    private void imprimirRecursivo(NodoABB<T> nodo, int nivel) {
        if (nodo == null) {
            return;
        }
        imprimirRecursivo(nodo.getDerecho(), nivel + 1);
        if (nivel != 0) {
            for (int i = 0; i < nivel - 1; i++) {
                System.out.print("\t");
            }
            System.out.println("|--- " + nodo.getValor());
        } else {
            System.out.println(nodo.getValor());
        }
        imprimirRecursivo(nodo.getIzquierdo(), nivel + 1);
    }
    /** Vacia el arbol (útil antes de recargarlo desde la BDD). */
    public void vaciar() {
        raiz = null;
    }
}
