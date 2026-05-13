package com.techlab.ecommerce.ui;

import java.util.List;
import java.util.Scanner;

import com.techlab.ecommerce.exception.ProductoNoEncontradoException;
import com.techlab.ecommerce.model.Producto;
import com.techlab.ecommerce.service.ProductoService;
import com.techlab.ecommerce.util.Categoria;
import com.techlab.ecommerce.util.Validador;

public class MenuProducto {

    private final Scanner sc;
    private final ProductoService service;

    public MenuProducto(Scanner sc, ProductoService service) {
        this.sc = sc;
        this.service = service;
    }

    // ----------------------------------------------------------------
    // Menú principal
    // ----------------------------------------------------------------

    public void mostrarMenu() {

        System.out.println("==============================================");
        System.out.println("======= TechLab - Gestión de Productos =======");
        System.out.println("==============================================");
        System.out.println("1) Agregar producto");
        System.out.println("2) Listar productos");
        System.out.println("3) Buscar producto por ID");
        System.out.println("4) Actualizar producto");
        System.out.println("5) Eliminar producto");
        System.out.println("6) Salir");
        System.out.println("==============================================");
    }

    // ----------------------------------------------------------------
    // CRUD
    // ----------------------------------------------------------------

    public void agregarProducto() {

        System.out.println("\n--- Nuevo producto ---");
        String nombre = Validador.leerTexto(sc, "Nombre: ");
        double precio = Validador.leerDouble(sc, "Precio: ");
        int stock = Validador.leerEntero(sc, "Stock: ");
        Categoria categoria = Validador.leerCategoria(sc);

        Producto p = new Producto(nombre, precio, stock, categoria);
        Producto guardado = service.guardar(p);

        System.out.println("\n# Producto agregado con id: " + guardado.getId());
        System.out.println("# Datos del producto agregado : " + guardado );
        System.out.println("\n--- Presione Enter para volver al menú... ---" );
        sc.nextLine();

    }
    
    
    public void listarProductos() {
        
        List<Producto> lista = service.listarTodos();

        if (lista.isEmpty()) {
            System.out.println("\n No hay productos cargados.");
            System.out.println("\n--- Presione Enter para volver al menú... ---" );
            sc.nextLine();
            return;
        }

        System.out.println("\n--- Catálogo ---");
        System.out.println("----------------");
        for (Producto p : lista) {
            System.out.println(p);
        }
        System.out.println("\n--- Presione Enter para volver al menú... ---" );
        sc.nextLine();

    }
    
    public void buscarProducto() {

        try {

            int id = Validador.leerEntero(sc, "Ingrese el id del producto: ");

            Producto p = service.obtenerPorId(id);
            System.out.println("\nEncontrado: " + p);

        } catch (ProductoNoEncontradoException e) {

            System.out.println(e.getMessage());
            
        } finally {

            System.out.println("\n--- Presione Enter para volver al menú... ---" );
            sc.nextLine();
            
        }

    }

    public void actualizarProducto() {

        try {

            int id = Validador.leerEntero(sc, "\nIngrese el id del producto a actualizar: ");
            
            Producto actual = service.obtenerPorId(id);
            System.out.println("Datos actuales: " + actual);

            System.out.println("\n--- Ingrese los nuevos datos ---\n");
            String nombre = Validador.leerTexto(sc, "Nombre: ");
            double precio = Validador.leerDouble(sc, "Precio: ");
            int stock = Validador.leerEntero(sc, "Stock: ");
            Categoria categoria = Validador.leerCategoria(sc);

            Producto datos = new Producto(nombre, precio, stock, categoria);
            Producto actualizado = service.actualizar(id, datos);

            System.out.println("Producto actualizado: " + actualizado);

        } catch (ProductoNoEncontradoException e) {

            System.out.println("\n[Error] " + e.getMessage());

        } finally {

            System.out.println("\n--- Presione Enter para volver al menú... ---" );
            sc.nextLine();

        }

    }

    public void eliminarProducto() {

        int id = Validador.leerEntero(sc, "Ingrese el id del producto a eliminar: ");
        Producto p = service.obtenerPorId(id);
        service.eliminar(id);
        System.out.println("Producto eliminado: " + p );
        System.out.println("\n--- Presione Enter para volver al menú... ---" );
        sc.nextLine();

    }
}