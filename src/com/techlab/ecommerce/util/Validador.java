package com.techlab.ecommerce.util;

import java.util.InputMismatchException;
import java.util.Scanner;

import com.techlab.ecommerce.exception.StockInsuficienteException;

public class Validador {

    public static void validarNombre(String nombre) {

        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre no puede estar vacío.");
        }
    }

    public static void validarPrecio(double precio) {

        if (precio < 0) {
            throw new IllegalArgumentException("El precio no puede ser negativo.");
        }
    }

    public static void validarStock(int stock) {

        if (stock < 0) {
            throw new StockInsuficienteException("El stock no puede ser negativo.");
        }
    }
    
    public static void validarCategoria(Categoria categoria) {
        if (categoria == null ) {
            throw new IllegalArgumentException("La categoría no puede estar vacía.");
        }
    }

    public static int leerEntero(Scanner sc, String mensaje) {

        while (true) {
            System.out.print(mensaje);
            try {
                int valor = sc.nextInt();
                sc.nextLine(); // limpia el salto de línea pendiente
                return valor;
            } catch (InputMismatchException e) {
                System.out.println(" Debe ingresar un número entero. Intente nuevamente.");
                sc.nextLine(); // descarta lo que el usuario escribió mal
            }
        }
    }

    public static double leerDouble(Scanner sc, String mensaje) {
        while (true) {
            System.out.print(mensaje);
            try {
                double valor = sc.nextDouble();
                sc.nextLine();
                return valor;
            } catch (InputMismatchException e) {
                System.out.println("Debe ingresar un número (puede usar coma o punto). Intente nuevamente.");
                sc.nextLine(); // lee un String completo hasta el Enter y lo devuelve.
            }
        }
    }

    public static String leerTexto(Scanner sc, String mensaje) {
    
        System.out.print(mensaje);
        return sc.nextLine();
    }

    public static Categoria leerCategoria(Scanner sc) {
        while (true) {
            System.out.println("Categorías: ");
            Categoria[] opciones = Categoria.values();
            for (int i = 0; i < opciones.length; i++) {
                System.out.println((i + 1) + ". " + opciones[i]);
            }
            int seleccion = leerEntero(sc, "Seleccione una opción: ");
            if (seleccion >= 1 && seleccion <= opciones.length) {
                return opciones[seleccion - 1]; // Devolvemos la categoría elegida
            } else {
                System.out.println("Opción inválida. Intente nuevamente.");
            }
        }
    }
}