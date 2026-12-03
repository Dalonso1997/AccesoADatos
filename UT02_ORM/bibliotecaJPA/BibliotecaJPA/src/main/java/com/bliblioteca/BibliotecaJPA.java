/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package com.bliblioteca;

import com.biblioteca.modelo.Libro;
import com.biblioteca.util.JPAUtil;
import jakarta.persistence.EntityManager;


/**
 *
 * @author david
 */
public class BibliotecaJPA {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        EntityManager em = JPAUtil.getEntityManager();
        
        Libro l1 = new Libro("La Regenta","Clarin",3);
        Libro l2 = new Libro("Niebla","Miguel de Unamuno",2);
        
        em.getTransaction().begin();
        em.persist(l1);
        em.persist(l2);
        em.getTransaction().commit();
        
    }
    
}
