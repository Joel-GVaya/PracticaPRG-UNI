package shop;

public class Inventory {
    private ClothingItem[] items;
    private int itemLength;
    private static final int MAX_SIZE = 6;

    public Inventory(int size) {
        this.items = new ClothingItem[size];
        this.itemLength = 0;
    }

    public int getItemCount() {
        return itemLength;
    }

    public boolean addItem(ClothingItem item) {
        if (itemLength < MAX_SIZE) {
            items[itemLength] = item;
            itemLength++;
            return true;
        }
        return false;
    }

    public int checkStock(String name, char size) {
        int count = 0;
        for (int i = 0; i < itemLength; i++) {
            if (items[i].getName().equals(name) && items[i].getSize() == size) {
                count++;
            }
        }
        return count;
    }

    public boolean removeItem(String name, char size) {
        if (checkStock(name, size) == 0) {
            return false;
        }
        int pos = -1;
        for (int i = 0; i < itemLength; i++) {
            if (items[i].getName().equals(name) && items[i].getSize() == size) {
                pos = i;
                break;
            }
        }
        if (pos == -1) {
            return false;
        }
        for (int i = pos; i < itemLength - 1; i++) {
            items[i] = items[i + 1];
        }
        items[itemLength - 1] = null;
        itemLength--;
        return true;
    }

    public ClothingItem extractItem(String name, char size) {
        ClothingItem prenda = null;
        if (checkStock(name, size) == 0) {
            return null;
        }

        for (ClothingItem item : items) {
            if (item != null && item.getName().equals(name) && item.getSize() == size) {
                prenda = item;
                removeItem(item.getName(), item.getSize());
                break;
            }

        }
        return prenda;
    }

    @Override
    public String toString() {
        String texto = String.format("%-15s %-10s %-10s%n", "Nombre", "Precio", "Talla");
        texto += "-".repeat(35) + "\n";

        for (int i = 0; i < itemLength; i++) {
            texto += String.format("%-15s %-10.2f %-10s%n",
                    items[i].getName(),
                    items[i].getPrice(),
                    items[i].getSize());
        }

        return texto;
    }

    /**
     * @return ClothingItem[] return the items
     */
    public ClothingItem[] getItems() {
        return items;
    }

    /**
     * @param items the items to set
     */
    public void setItems(ClothingItem[] items) {
        this.items = items;
    }

    /**
     * @return int return the itemLength
     */
    public int getItemLength() {
        return itemLength;
    }

    /**
     * @param itemLength the itemLength to set
     */
    public void setItemLength(int itemLength) {
        this.itemLength = itemLength;
    }

    /**
     * @return int return the MAX_SIZE
     */
    public static int getMAX_SIZE() {
        return MAX_SIZE;
    }
}
