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
    
    public static final Comparator<ProductoV1> POR_NOMBRE
            = (a, b) -> a.getNombre().compareToIgnoreCase(b.getNombre());
    public static final Comparator<ProductoV1> POR_PRECIO_VENTA
            = (a, b) -> Double.compare(a.getPrecio_venta(), b.getPrecio_venta());
    public static final Comparator<ProductoV1> POR_STOCK
            = (a, b) -> Integer.compare(a.getStock_actual(), b.getStock_actual());

    private Ordenamiento() {
    }
    
    //
    public static <T extends Comparable<? super T>> List<T> ordenarMergeSort(List<T> lista) {
        return new LogaritmicosUtils<T>().mergeSort(lista);
    }

    public static <T extends Comparable<? super T>> List<T> ordenarHeapSort(List<T> lista) {
        return new LogaritmicosUtils<T>().heapSort(new ArrayList<>(lista));
    }

    public static <T extends Comparable<? super T>> List<T> ordenarQuickSort(List<T> lista) {
        // -1 es porque el máximo es la última posición (tamaño de la lista - 1)
        return new LogaritmicosUtils<T>().quickSort(new ArrayList<>(lista), 0, lista.size() - 1);
    }
    
    //
    public static <T extends Comparable<? super T>> List<T> ordenarMergeSort(List<T> lista, Comparator<? super T> criterio) {
        return new LogaritmicosUtils<T>().mergeSort(lista, criterio);
    }

    public static <T extends Comparable<? super T>> List<T> ordenarHeapSort(List<T> lista, Comparator<? super T> criterio) {
        return new LogaritmicosUtils<T>().heapSort(new ArrayList<>(lista), criterio);
    }

    public static <T extends Comparable<? super T>> List<T> ordenarQuickSort(List<T> lista, Comparator<? super T> criterio) {
        return new LogaritmicosUtils<T>().quickSort(new ArrayList<>(lista), 0, lista.size() - 1, criterio);
    }
    
}
