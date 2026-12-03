package com.tienda;

import com.tienda.dao.ProductoDAO;
import com.tienda.util.JPAUtil;

public class Reto2 {

    public static void main(String[] args) {
        ProductoDAO dao = new ProductoDAO();

        System.out.println("\n=== Nombres que contienen \"TECLA\" ===");
        dao.buscarPorNombre("TECLA").forEach(System.out::println);

        System.out.println("\n=== Total de productos ===");
        System.out.println(dao.contar());

        System.out.println("\n=== Reponer stock ===");
        System.out.println("Producto 1, +10: " + dao.reponerStock(1L, 10));
        System.out.println(dao.buscarPorId(1L));
        System.out.println("Producto 999, +10: " + dao.reponerStock(999L, 10));

        JPAUtil.cerrar();
    }
}
