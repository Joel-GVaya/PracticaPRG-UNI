package sales;

import shop.ClothingItem;
import shop.Inventory;

public class SalesRegister {
    private static long totalSalesCount;
    private static double totalSalesAmount;

    public static ClothingItem processSale(Inventory inventory, String name, char size) {
        ClothingItem item = inventory.extractItem(name, size);
        if (item != null) {
            totalSalesCount++;
            totalSalesAmount += item.getPrice();
            return item;
        } else {
            System.out.println("Artículo no disponible para la venta: " + name + " tamaño " + size);
            return null;
        }
    }

    public static long getTotalSalesCount() {
        return totalSalesCount;
    }

    public static double getTotalSalesAmount() {
        return totalSalesAmount;
    }

    public static String getBalance() {
        return "Total de ventas: " + totalSalesCount + ", Monto total de ventas: $" + totalSalesAmount;
    }

    public static void resetTotalSalesCount() {
        totalSalesCount = 0;
    }

    public static void resetTotalSalesAmount() {
        totalSalesAmount = 0.0;
    }
}
