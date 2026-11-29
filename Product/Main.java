public class Main {

    public static void main(String[] args) {

        ProductDAO dao = new ProductDAO();

        // Creating Product objects
        Product p1 = new Product(
            101, "Laptop", "Electronics", 50000, 5
        );

        Product p2 = new Product(
            102, "Mobile", "Electronics", 20000, 15
        );

        Product p3 = new Product(
            103, "Keyboard", "Accessories", 1000, 8
        );

        // 1. ADD PRODUCTS
        dao.addProduct(p1);
        dao.addProduct(p2);
        dao.addProduct(p3);

        // 2. VIEW ALL PRODUCTS
        dao.viewProducts();

        // 3. SEARCH PRODUCT
        dao.searchProduct(101);

        // 4. UPDATE PRODUCT
        Product p4 = new Product(
            101, "Dell Laptop", "Electronics", 55000, 20
        );

        dao.updateProduct(p4);

        // 5. DELETE PRODUCT
        dao.deleteProduct(103);

        // 6. DISPLAY LOW-STOCK PRODUCTS
        dao.viewLowStockProducts();

        // DISPLAY UPDATED PRODUCTS
        System.out.println("\nAfter Operations:");

        dao.viewProducts();
    }
}