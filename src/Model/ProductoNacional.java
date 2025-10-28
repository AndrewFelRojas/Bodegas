package Model;

import java.time.LocalDate;

//Clase ProductoNacional sin impuesto adicional
public class ProductoNacional extends ProductoBase {
    private double precioBase;
    
    public ProductoNacional(String nombre, int cantidad, LocalDate fechaIngreso, double precioBase) {
        super(nombre, cantidad, fechaIngreso);
        this.precioBase = precioBase;
    }
    
    @Override
    public double calcularPrecioFinal() {
        return precioBase;
    }
}