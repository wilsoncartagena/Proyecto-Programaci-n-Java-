public class Producto {
    private String id;
    private String nombre;
    private double precio;
    private int cantidadEnStock;
    private String idProveedor; 

    public Producto(String id, String nombre, double precio, int cantidadEnStock, String idProveedor) {
        this.id = id;
        this.nombre = nombre;
        this.precio = precio;
        this.cantidadEnStock = cantidadEnStock;
        this.idProveedor = idProveedor;
    }

    // Getters y Setters
    public String getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public int getCantidadEnStock() {
        return cantidadEnStock;
    }
    
    public String getIdProveedor() {
        return idProveedor;
    }

    public void setCantidadEnStock(int cantidadEnStock) {
        this.cantidadEnStock = cantidadEnStock;
    }

    @Override
    public String toString() {
        return "ID: " + id + ", Nombre: " + nombre + ", Precio: $" + precio + 
               ", Stock: " + cantidadEnStock + ", (Prov: " + idProveedor + ")";
    }
}