/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package apretonv1.Ordenamientos;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/**
 *
 * @author hilce
 */
public class LogaritmicosUtils<T extends Comparable<? super T>> {
    public List<T> mergeSort(List<T> lista) {
        return mergeSort(lista, Comparator.<T>naturalOrder());
    }
    
    public List<T> mergeSort(List<T> lista, Comparator<? super T> criterio) {
        // si la lista tiene 0 o 1 elementos ya se considera ordenada
        if (lista.size() <= 1) {
            return lista;
        }
        // dividir la lista en dos mitades
        int mitad = lista.size() / 2;
        List<T> izquierda = new ArrayList<>(lista.subList(0, mitad));
        List<T> derecha = new ArrayList<>(lista.subList(mitad, lista.size()));
        // ordenar cada mitad recursivamente
        izquierda = mergeSort(izquierda, criterio);
        derecha = mergeSort(derecha, criterio);
        // fusionar las dos mitades ordenadas
        return merge(izquierda, derecha, criterio);
    }
    
    private List<T> merge(List<T> izquierda, List<T> derecha, Comparator<? super T> criterio) {
        List<T> mezcla = new ArrayList<>();
        int i = 0, j = 0;
        // comparar y mezclar elementos de las dos listas
        while (i < izquierda.size() && j < derecha.size()) {
            if (criterio.compare(izquierda.get(i), derecha.get(j)) <= 0) {
                mezcla.add(izquierda.get(i));
                i++;
            } else {
                mezcla.add(derecha.get(j));
                j++;
            }
        }
        // añadir cualquier elemento restante de las listas
        while (i < izquierda.size()) {
            mezcla.add(izquierda.get(i));
            i++;
        }
        while (j < derecha.size()) {
            mezcla.add(derecha.get(j));
            j++;
        }
        return mezcla;
    }
    
    public List<T> heapSort(List<T> lista) {
        return heapSort(lista, Comparator.<T>naturalOrder());
    }

    public List<T> heapSort(List<T> lista, Comparator<? super T> criterio) {
        int n = lista.size();
        // construir el heap inicial de atras hacia adelante
        for (int i = n / 2 - 1; i >= 0; i--) {
            heap(lista, n, i, criterio);
        }
        // extraer elementos uno por uno
        for (int i = n - 1; i >= 0; i--) {
            // intercambiar el nodo raiz actual por el ultimo nodo del heap
            Collections.swap(lista, 0, i);
            // reorganizar el heap en el subarbol reducido
            heap(lista, i, 0, criterio);
        }
        return lista;
    }
    
    private void heap(List<T> lista, int n, int i, Comparator<? super T> criterio) {
        int nodoraiz = i;               // nodo a intercambiar
        int nodoizquierdo = 2 * i + 1;  
        int nododerecho = 2 * i + 2;    
        // si el hijo izquierdo es mayor que la raiz
        if (nodoizquierdo < n
                && criterio.compare(lista.get(nodoizquierdo), lista.get(nodoraiz)) > 0) {
            nodoraiz = nodoizquierdo;
        }
        // si el hijo derecho es mayor que el mas grande hasta ahora
        if (nododerecho < n
                && criterio.compare(lista.get(nododerecho), lista.get(nodoraiz)) > 0) {
            nodoraiz = nododerecho;
        }
        // si el nodo mas grande no es la raiz
        if (nodoraiz != i) {
            Collections.swap(lista, i, nodoraiz);
            // recursivamente reordenar el heap
            heap(lista, n, nodoraiz, criterio);
        }
    }    
        
    public List<T> quickSort(List<T> lista, int minimo, int maximo) {
        return quickSort(lista, minimo, maximo, Comparator.<T>naturalOrder());
    }
        

    public List<T> quickSort(List<T> lista, int minimo, int maximo, Comparator<? super T> criterio) {
        if (minimo < maximo) {
            int posicionPivote = quickSortDividir(lista, minimo, maximo, criterio);
            // ordenar la mitad izquierda
            quickSort(lista, minimo, posicionPivote - 1, criterio);
            // ordenar la mitad derecha
            quickSort(lista, posicionPivote + 1, maximo, criterio);
        }
        return lista;
    }
    
    private int quickSortDividir(List<T> lista, int minimo, int maximo, Comparator<? super T> criterio) {
        // elegir el ultimo elemento como pivote
        T valorPivote = lista.get(maximo);
        int i = minimo - 1;
        for (int j = minimo; j < maximo; j++) {
            if (criterio.compare(lista.get(j), valorPivote) <= 0) {
                i++;
                // intercambiar elementos
                Collections.swap(lista, i, j);
            }
        }
        // colocar el pivote en su posicion correcta
        Collections.swap(lista, i + 1, maximo);
        return i + 1;
    }
    
}
