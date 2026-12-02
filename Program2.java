import java.util.Scanner;

public class Program2 {
    static void run(Scanner sc) {
        String[] names = {"Notebook", "Pen", "Folder", "USB"};
        int[] stock = new int[4], reorder = {5,10,5,2}, target = {20,30,20,10};
        int totalStock = 0, totalOrder = 0;
        for (int i = 0; i < 4; i++) stock[i] = Input.range(sc, names[i] + " stock (0-10000): ", 0, 10000);
        System.out.println("\nReorder report:");
        for (int i = 0; i < 4; i++) {
            totalStock += stock[i];
            System.out.printf("%-10s Stock: %d", names[i], stock[i]);
            if (stock[i] <= reorder[i]) {
                int order = target[i] - stock[i]; totalOrder += order;
                System.out.println("  REORDER: " + order);
            } else System.out.println("  OK");
        }
        System.out.println("Total units in stock: " + totalStock + "\nTotal suggested order: " + totalOrder);
    }
    public static void main(String[] args) { run(new Scanner(System.in)); }
}
