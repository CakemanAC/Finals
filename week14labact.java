
import java.util.Scanner;

class Input {
    static int range(Scanner sc, String prompt, int min, int max) {
        int n;
        while (true) {
            System.out.print(prompt);
            if (sc.hasNextInt()) {
                n = sc.nextInt();
                if (n >= min && n <= max) return n;
            } else sc.next();
            System.out.println("Invalid input. Enter a number from " + min + " to " + max + ".");
        }
    }
}

class Program1 {

    static void run(Scanner sc) {
        int n = Input.range(sc, "Number of students (1-50): ", 1, 50);
        int[] scores = new int[n];
        int sum = 0;
        int high = -1;
        int low = 101;
        int pass = 0;
        int fail = 0;

        for (int i = 0; i < n; i++) {
            scores[i] = Input.range(sc, "Score for student " + (i + 1) + " (0-100): ", 0, 100);
            sum += scores[i];

            if (scores[i] > high) {
                high = scores[i];
            }

            if (scores[i] < low) {
                low = scores[i];
            }

            if (scores[i] >= 75) {
                pass++;
            } else {
                fail++;
            }
        }

        System.out.printf("Average: %.2f%nHighest: %d%nLowest: %d%nPass: %d%nFail: %d%n", (double) sum / n, high, low, pass, fail);
        System.out.print("Highest score achieved by student(s): ");

        for (int i = 0; i < n; i++) {
            if (scores[i] == high) {
                System.out.print((i + 1) + " ");
            }
        }
        System.out.println();
    }

    public static void main(String[] args) {
        run(new Scanner(System.in));
    }
}


class Program2 {

    static void run(Scanner sc) {
        String[] names = {"Notebook", "Pen", "Folder", "USB"};
        int[] stock = new int[4];
        int[] reorder = {5, 10, 5, 2};
        int[] target = {20, 30, 20, 10};
        int totalStock = 0;
        int totalOrder = 0;

        for (int i = 0; i < 4; i++) {
            stock[i] = Input.range(sc, names[i] + " stock (0-10000): ", 0, 10000);
        }

        System.out.println("\nReorder report:");
        for (int i = 0; i < 4; i++) {
            totalStock += stock[i];
            System.out.printf("%-10s Stock: %d", names[i], stock[i]);

            if (stock[i] <= reorder[i]) {
                int order = target[i] - stock[i];
                totalOrder += order;
                System.out.println("  REORDER: " + order);
            } else {
                System.out.println("  OK");
            }
        }

        System.out.println("Total units in stock: " + totalStock);
        System.out.println("Total suggested order: " + totalOrder);
    }

    public static void main(String[] args) {
        run(new Scanner(System.in));
    }
}



class Program3 {

    static void run(Scanner sc) {
        int[][] sales = new int[3][5];
        int[] branch = new int[3];
        int[] day = new int[5];
        int grand = 0;
        int high = 0;

        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 5; c++) {
                sales[r][c] = Input.range(sc, "Branch " + (r + 1) + ", day " + (c + 1) + " sales (0-1000000): ", 0, 1000000);
            }
        }

        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 5; c++) {
                branch[r] += sales[r][c];
                day[c] += sales[r][c];
            }
            grand += branch[r];
            if (branch[r] > high) {
                high = branch[r];
            }
        }

        for (int r = 0; r < 3; r++) {
            System.out.println("Branch " + (r + 1) + " total: PHP " + branch[r]);
        }

        for (int c = 0; c < 5; c++) {
            System.out.println("Day " + (c + 1) + " total: PHP " + day[c]);
        }

        System.out.println("Grand total: PHP " + grand);
        System.out.print("Highest branch total: PHP " + high + " (branch(es): ");
        for (int r = 0; r < 3; r++) {
            if (branch[r] == high) {
                System.out.print((r + 1) + " ");
            }
        }
        System.out.println(");");
    }

    public static void main(String[] args) {
        run(new Scanner(System.in));
    }
}



class Program4 {

    static void display(int[][] seats) {
        int count = 0;
        System.out.println("\nSeat map (0=available, 1=booked):");

        for (int r = 0; r < 4; r++) {
            for (int c = 0; c < 5; c++) {
                System.out.print(seats[r][c] + " ");
                if (seats[r][c] == 0) {
                    count++;
                }
            }
            System.out.println();
        }

        System.out.println("Available seats: " + count);
    }

    static void run(Scanner sc) {
        int[][] seats = new int[4][5];
        int choice;

        do {
            display(seats);
            System.out.println("1 Book  2 Cancel  3 Display  0 Exit");
            choice = Input.range(sc, "Choice: ", 0, 3);

            if (choice == 1 || choice == 2) {
                int r = Input.range(sc, "Row (1-4): ", 1, 4) - 1;
                int c = Input.range(sc, "Column (1-5): ", 1, 5) - 1;

                if (choice == 1) {
                    if (seats[r][c] == 1) {
                        System.out.println("Seat already booked.");
                    } else {
                        seats[r][c] = 1;
                        System.out.println("Seat booked.");
                    }
                } else {
                    if (seats[r][c] == 0) {
                        System.out.println("Seat is empty.");
                    } else {
                        seats[r][c] = 0;
                        System.out.println("Booking cancelled.");
                    }
                }
            }
        } while (choice != 0);
    }

    public static void main(String[] args) {
        run(new Scanner(System.in));
    }
}



class Program5 {

    static void run(Scanner sc) {
        int[][] t = new int[3][4];
        int max = -21;

        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 4; c++) {
                t[r][c] = Input.range(sc, "Sensor " + (r + 1) + ", period " + (c + 1) + " (-20 to 60): ", -20, 60);
            }
        }

        for (int r = 0; r < 3; r++) {
            int sum = 0;
            for (int c = 0; c < 4; c++) {
                sum += t[r][c];
                if (t[r][c] > max) {
                    max = t[r][c];
                }
            }
            System.out.printf("Sensor %d average: %.2f%n", r + 1, sum / 4.0);
        }

        System.out.println("Alerts (above 35):");
        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 4; c++) {
                if (t[r][c] > 35) {
                    System.out.println("Sensor " + (r + 1) + ", period " + (c + 1) + ": " + t[r][c]);
                }
            }
        }

        System.out.println("Maximum: " + max + " at:");
        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 4; c++) {
                if (t[r][c] == max) {
                    System.out.println("Sensor " + (r + 1) + ", period " + (c + 1));
                }
            }
        }
    }

    public static void main(String[] args) {
        run(new Scanner(System.in));
    }
}


class Program6 {

    static void run(Scanner sc) {
        String[] names = {"USB", "Notebook", "Pen", "Folder"};
        int[] prices = {350, 200, 20, 15};
        int[] stock = {10, 10, 20, 20};
        int[] cart = {0, 0, 0, 0};
        int choice;

        do {
            System.out.println("\n1 Add item  2 Remove quantity  3 View cart  4 Pay  0 Cancel");
            choice = Input.range(sc, "Choice: ", 0, 4);

            if (choice == 1 || choice == 2) {
                for (int i = 0; i < 4; i++) {
                    System.out.println((i + 1) + " " + names[i] + " PHP " + prices[i] + " Stock " + stock[i] + " Cart " + cart[i]);
                }

                int p = Input.range(sc, "Product (1-4): ", 1, 4) - 1;
                int q = Input.range(sc, "Quantity: ", 1, 10000);

                if (choice == 1) {
                    if (cart[p] + q > stock[p]) {
                        System.out.println("Not enough stock.");
                    } else {
                        cart[p] += q;
                    }
                } else {
                    if (q > cart[p]) {
                        System.out.println("Cannot remove more than cart quantity.");
                    } else {
                        cart[p] -= q;
                    }
                }
            } else if (choice == 3) {
                show(names, prices, cart);
            } else if (choice == 4) {
                int sub = 0;
                for (int i = 0; i < 4; i++) {
                    sub += cart[i] * prices[i];
                }

                if (sub == 0) {
                    System.out.println("Cart is empty.");
                    continue;
                }

                int discount = sub >= 1000 ? sub * 10 : 0;
                int totalCentavos = sub * 100 - discount;
                System.out.printf("Subtotal: PHP %d.00 Discount: PHP %.2f Total: PHP %.2f%n", sub, discount / 100.0, totalCentavos / 100.0);

                int cash = Input.range(sc, "Cash payment (whole pesos): ", 0, 10000000);
                if (cash * 100 < totalCentavos) {
                    System.out.println("Insufficient payment. Cart and stock unchanged.");
                } else {
                    for (int i = 0; i < 4; i++) {
                        stock[i] -= cart[i];
                    }
                    System.out.printf("Payment accepted. Change: PHP %.2f%n", (cash * 100 - totalCentavos) / 100.0);
                    show(names, prices, cart);
                    return;
                }
            }
        } while (choice != 0);

        System.out.println("Sale cancelled. Stock unchanged.");
    }

    static void show(String[] n, int[] p, int[] c) {
        int s = 0;
        System.out.println("Cart:");

        for (int i = 0; i < 4; i++) {
            if (c[i] > 0) {
                System.out.println(n[i] + " x" + c[i] + " = PHP " + (p[i] * c[i]));
                s += p[i] * c[i];
            }
        }

        System.out.println("Subtotal: PHP " + s);
    }

    public static void main(String[] args) {
        run(new Scanner(System.in));
    }
}


class Program7 {

    static void run(Scanner sc) {
        int[][] stock = {
            {20, 30, 40, 50},
            {15, 25, 35, 45},
            {10, 20, 30, 40}
        };
        int[][] history = new int[50][4];
        int count = 0;
        int choice;

        do {
            System.out.println("\n1 Transfer  2 Display stock  3 History  0 Exit");
            choice = Input.range(sc, "Choice: ", 0, 3);

            if (choice == 1) {
                int from = Input.range(sc, "Source warehouse (1-3): ", 1, 3) - 1;
                int to = Input.range(sc, "Destination warehouse (1-3): ", 1, 3) - 1;
                int p = Input.range(sc, "Product (1-4): ", 1, 4) - 1;
                int q = Input.range(sc, "Quantity: ", 1, 1000);

                if (from == to) {
                    System.out.println("Warehouses must differ.");
                } else if (stock[from][p] < q) {
                    System.out.println("Insufficient source stock.");
                } else if (stock[to][p] + q > 1000) {
                    System.out.println("Destination capacity exceeded.");
                } else if (count == 50) {
                    System.out.println("History is full.");
                } else {
                    stock[from][p] -= q;
                    stock[to][p] += q;

                    history[count][0] = from + 1;
                    history[count][1] = to + 1;
                    history[count][2] = p + 1;
                    history[count][3] = q;
                    count++;

                    System.out.println("Transfer recorded.");
                }
            } else if (choice == 2) {
                int[] totals = new int[4];

                for (int r = 0; r < 3; r++) {
                    System.out.print("Warehouse " + (r + 1) + ": ");
                    for (int c = 0; c < 4; c++) {
                        System.out.print(stock[r][c] + " ");
                        totals[c] += stock[r][c];
                    }
                    System.out.println();
                }

                System.out.print("Product totals: ");
                for (int i = 0; i < 4; i++) {
                    System.out.print(totals[i] + " ");
                }
                System.out.println();
            } else if (choice == 3) {
                if (count == 0) {
                    System.out.println("No transfers yet.");
                }
                for (int i = 0; i < count; i++) {
                    System.out.println((i + 1) + ": From WH" + history[i][0] + " to WH" + history[i][1] + ", product " + history[i][2] + ", qty " + history[i][3]);
                }
            }
        } while (choice != 0);
    }

    public static void main(String[] args) {
        run(new Scanner(System.in));
    }
}


class Program8 {

    static void run(Scanner sc) {
        int n = Input.range(sc, "Students (2-10): ", 2, 10);
        int[][] marks = new int[n][4];
        double[] avg = new double[n];
        int[] order = new int[n];

        for (int r = 0; r < n; r++) {
            for (int c = 0; c < 4; c++) {
                marks[r][c] = Input.range(sc, "Student " + (r + 1) + ", subject " + (c + 1) + " score: ", 0, 100);
            }

            int sum = 0;
            for (int c = 0; c < 4; c++) {
                sum += marks[r][c];
            }

            avg[r] = sum / 4.0;
            order[r] = r;
        }

        int[] subj = new int[4];
        for (int c = 0; c < 4; c++) {
            for (int r = 0; r < n; r++) {
                subj[c] += marks[r][c];
            }
        }

        for (int r = 0; r < n; r++) {
            boolean qualify = avg[r] >= 75;
            for (int c = 0; c < 4; c++) {
                if (marks[r][c] < 60) {
                    qualify = false;
                }
            }
            System.out.printf("Student %d average %.2f: %s%n", r + 1, avg[r], qualify ? "Qualified" : "Not qualified");
        }

        double min = subj[0] / (double) n;
        for (int c = 1; c < 4; c++) {
            if (subj[c] / (double) n < min) {
                min = subj[c] / (double) n;
            }
        }

        System.out.println("Subject averages:");
        for (int c = 0; c < 4; c++) {
            System.out.printf("Subject %d: %.2f%n", c + 1, subj[c] / (double) n);
            if (subj[c] / (double) n == min) {
                System.out.println("Lowest average subject: " + (c + 1));
            }
        }

        for (int i = 0; i < n - 1; i++) {
            for (int j = i + 1; j < n; j++) {
                if (avg[order[j]] > avg[order[i]]) {
                    int tmp = order[i];
                    order[i] = order[j];
                    order[j] = tmp;
                }
            }
        }

        System.out.println("Ranking:");
        int rank = 1;
        for (int i = 0; i < n; i++) {
            if (i > 0 && avg[order[i]] != avg[order[i - 1]]) {
                rank = i + 1;
            }
            System.out.printf("Rank %d: Student %d (%.2f)%n", rank, order[i] + 1, avg[order[i]]);
        }
    }

    public static void main(String[] args) {
        run(new Scanner(System.in));
    }
}

class Program9 {

    static void display(int[][] seats) {
        int available = 0;
        System.out.println("Theater seats (0=free, booking ID otherwise):");

        for (int r = 0; r < 5; r++) {
            for (int c = 0; c < 8; c++) {
                System.out.printf("%3d", seats[r][c]);
                if (seats[r][c] == 0) {
                    available++;
                }
            }
            System.out.println();
        }

        System.out.println("Available seats: " + available);
    }

    static void run(Scanner sc) {
        int[][] seats = new int[5][8];
        int next = 1;
        int choice;

        do {
            System.out.println("\n1 Group booking  2 Cancel booking  3 Display  0 Exit");
            choice = Input.range(sc, "Choice: ", 0, 3);

            if (choice == 1) {
                int size = Input.range(sc, "Group size (1-8): ", 1, 8);
                int foundRow = -1;
                int foundCol = -1;

                for (int r = 0; r < 5 && foundRow == -1; r++) {
                    int run = 0;
                    for (int c = 0; c < 8; c++) {
                        if (seats[r][c] == 0) {
                            run++;
                        } else {
                            run = 0;
                        }

                        if (run == size) {
                            foundRow = r;
                            foundCol = c - size + 1;
                            break;
                        }
                    }
                }

                if (foundRow == -1) {
                    System.out.println("No contiguous block available.");
                } else {
                    for (int c = foundCol; c < foundCol + size; c++) {
                        seats[foundRow][c] = next;
                    }
                    System.out.println("Booked. ID: " + next);
                    next++;
                }
            } else if (choice == 2) {
                int id = Input.range(sc, "Booking ID: ", 1, 1000000);
                int found = 0;

                for (int r = 0; r < 5; r++) {
                    for (int c = 0; c < 8; c++) {
                        if (seats[r][c] == id) {
                            seats[r][c] = 0;
                            found++;
                        }
                    }
                }

                if (found == 0) {
                    System.out.println("Unknown or cancelled ID.");
                } else {
                    System.out.println("Cancelled booking " + id + " (" + found + " seats).");
                }
            } else if (choice == 3) {
                display(seats);
            }
        } while (choice != 0);
    }

    public static void main(String[] args) {
        run(new Scanner(System.in));
    }
}


class Program10 {

    static void run(Scanner sc) {
        String[] names = {"Product 1", "Product 2", "Product 3"};
        int[] stock = {10, 15, 20};
        int[] reorder = {5, 5, 5};
        int[] price = {100, 50, 25};

        int[][] received = new int[3][7];
        int[][] demand = new int[3][7];
        int[][] sold = new int[3][7];
        int[][] closing = new int[3][7];
        int[][] lost = new int[3][7];
        int[] dailyRevenue = new int[7];

        for (int d = 0; d < 7; d++) {
            System.out.println("Day " + (d + 1));

            for (int p = 0; p < 3; p++) {
                received[p][d] = Input.range(sc, names[p] + " delivery (0-1000): ", 0, 1000);
                demand[p][d] = Input.range(sc, names[p] + " demand (0-1000): ", 0, 1000);

                int available = stock[p] + received[p][d];
                sold[p][d] = Math.min(available, demand[p][d]);
                lost[p][d] = demand[p][d] - sold[p][d];
                closing[p][d] = available - sold[p][d];

                stock[p] = closing[p][d];
                dailyRevenue[d] += sold[p][d] * price[p];
            }
        }

        int highest = 0;
        for (int d = 0; d < 7; d++) {
            System.out.println("Day " + (d + 1) + " revenue: PHP " + dailyRevenue[d]);
            if (dailyRevenue[d] > highest) {
                highest = dailyRevenue[d];
            }
        }

        for (int p = 0; p < 3; p++) {
            int totalSold = 0;
            int totalLost = 0;
            int revenue = 0;

            for (int d = 0; d < 7; d++) {
                totalSold += sold[p][d];
                totalLost += lost[p][d];
                revenue += sold[p][d] * price[p];
            }

            System.out.println(names[p] + ": sold " + totalSold + ", lost " + totalLost + ", revenue PHP " + revenue + ", final stock " + stock[p]);

            if (stock[p] <= reorder[p]) {
                System.out.println("LOW STOCK ALERT: " + names[p]);
            }
        }

        System.out.print("Highest revenue day(s): ");
        for (int d = 0; d < 7; d++) {
            if (dailyRevenue[d] == highest) {
                System.out.print((d + 1) + " ");
            }
        }
        System.out.println();

        for (int p = 0; p < 3; p++) {
            int deliveries = 0;
            int unitsSold = 0;

            for (int d = 0; d < 7; d++) {
                deliveries += received[p][d];
                unitsSold += sold[p][d];
            }

            System.out.println(names[p] + " stock check: opening " + new int[]{10, 15, 20}[p] + " + deliveries " + deliveries + " - sold " + unitsSold + " = closing " + stock[p]);
        }
    }

    public static void main(String[] args) {
        run(new Scanner(System.in));
    }
}


public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n===== WEEK 14 JAVA ARRAY ACTIVITIES =====");
            for (int i = 1; i <= 10; i++) {
                System.out.println(i + ". Program " + i);
            }
            System.out.println("0. Exit");

            choice = Input.range(sc, "Select program: ", 0, 10);

            switch (choice) {
                case 1:
                    Program1.run(sc);
                    break;
                case 2:
                    Program2.run(sc);
                    break;
                case 3:
                    Program3.run(sc);
                    break;
                case 4:
                    Program4.run(sc);
                    break;
                case 5:
                    Program5.run(sc);
                    break;
                case 6:
                    Program6.run(sc);
                    break;
                case 7:
                    Program7.run(sc);
                    break;
                case 8:
                    Program8.run(sc);
                    break;
                case 9:
                    Program9.run(sc);
                    break;
                case 10:
                    Program10.run(sc);
                    break;
                case 0:
                    System.out.println("Goodbye!");
                    break;
            }
        } while (choice != 0);
    }
}