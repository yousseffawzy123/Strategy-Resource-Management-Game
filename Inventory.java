
class Inventory {
    private final HashMap<Object, Integer> items;

    public Inventory() {
        this.items = new HashMap<>();
    }

    public void addItem(Object resource, int quantity) {
        items.put(resource, items.getOrDefault(resource, 0) + quantity);
    }

    public boolean removeItem(Object resource, int quantity) {
        int currentCount = items.getOrDefault(resource, 0);
        if (currentCount >= quantity) {
            items.put(resource, currentCount - quantity);
            return true;
        }
        return false; // Not enough resources
    }

    public int getItemCount(Object resource) {
        return items.getOrDefault(resource, 0);
    }

    public boolean hasItem(Object resource, int quantity) {
        return getItemCount(resource) >= quantity;
    }

    public void printInventory() {
        System.out.println("Inventory Contents:");
        for (Map.Entry<Object, Integer> entry : items.entrySet()) {
            System.out.println("- " + entry.getKey() + ": " + entry.getValue());
        }
    }
}