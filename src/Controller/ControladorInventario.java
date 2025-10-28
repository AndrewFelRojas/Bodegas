package Controller;

import java.time.LocalDate;
import java.util.*;
import Model.*;

public class ControladorInventario {
    private Map<String, Deposito> depositos;
    
    public ControladorInventario() {
        this.depositos = new HashMap<>();
    }
    
    public boolean crearDeposito(String nombre, int filas, int columnas) {
        if (depositos.containsKey(nombre)) {
            return false;
        }
        
        if (filas <= 0 || columnas <= 0) {
            return false;
        }
        
        Deposito deposito = new Deposito(nombre, filas, columnas);
        depositos.put(nombre, deposito);
        return true;
    }
    
    public boolean agregarProducto(String nombreDeposito, int fila, int columna, 
                                    String nombreProducto, int cantidad, double precio, boolean esImportado) {
        Deposito deposito = depositos.get(nombreDeposito);
        
        if (deposito == null) {
            return false;
        }
        
        ProductoBase producto;
        if (esImportado) {
            producto = new ProductoImportado(nombreProducto, cantidad, LocalDate.now(), precio);
        } else {
            producto = new ProductoNacional(nombreProducto, cantidad, LocalDate.now(), precio);
        }
        
        return deposito.agregarProducto(fila, columna, producto);
    }
    
    public boolean retirarProducto(String nombreDeposito, int fila, int columna, int cantidad) {
        Deposito deposito = depositos.get(nombreDeposito);
        
        if (deposito == null) {
            return false;
        }
        
        return deposito.retirarProducto(fila, columna, cantidad);
    }
    
    public Deposito obtenerDeposito(String nombre) {
        return depositos.get(nombre);
    }
    
    public Collection<Deposito> obtenerTodosLosDepositos() {
        return depositos.values();
    }
    
    public int calcularStockTotal() {
        int total = 0;
        for (Deposito deposito : depositos.values()) {
            total += deposito.calcularStockTotal();
        }
        return total;
    }
    
    public boolean hayDepositos() {
        return !depositos.isEmpty();
    }
    
    public Set<String> obtenerNombresDepositos() {
        return depositos.keySet();
    }
}