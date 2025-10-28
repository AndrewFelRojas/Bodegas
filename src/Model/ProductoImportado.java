package Model;

import java.time.LocalDate;

//Clase ProductoImportado con impuesto adicional del 5%
public class ProductoImportado extends ProductoBase {
    private double precioBase;
    
    public ProductoImportado(String nombre, int cantidad, LocalDate fechaIngreso, double precioBase) {
        super(nombre, cantidad, fechaIngreso);
        this.precioBase = precioBase;
    }
    
    @Override
    public double calcularPrecioFinal() {
        return precioBase * 1.05;
    }
}