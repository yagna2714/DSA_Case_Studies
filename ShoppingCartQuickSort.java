

public class ShoppingCartQuickSort {

    static int comparisons = 0;

    static class Product {
        String name;
        double price;
        Product(String name, double price) {
            this.name = name;
            this.price = price;
        }
    }

    static int partition(Product[] cart, int low, int high) {
        double pivot = cart[high].price;
        int i = low - 1;
        for (int j = low; j < high; j++) {
            comparisons++;
            if (cart[j].price <= pivot) {
                i++;
                Product temp = cart[i]; cart[i] = cart[j]; cart[j] = temp;
            }
        }
        Product temp = cart[i+1]; cart[i+1] = cart[high]; cart[high] = temp;
        return i + 1;
    }

    static void quickSort(Product[] cart, int low, int high) {
        if (low < high) {
            int pi = partition(cart, low, high);
            quickSort(cart, low, pi - 1);
            quickSort(cart, pi + 1, high);
        }
    }

    static void displayCart(Product[] cart) {
        System.out.printf("%-25s %s%n", "Product", "Price (Rs)");
        System.out.println("--------------------------------------");
        for (Product p : cart)
            System.out.printf("%-25s %.2f%n", p.name, p.price);
        System.out.println("--------------------------------------");
    }

    public static void main(String[] args) {
        Product[] cart = {
            new Product("Wireless Headphones",  2499.00),
            new Product("Running Shoes",        1899.00),
            new Product("Smart Watch",          5999.00),
            new Product("Yoga Mat",              799.00),
            new Product("Laptop Bag",           1299.00),
            new Product("USB-C Hub",            1099.00),
            new Product("Mechanical Keyboard",  3499.00),
            new Product("Desk Lamp",             649.00)
        };

        System.out.println("Online Shopping Cart - Quick Sort by Price");
        System.out.println("\nUnsorted Cart:");
        displayCart(cart);

        quickSort(cart, 0, cart.length - 1);

        System.out.println("\nSorted Cart (Price: Low to High):");
        displayCart(cart);

        System.out.println("\nTotal Comparisons : " + comparisons);
        
    }
}
