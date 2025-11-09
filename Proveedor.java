public class Proveedor {
    private String id;
    private String nombre;
    private String telefono;
    private String email;

    public Proveedor(String id, String nombre, String telefono, String email) {
        this.id = id;
        this.nombre = nombre;
        this.telefono = telefono;
        this.email = email;
    }

    // Getters
    public String getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getTelefono() {
        return telefono;
    }

    public String getEmail() {
        return email;
    }

    // (Opcional) Setters si quisieras modificarlos, por ahora no los necesitamos
    
    @Override
    public String toString() {
        return "ID: " + id + ", Nombre: " + nombre + ", Tel: " + telefono + ", Email: " + email;
    }
}