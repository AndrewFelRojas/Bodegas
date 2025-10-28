package Model;
import java.time.LocalDate;
import java.util.*;


/** Clase que representa un producto en un Deposito.
 * @author andres
 * @version 1.0
 * 
 * 
 */
public abstract class ProductoBase {
    protected String nombre;
    protected int cantidad;
    protected LocalDate fechaIngreso;
    
    public ProductoBase(String nombre, int cantidad, LocalDate fechaIngreso) {
        this.nombre = nombre;
        this.cantidad = cantidad;
        this.fechaIngreso = fechaIngreso;
    }
    
    public String getNombre() {
        return nombre;
    }
    
    public int getCantidad() {
        return cantidad;
    }
    
    public LocalDate getFechaIngreso() {
        return fechaIngreso;
    }
    
    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }
    
    public abstract double calcularPrecioFinal();
    
    @Override
    public String toString() {
        return String.format("Producto: %s | Cantidad: %d | Fecha: %s | Precio: $%.2f",
                nombre, cantidad, fechaIngreso, calcularPrecioFinal());
    }
}