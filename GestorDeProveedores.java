import java.util.ArrayList;
import java.util.List;

public class GestorDeProveedores {
    private List<Proveedor> proveedores;

    public GestorDeProveedores() {
        this.proveedores = new ArrayList<>();
    }

    public void agregarProveedor(Proveedor proveedor) {
        proveedores.add(proveedor);
        System.out.println("Proveedor '" + proveedor.getNombre() + "' agregado.");
    }

    public Proveedor buscarProveedorPorId(String id) {
        for (Proveedor p : proveedores) {
            if (p.getId().equals(id)) {
                return p;
            }
        }
        return null;
    }

    public void mostrarProveedores() {
        if (proveedores.isEmpty()) {
            System.out.println("No hay proveedores registrados.");
        } else {
            System.out.println("--- Listado de Proveedores ---");
            for (Proveedor p : proveedores) {
                System.out.println(p);
            }
            System.out.println("------------------------------");
        }
    }
    
    // Función de ayuda para verificar si un ID de proveedor ya existe
    public boolean existeProveedor(String id) {
        return buscarProveedorPorId(id) != null;
    }
}