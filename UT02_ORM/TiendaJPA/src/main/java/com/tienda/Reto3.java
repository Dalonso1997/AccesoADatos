package com.tienda;

import com.tienda.dao.CategoriaDAO;
import com.tienda.dao.ProductoDAO;
import com.tienda.modelo.Categoria;
import com.tienda.util.JPAUtil;

public class Reto3 {

    public static void main(String[] args) {
        CategoriaDAO categorias = new CategoriaDAO();
        ProductoDAO productos = new ProductoDAO();

        // Solo se inserta si no existe: el nombre es unico
        if (categorias.buscarPorNombre("Audio") == null) {
            categorias.insertar(new Categoria("Audio"));
        }

        System.out.println("\n=== Buscar categoría por nombre ===");
        System.out.println(categorias.buscarPorNombre("Audio"));
        System.out.println(categorias.buscarPorNombre("No existe"));

        System.out.println("\n=== Todas las categorías ===");
        categorias.listarTodas().forEach(System.out::println);

        System.out.println("\n=== Productos de Periféricos ===");
        productos.buscarPorCategoria("Periféricos").forEach(System.out::println);

        JPAUtil.cerrar();
    }
}
