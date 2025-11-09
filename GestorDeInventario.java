import java.util.ArrayList;
import java.util.List;

public class GestorDeInventario {
    private List<Producto> productos;
    
    // Define el umbral para el stock bajo. 
    // Si el stock es <= 5, se considera bajo.
    private static final int UMBRAL_STOCK_BAJO = 5;

    public GestorDeInventario() {
        this.productos = new ArrayList<>();
    }

    public void agregarProducto(Producto producto) {
        productos.add(producto);
        System.out.println("Producto '" + producto.getNombre() + "' agregado al inventario.");
        
        // Verificamos si el producto se agregó con stock bajo
        verificarStockBajo(producto);
    }

    public Producto buscarProductoPorId(String id) {
        for (Producto p : productos) {
            if (p.getId().equals(id)) {
                return p;
            }
        }
        return null; // Retorna null si no encuentra el producto
    }

    public void actualizarStock(String id, int cantidad) {
        Producto producto = buscarProductoPorId(id);
        if (producto != null) {
            
            int stockActual = producto.getCantidadEnStock();
            int nuevoStock = stockActual + cantidad; // cantidad puede ser positiva o negativa
            
            if (nuevoStock < 0) {
                // Si el nuevo stock sería negativo, no hacemos la operación
                System.out.println("Error: No se puede realizar la operación.");
                System.out.println("Stock actual de '" + producto.getNombre() + "': " + stockActual + ". Se intentó quitar: " + (-cantidad));
            } else {
                // Si todo está bien, actualizamos
                producto.setCantidadEnStock(nuevoStock);
                System.out.println("Stock de '" + producto.getNombre() + "' actualizado. Nuevo stock: " + producto.getCantidadEnStock());
                
                // Verificamos el stock después de actualizar
                verificarStockBajo(producto);
            }

        } else {
            System.out.println("Producto con ID '" + id + "' no encontrado.");
        }
    }

    public void mostrarInventario() {
        if (productos.isEmpty()) {
            System.out.println("El inventario está vacío.");
        } else {
            System.out.println("--- Inventario de la Tienda ---");
            for (Producto p : productos) {
                
                // Modificamos cómo se imprime
                System.out.print(p); // Usamos print en vez de println
                
                if (p.getCantidadEnStock() <= UMBRAL_STOCK_BAJO) {
                    if (p.getCantidadEnStock() == 0) {
                        System.out.println("  >>> ¡¡¡AGOTADO!!! <<<");
                    } else {
                        System.out.println("  >>> ¡STOCK BAJO! <<<");
                    }
                } else {
                    System.out.println(); // Solo un salto de línea normal
                }
            }
            System.out.println("-----------------------------");
        }
    }
    
    // Creamos un método privado para reutilizar la lógica de la alerta
    private void verificarStockBajo(Producto producto) {
        if (producto.getCantidadEnStock() <= UMBRAL_STOCK_BAJO) {
            if (producto.getCantidadEnStock() == 0) {
                System.out.println(">>> ALERTA: Producto '" + producto.getNombre() + "' está AGOTADO.");
            } else {
                System.out.println(">>> ALERTA: Stock bajo para '" + producto.getNombre() + "'. Quedan solo: " + producto.getCantidadEnStock());
            }
        }
    }
}