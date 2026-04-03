package app;

import java.util.Scanner;
import test.TestClothingItem;
import test.TestInventory;
import test.TestSalesRegister;
import shop.ClothingItem;
import shop.Inventory;
import sales.SalesRegister;

public class main {
    private static Scanner scanner;

    public static void main(String[] args) {
        ClothingItem item1 = new ClothingItem("Camisa", 25.99, 'M');
        if (item1 != null) {
            TestClothingItem.checkClass(item1.getClass());
        }

        Inventory inventario = new Inventory(10);
        scanner = new Scanner(System.in);

        inventario.addItem(new ClothingItem("Camisa", 25.99, 'M'));
        inventario.addItem(new ClothingItem("Pantalón", 39.99, 'L'));
        inventario.addItem(new ClothingItem("Falda", 29.99, 'S'));
        inventario.addItem(new ClothingItem("Chaqueta", 59.99, 'M'));
        inventario.addItem(new ClothingItem("Vestido", 49.99, 'L'));
        inventario.addItem(new ClothingItem("Camiseta", 19.99, 'S'));

        TestInventory.checkClass(inventario.getClass());
        TestSalesRegister.checkSalesRegister();

        int opcion;
        do {
            opcion = mostrarMenu();
            switch (opcion) {
                case 1:
                    opcionAgregarPrenda(inventario);
                    break;
                case 2:
                    opcionMostrarInventario(inventario);
                    break;
                case 3:
                    opcionProcesarVenta(inventario);
                    break;
                case 4:
                    opcionMostrarVentas();
                    break;
                case 5:
                    System.out.println("Finalizando el programa. ¡Hasta luego!");
                    break;
                default:
                    System.out.println("Opción no válida. Inténtalo de nuevo.");
                    break;
            }
        } while (opcion != 5);

        scanner.close();
    }

    private static int mostrarMenu() {
        System.out.println("\n===== MENÚ =====");
        System.out.println("1. Añadir prenda al inventario");
        System.out.println("2. Mostrar inventario");
        System.out.println("3. Registrar venta");
        System.out.println("4. Mostrar ventas procesadas");
        System.out.println("5. Salir");
        System.out.print("Selecciona una opción (1-5): ");

        String linea = scanner.nextLine();
        try {
            int opcion = Integer.parseInt(linea);
            if (opcion >= 1 && opcion <= 5) {
                return opcion;
            }
        } catch (NumberFormatException e) {
        }
        return -1;
    }

    private static void opcionAgregarPrenda(Inventory inventario) {
        System.out.print("Nombre de la prenda: ");
        String nombre = scanner.nextLine();

        System.out.print("Precio de la prenda: ");
        double precio;
        try {
            precio = Double.parseDouble(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Precio inválido. Operación cancelada.");
            return;
        }

        System.out.print("Talla de la prenda (una letra): ");
        String tallaStr = scanner.nextLine();
        if (tallaStr.isEmpty()) {
            System.out.println("Talla inválida. Operación cancelada.");
            return;
        }
        char talla = tallaStr.charAt(0);

        ClothingItem item = new ClothingItem(nombre, precio, talla);
        if (inventario.addItem(item)) {
            System.out.println("Prenda añadida correctamente al inventario.");
        } else {
            System.out.println("No se pudo añadir la prenda: inventario lleno.");
        }
    }

    private static void opcionMostrarInventario(Inventory inventario) {
        System.out.println(inventario.toString());
    }

    private static void opcionProcesarVenta(Inventory inventario) {
        System.out.print("Nombre de la prenda a vender: ");
        String nombre = scanner.nextLine();

        System.out.print("Talla de la prenda a vender (una letra): ");
        String tallaStr = scanner.nextLine();
        if (tallaStr.isEmpty()) {
            System.out.println("Talla inválida. Operación cancelada.");
            return;
        }
        char talla = tallaStr.charAt(0);

        ClothingItem prendaVendida = SalesRegister.processSale(inventario, nombre, talla);
        if (prendaVendida != null) {
            System.out.println("Venta realizada con éxito: " + prendaVendida);
        } else {
            System.out.println("No se pudo realizar la venta: prenda no disponible.");
        }
    }

    private static void opcionMostrarVentas() {
        System.out.println("Ventas procesadas: " + SalesRegister.getTotalSalesCount());
        System.out.println("Monto total facturado: $" + SalesRegister.getTotalSalesAmount());
    }
}
