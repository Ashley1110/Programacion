/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package apretonv1.Ordenamientos;

import apretonv1.Clases.ProductoV1;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/**
 *
 * @author a_d_a_h
 */
public class Ordenamiento {
    
    /** Criterio: nombre del producto, sin distinguir mayusculas. */
    public static final Comparator<ProductoV1> POR_NOMBRE
            = (a, b) -> a.getNombre().compareToIgnoreCase(b.getNombre());
     /** Criterio: precio de venta, de menor a mayor. */
    public static final Comparator<ProductoV1> POR_PRECIO_VENTA
            = (a, b) -> Double.compare(a.getPrecio_venta(), b.getPrecio_venta());

    private Ordenamiento() {
    }
    
    /**
     * Ordena con MergeSort.
     *
     * @param <T> tipo de los elementos
     * @param lista lista a ordenar
     * @param criterio comparador que define el orden
     * @return lista nueva ordenada
     */
    public static <T extends Comparable<? super T>> List<T> ordenarMergeSort(
            List<T> lista, Comparator<? super T> criterio) {
        return new LogaritmicosUtils<T>().mergeSort(lista,criterio);
    }
    
     /**
     * Ordena con QuickSort sobre una copia de la lista.
     *
     * @param <T> tipo de los elementos
     * @param lista lista a ordenar
     * @param criterio comparador que define el orden
     * @return lista nueva ordenada
     */    
    public static <T extends Comparable<? super T>> List<T> ordenarQuickSort(
            List<T> lista, Comparator<? super T> criterio) {
        // el maximo es la ultima posicion (tamaño - 1)
        return new LogaritmicosUtils<T>().quickSort(new ArrayList<>(lista), 0,
                lista.size() - 1, criterio);
    }
}
