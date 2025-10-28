package Model;

//Clase Deposito para manejar una matriz de productos
public class Deposito {
    private String nombre;
    private ProductoBase[][] productos;
    private int filas;
    private int columnas;
    
    public Deposito(String nombre, int filas, int columnas) {
        this.nombre = nombre;
        this.filas = filas;
        this.columnas = columnas;
        this.productos = new ProductoBase[filas][columnas];
    }
    
    public boolean agregarProducto(int fila, int columna, ProductoBase producto) {
        if (fila < 0 || fila >= filas || columna < 0 || columna >= columnas) {
            return false;
        }
        
        if (productos[fila][columna] != null) {
            productos[fila][columna].setCantidad(
                productos[fila][columna].getCantidad() + producto.getCantidad()
            );
        } else {
            productos[fila][columna] = producto;
        }
        return true;
    }
    
    public boolean retirarProducto(int fila, int columna, int cantidadRetirar) {
        if (fila < 0 || fila >= filas || columna < 0 || columna >= columnas) {
            return false;
        }
        
        ProductoBase producto = productos[fila][columna];
        if (producto == null) {
            return false;
        }
        
        if (cantidadRetirar > producto.getCantidad()) {
            return false;
        }
        
        producto.setCantidad(producto.getCantidad() - cantidadRetirar);
        
        if (producto.getCantidad() == 0) {
            productos[fila][columna] = null;
        }
        
        return true;
    }
    
    public int calcularStockTotal() {
        int total = 0;
        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                if (productos[i][j] != null) {
                    total += productos[i][j].getCantidad();
                }
            }
        }
        return total;
    }
    
    public String getNombre() {
        return nombre;
    }
    
    public int getFilas() {
        return filas;
    }
    
    public int getColumnas() {
        return columnas;
    }
    
    public ProductoBase[][] getProductos() {
        return productos;
    }
}