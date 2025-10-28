package Main;
import java.util.*;
import java.util.Scanner;
import Controller.*;

import Model.*;
//Clase principal para demostrar el sistema
public class SistemaInventario {
    private static Scanner scanner = new Scanner(System.in);
    private static ControladorInventario controlador = new ControladorInventario();
    
    public static void main(String[] args) {
        boolean continuar = true;
        
        while (continuar) {
            mostrarMenu();
            int opcion = leerOpcion();
            
            switch (opcion) {
                case 1:
                    crearDeposito();
                    break;
                case 2:
                    agregarProducto();
                    break;
                case 3:
                    retirarProducto();
                    break;
                case 4:
                    verInventarioDeposito();
                    break;
                case 5:
                    verTodosLosInventarios();
                    break;
                case 6:
                    verStockPorDeposito();
                    break;
                case 7:
                    verStockTotal();
                    break;
                case 8:
                    listarDepositos();
                    break;
                case 0:
                    System.out.println("\n¡Hasta luego!");
                    continuar = false;
                    break;
                default:
                    System.out.println("❌ Opción no válida");
            }
        }
        
        scanner.close();
    }
    
    private static void mostrarMenu() {
        System.out.println("\n╔════════════════════════════════════════╗");
        System.out.println("║   SISTEMA DE GESTIÓN DE INVENTARIO     ║");
        System.out.println("╚════════════════════════════════════════╝");
        System.out.println("1. Crear depósito");
        System.out.println("2. Agregar producto");
        System.out.println("3. Retirar producto");
        System.out.println("4. Ver inventario de un depósito");
        System.out.println("5. Ver todos los inventarios");
        System.out.println("6. Ver stock total por depósito");
        System.out.println("7. Ver stock total de la empresa");
        System.out.println("8. Listar depósitos");
        System.out.println("0. Salir");
        System.out.print("\n→ Seleccione una opción: ");
    }
    
    private static int leerOpcion() {
        try {
            int opcion = scanner.nextInt();
            scanner.nextLine();
            return opcion;
        } catch (InputMismatchException e) {
            scanner.nextLine();
            return -1;
        }
    }
    
    private static void crearDeposito() {
        System.out.println("\n=== CREAR DEPÓSITO ===");
        System.out.print("Nombre del depósito (ej: A, B, C): ");
        String nombre = scanner.next();
        
        System.out.print("Número de filas: ");
        int filas = scanner.nextInt();
        
        System.out.print("Número de columnas: ");
        int columnas = scanner.nextInt();
        
        if (controlador.crearDeposito(nombre, filas, columnas)) {
            System.out.println("✅ Depósito '" + nombre + "' creado exitosamente (" + filas + "x" + columnas + ")");
        } else {
            System.out.println("❌ Error: No se pudo crear el depósito (nombre duplicado o dimensiones inválidas)");
        }
    }
    
    private static void agregarProducto() {
        if (!controlador.hayDepositos()) {
            System.out.println("❌ Primero debe crear al menos un depósito");
            return;
        }
        
        System.out.println("\n=== AGREGAR PRODUCTO ===");
        listarDepositos();
        
        System.out.print("\nDepósito: ");
        String nombreDeposito = scanner.next();
        
        Deposito deposito = controlador.obtenerDeposito(nombreDeposito);
        if (deposito == null) {
            System.out.println("❌ El depósito no existe");
            return;
        }
        
        System.out.print("Fila (0-" + (deposito.getFilas()-1) + "): ");
        int fila = scanner.nextInt();
        
        System.out.print("Columna (0-" + (deposito.getColumnas()-1) + "): ");
        int columna = scanner.nextInt();
        
        System.out.println("\nTipo de producto:");
        System.out.println("1. Nacional (sin impuesto)");
        System.out.println("2. Importado (+5% impuesto)");
        System.out.print("→ Tipo: ");
        int tipo = scanner.nextInt();
        
        System.out.print("Nombre del producto: ");
        String nombre = scanner.next();
        
        System.out.print("Cantidad: ");
        int cantidad = scanner.nextInt();
        
        System.out.print("Precio base: $");
        double precio = scanner.nextDouble();
        
        boolean esImportado = (tipo == 2);
        
        if (controlador.agregarProducto(nombreDeposito, fila, columna, nombre, cantidad, precio, esImportado)) {
            System.out.println("✅ Producto agregado exitosamente en [" + fila + "][" + columna + "]");
        } else {
            System.out.println("❌ Error: Ubicación inválida");
        }
    }
    
    private static void retirarProducto() {
        if (!controlador.hayDepositos()) {
            System.out.println("❌ No hay depósitos disponibles");
            return;
        }
        
        System.out.println("\n=== RETIRAR PRODUCTO ===");
        listarDepositos();
        
        System.out.print("\nDepósito: ");
        String nombreDeposito = scanner.next();
        
        System.out.print("Fila: ");
        int fila = scanner.nextInt();
        
        System.out.print("Columna: ");
        int columna = scanner.nextInt();
        
        System.out.print("Cantidad a retirar: ");
        int cantidad = scanner.nextInt();
        
        if (controlador.retirarProducto(nombreDeposito, fila, columna, cantidad)) {
            System.out.println("✅ Producto retirado exitosamente");
        } else {
            System.out.println("❌ Error: No se pudo retirar (depósito inexistente, ubicación inválida o cantidad insuficiente)");
        }
    }
    
    private static void verInventarioDeposito() {
        if (!controlador.hayDepositos()) {
            System.out.println("❌ No hay depósitos disponibles");
            return;
        }
        
        listarDepositos();
        System.out.print("\nNombre del depósito: ");
        String nombre = scanner.next();
        
        Deposito deposito = controlador.obtenerDeposito(nombre);
        if (deposito == null) {
            System.out.println("❌ El depósito no existe");
            return;
        }
        
        mostrarInventario(deposito);
    }
    
    private static void verTodosLosInventarios() {
        if (!controlador.hayDepositos()) {
            System.out.println("❌ No hay depósitos creados");
            return;
        }
        
        for (Deposito deposito : controlador.obtenerTodosLosDepositos()) {
            mostrarInventario(deposito);
        }
    }
    
    private static void verStockPorDeposito() {
        if (!controlador.hayDepositos()) {
            System.out.println("❌ No hay depósitos creados");
            return;
        }
        
        System.out.println("\n=== STOCK POR DEPÓSITO ===");
        for (Deposito deposito : controlador.obtenerTodosLosDepositos()) {
            System.out.println("Depósito " + deposito.getNombre() + ": " + 
                             deposito.calcularStockTotal() + " unidades");
        }
    }
    
    private static void verStockTotal() {
        int total = controlador.calcularStockTotal();
        System.out.println("\n╔═══════════════════════════════════════╗");
        System.out.println("║  STOCK TOTAL EMPRESA: " + total + " unidades");
        System.out.println("╚═══════════════════════════════════════╝");
    }
    
    private static void listarDepositos() {
        if (!controlador.hayDepositos()) {
            System.out.println("No hay depósitos creados");
            return;
        }
        
        System.out.println("\nDepósitos disponibles:");
        for (String nombre : controlador.obtenerNombresDepositos()) {
            Deposito d = controlador.obtenerDeposito(nombre);
            System.out.println("  - " + nombre + " (" + d.getFilas() + "x" + d.getColumnas() + ")");
        }
    }
    
    private static void mostrarInventario(Deposito deposito) {
        System.out.println("\n╔═══════════════════════════════════════════════╗");
        System.out.println("║  DEPÓSITO: " + deposito.getNombre() + " (" + deposito.getFilas() + "x" + deposito.getColumnas() + ")");
        System.out.println("╚═══════════════════════════════════════════════╝");
        System.out.println("Stock Total: " + deposito.calcularStockTotal() + " unidades\n");
        
        ProductoBase[][] productos = deposito.getProductos();
        boolean hayProductos = false;
        
        for (int i = 0; i < deposito.getFilas(); i++) {
            for (int j = 0; j < deposito.getColumnas(); j++) {
                if (productos[i][j] != null) {
                    System.out.println("  [" + i + "][" + j + "] → " + productos[i][j]);
                    hayProductos = true;
                }
            }
        }
        
        if (!hayProductos) {
            System.out.println("  (Depósito vacío)");
        }
    }
}