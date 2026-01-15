package main;
 
import model.Product;
import model.Sale;
import model.Amount;
import java.util.Scanner;
 
public class Shop {
 
    private Amount cash;
    private Product[] inventory;
    private int numberProducts;
    private Sale[] sales;
    
    public static int numberClientSale = 0;
 
    final static double TAX_RATE = 1.04;
    
    public Shop() {
        inventory = new Product[10];
        sales = new Sale[10];
        cash= new Amount (100.00);
    }
 
    public static void main(String[] args) {
        Shop shop = new Shop();
 
        shop.loadInventory();
 
        Scanner scanner = new Scanner(System.in);
        int opcion = 0;
        boolean exit = false;
 
        do {
            System.out.println("\n");
            System.out.println("===========================");
            System.out.println("Menu principal miTienda.com");
            System.out.println("===========================");
            System.out.println("1) Contar caja");
            System.out.println("2) A\u00f1adir producto");
            System.out.println("3) A\u00f1adir stock");
            System.out.println("4) Marcar un producto con proxima caducidad");
            System.out.println("5) Ver inventario");
            System.out.println("6) Venta");
            System.out.println("7) Ver ventas");
            System.out.println("8) Ver dinero total");
            System.out.println("10) Salir");
            System.out.print("Seleccione una opcion: ");
            opcion = scanner.nextInt();
 
            switch (opcion) {
                case 1:
                    shop.showCash();
                    break;
 
                case 2:
                    shop.addProduct();
                    break;
 
                case 3:
                    shop.addStock();
                    break;
 
                case 4:
                    shop.setExpired();
                    break;
 
                case 5:
                    shop.showInventory();
                    break;
 
                case 6:
                    shop.sale();
                    break;
 
                case 7:
                    shop.showSales();
                    break;
 
                case 8:
                    shop.showTotalAmount();
                    break;
 
                case 10:
                    exit = true;
                    break;
            }
        } while (!exit);
    }
 
    /**
     * load initial inventory to shop
     */
    public void loadInventory() {
        addProduct(new Product("Manzana", 10.00, true, 10));
        addProduct(new Product("Pera", 20.00, true, 20));
        addProduct(new Product("Hamburguesa", 30.00, true, 30));
        addProduct(new Product("Fresa", 5.00, true, 20));
    }
 
    /**
     * show current total cash
     */
    private void showCash() {
        System.out.println("Dinero actual: " + cash+" "+ cash.getCurrency());
    }
 
    /**
     * add a new product to inventory getting data from console
     */
    public void addProduct() {
        if (isInventoryFull()) {
            System.out.println("No se pueden a\u00f1adir mas productos");
            return;
        }
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nombre: ");
        String name = scanner.nextLine();
        System.out.print("Precio mayorista: ");
        double wholesalerPrice = scanner.nextDouble();
        System.out.print("Stock: ");
        int stock = scanner.nextInt();
        boolean comprove = true;
 
        for (Product product : inventory) {
            if (product != null && product.getName().equalsIgnoreCase(name)) {
                comprove = false;
            }
        }
        if (comprove) {
            addProduct(new Product(name, wholesalerPrice, true, stock));
        } else {
            System.out.println("Este producto ya existe");
        }
    }
 
    /**
     * add stock for a specific product
     */
    public void addStock() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Seleccione el nombre de un producto: ");
        String nombre = scanner.next();
        Product product = findProduct(nombre);
 
        if (product != null) {
            // ask for stock
            System.out.print("Seleccione la cantidad a a\u00f1adir: ");
            int stock = scanner.nextInt();
            // update stock product
            stock += product.getStock();
            product.setStock(stock);
            System.out.println("El stock del producto " + nombre + " ha cambiado a " + product.getStock());
 
        } else {
            System.out.println("No se ha encontrado el producto con nombre " + nombre);
        }
    }
 
    /**
     * set a product as expired
     */
    private void setExpired() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Seleccione el nombre de un producto: ");
        String nombre = scanner.next();
 
        Product product = findProduct(nombre);
 
        if (product != null) {
            product.expire();
            System.out.println("El stock del producto " + nombre + " ha cambiado a " + product.getPublicPrice()+" "+ cash.getCurrency());
 
        }
    }
 
    /**
     * show all inventory
     */
    public void showInventory() {
        System.out.println("Inventario actual de la tienda:");
        for (Product product : inventory) {
            if (product != null) {
                System.out.println(product.toString()+" "+ cash.getCurrency());
            }
        }
    }
 
    /**
     * make a sale of products to a client
     */
    public void sale() {
        // ask for client name
        Product[] products = new Product[10];
        int numberProductsSale = 0;
        Scanner sc = new Scanner(System.in);
        System.out.println("Iniciando venta, escriba el nombre cliente");
        String cliente = sc.nextLine();
 
        // sale product until input name is not 0
        double totalAmount = 0.0;
        String nombre = "";
        while (!nombre.equals("0")) {
            System.out.println("Introduce el nombre del producto, escribir 0 para terminar:");
            nombre = sc.nextLine();
 
            if (nombre.equals("0")) {
                break;
            }
            Product product = findProduct(nombre);
            boolean disponible = false;
 
            if (product != null && product.isAvailable()) {
                disponible = true;
                totalAmount += product.getPublicPrice();
                product.setStock(product.getStock() - 1);
 
                if (numberProductsSale == 10) {
                    System.out.println("No se pueden a\u00f1adir mas productos, se ha alcanzado el maximo de " + products.length);
                } else {
                    products[numberProductsSale] = product;
                    numberProductsSale++;
                }
                // if no more stock, set as not available to sale
                if (product.getStock() == 0) {
                    product.setAvailable(false);
                }
                System.out.println("Producto a\u00f1adido con éxito");
            }
 
            if (!disponible) {
                System.out.println("Producto no encontrado o sin stock");
            }
        }
 
        // show cost total
        totalAmount = totalAmount * TAX_RATE;
        cash.setValue(cash.getValue() +totalAmount);
 
        if (numberClientSale == 10) {
            System.out.println("No se pueden a\u00f1adir mas productos, se ha alcanzado el maximo de " + sales.length);
        } else {
            sales[numberClientSale] = new Sale(cliente, products, cash);
            numberClientSale++;
        }
 
        System.out.println("Venta realizada con exito, total: " + totalAmount + " " + cash.getCurrency());
    }
 
    /**
     * show all sales
     */
    private void showSales() {
        System.out.println("Lista de ventas:");
        for (Sale sale : sales) {
            if (sale != null) {
                System.out.println(sale.getClient());
            }
        }
    }
 
    /**
     * add a product to inventory
     *
     * @param product
     */
    public void addProduct(Product product) {
        if (isInventoryFull()) {
            System.out.println("No se pueden a\u00f1adir mas productos, se ha alcanzado el maximo de " + inventory.length);
            return;
        }
        inventory[numberProducts] = product;
        numberProducts++;
    }
 
    public void showTotalAmount() {
        Amount totalAmount;
        totalAmount= new Amount (0);
        totalAmount.setValue(cash.getValue());
        System.out.println("Total del dinero:");
        for (Sale sale : sales) {
            if (sale != null) {
                totalAmount.setValue(totalAmount.getValue() + sale.getamount());
            }
        }
        System.out.println(totalAmount.getValue()+" "+totalAmount.getCurrency());
    }
 
    /**
     * check if inventory is full or not
     *
     * @return true if inventory is full
     */
    public boolean isInventoryFull() {
        if (numberProducts == 10) {
            return true;
        } else {
            return false;
        }
    }
 
    /**
     * find product by name
     *
     * @param name
     * @return product found by name
     */
    public Product findProduct(String name) {
        for (int i = 0; i < inventory.length; i++) {
            if (inventory[i] != null && inventory[i].getName().equalsIgnoreCase(name)) {
                return inventory[i];
            }
        }
        return null;
    }
 
}