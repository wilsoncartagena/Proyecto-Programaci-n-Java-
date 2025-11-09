import java.util.Locale;
import java.util.Scanner;

public class Main {
    
    // Gestores y scanner globales
    private static GestorDeInventario gestorInventario = new GestorDeInventario();
    private static GestorDeProveedores gestorProveedores = new GestorDeProveedores();
    private static Scanner scanner = new Scanner(System.in);

    // Variable para guardar el rol del usuario actual
    private static String rolActual; 

    public static void main(String[] args) {
        
        scanner.useLocale(Locale.US);
        
        // 1. Cargamos los datos de ejemplo
        cargarDatosDeEjemplo();
        
        // 2. Ejecutamos el login simulado
        // Si el login falla (opción no válida), cerramos el programa.
        if (!login()) {
            System.out.println("Inicio de sesión fallido. Saliendo...");
            scanner.close();
            return;
        }
        
        System.out.println("¡Bienvenido! Ha iniciado sesión como: " + rolActual);

        int opcion;
        do {
            System.out.println("\n--- MENÚ PRINCIPAL ---");
            System.out.println("1. Gestión de Inventario");
            
            // Solo mostramos la opción 2 si el rol es ADMIN
            if (rolActual.equals("ADMIN")) {
                System.out.println("2. Gestión de Proveedores");
            }
            
            System.out.println("3. Salir");
            System.out.print("Seleccione una opción: ");

            opcion = scanner.nextInt();
            scanner.nextLine(); // Consumir el salto de línea

            switch (opcion) {
                case 1:
                    menuInventario(); 
                    break;
                case 2:
                    // Verificamos el rol antes de dejarlo entrar
                    if (rolActual.equals("ADMIN")) {
                        menuProveedores();
                    } else {
                        System.out.println("Opción no válida."); // Para el Vendedor, la opción 2 no existe
                    }
                    break;
                case 3:
                    System.out.println("Saliendo del programa. ¡Hasta luego!");
                    break;
                default:
                    System.out.println("Opción no válida. Intente de nuevo.");
            }
        } while (opcion != 3);

        scanner.close();
    }
    
    private static boolean login() {
        System.out.println("--- Inicio de Sesión (Simulado) ---");
        System.out.println("Seleccione su rol:");
        System.out.println("1. Administrador");
        System.out.println("2. Vendedor");
        System.out.print("Opción: ");
        
        int opcion = scanner.nextInt();
        scanner.nextLine(); // Consumir salto de línea
        
        if (opcion == 1) {
            rolActual = "ADMIN";
            return true;
        } else if (opcion == 2) {
            rolActual = "VENDEDOR";
            return true;
        } else {
            return false; // Opción no válida
        }
    }
    
    // Sacamos los datos de ejemplo del main para más limpieza
    private static void cargarDatosDeEjemplo() {
        gestorProveedores.agregarProveedor(new Proveedor("P01", "TecnoImport", "555-1234", "ventas@tecnoimport.com"));
        gestorProveedores.agregarProveedor(new Proveedor("P02", "GamerPro", "555-5678", "contacto@gamerpro.net"));

        gestorInventario.agregarProducto(new Producto("001", "Laptop", 1200.50, 10, "P01"));
        gestorInventario.agregarProducto(new Producto("002", "Mouse", 25.00, 50, "P01"));
        gestorInventario.agregarProducto(new Producto("003", "Teclado", 75.99, 30, "P01"));
        gestorInventario.agregarProducto(new Producto("015", "Xbox", 1500.00, 10, "P02"));
        gestorInventario.agregarProducto(new Producto("016", "Playstation", 1600.00, 10, "P02"));
        gestorInventario.agregarProducto(new Producto("019", "Juegos Xbox", 100.00, 40, "P02"));
    }
    
    public static void menuInventario() {
        int opcion;
        do {
            System.out.println("\n--- Menú de Gestión de Inventario ---");
            
            // Solo mostramos la opción 1 si es ADMIN
            if (rolActual.equals("ADMIN")) {
                System.out.println("1. Agregar nuevo producto");
            }
            
            System.out.println("2. Actualizar stock");
            System.out.println("3. Mostrar inventario");
            System.out.println("4. Volver al menú principal");
            System.out.print("Seleccione una opción: ");

            opcion = scanner.nextInt();
            scanner.nextLine(); 

            switch (opcion) {
                case 1:
                    // Verificamos el rol
                    if (rolActual.equals("ADMIN")) {
                        agregarProductoNuevo();
                    } else {
                        System.out.println("Opción no válida."); // Para el Vendedor, la opción 1 no existe
                    }
                    break;
                case 2:
                    actualizarStockProducto(); 
                    break;
                case 3:
                    gestorInventario.mostrarInventario();
                    break;
                case 4:
                    System.out.println("Volviendo al menú principal...");
                    break;
                default:
                    System.out.println("Opción no válida. Intente de nuevo.");
            }
        } while (opcion != 4);
    }
    
    private static void agregarProductoNuevo() {
        System.out.print("ID del producto: ");
        String id = scanner.nextLine();
        System.out.print("Nombre del producto: ");
        String nombre = scanner.nextLine();
        System.out.print("Precio: ");
        double precio = scanner.nextDouble();
        System.out.print("Cantidad inicial: ");
        int cantidad = scanner.nextInt();
        scanner.nextLine(); 
        
        String idProveedor;
        do {
            System.out.print("ID del Proveedor para este producto: ");
            idProveedor = scanner.nextLine();
            if (!gestorProveedores.existeProveedor(idProveedor)) {
                System.out.println("Error: El ID del proveedor no existe. Intente de nuevo.");
                gestorProveedores.mostrarProveedores(); 
            }
        } while (!gestorProveedores.existeProveedor(idProveedor));

        gestorInventario.agregarProducto(new Producto(id, nombre, precio, cantidad, idProveedor));
        
        System.out.println("--- Inventario Actualizado ---");
        gestorInventario.mostrarInventario();
    }
    
    private static void actualizarStockProducto() {
        System.out.print("ID del producto a actualizar: ");
        String idActualizar = scanner.nextLine();
        
        System.out.print("¿Desea (1) Agregar o (2) Quitar stock?: ");
        int tipoOperacion = scanner.nextInt();
        
        System.out.print("Cantidad (ingrese un número positivo): ");
        int cantidadActualizar = scanner.nextInt();
        scanner.nextLine(); 
        
        if (tipoOperacion == 2) {
            cantidadActualizar = -cantidadActualizar;
        }
        
        gestorInventario.actualizarStock(idActualizar, cantidadActualizar);
        
        System.out.println("--- Inventario Actualizado ---");
        gestorInventario.mostrarInventario();
    }

    public static void menuProveedores() {
        int opcion;
        do {
            System.out.println("\n--- Menú de Gestión de Proveedores ---");
            System.out.println("1. Agregar nuevo proveedor");
            System.out.println("2. Mostrar todos los proveedores");
            System.out.println("3. Volver al menú principal");
            System.out.print("Seleccione una opción: ");

            opcion = scanner.nextInt();
            scanner.nextLine(); 

            switch (opcion) {
                case 1:
                    System.out.print("ID del proveedor: ");
                    String id = scanner.nextLine();
                    System.out.print("Nombre: ");
                    String nombre = scanner.nextLine();
                    System.out.print("Teléfono: ");
                    String telefono = scanner.nextLine();
                    System.out.print("Email: ");
                    String email = scanner.nextLine();
                    
                    gestorProveedores.agregarProveedor(new Proveedor(id, nombre, telefono, email));
                    break;
                case 2:
                    gestorProveedores.mostrarProveedores();
                    break;
                case 3:
                    System.out.println("Volviendo al menú principal...");
                    break;
                default:
                    System.out.println("Opción no válida. Intente de nuevo.");
            }
        } while (opcion != 3);
    }
}