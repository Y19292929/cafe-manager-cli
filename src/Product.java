public class Product {
    private int id;
    private String name;
    private int price;
    private int stock;

    public Product(int id, String name, int price, int stock) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.stock = stock;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getPrice() {
        return price;
    }

    public int getStock() {
        return stock;
    }

    public boolean hasEnoughStock(int quantity) {
        return stock >= quantity;
    }

    public void reduceStock(int quantity) {
        if (quantity <= 0) {
            return;
        }

        if (hasEnoughStock(quantity)) {
            stock -= quantity;
        }
    }

    public void display() {
        System.out.println(id + ". " + name + " / " + price + "円 / 在庫: " + stock);
    }
}
