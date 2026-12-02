import java.util.Scanner;

public class Program1 {
    static void run(Scanner sc) {
        int n = Input.range(sc, "Number of students (1-50): ", 1, 50);
        int[] scores = new int[n];
        int sum = 0, high = -1, low = 101, pass = 0, fail = 0;
        for (int i = 0; i < n; i++) {
            scores[i] = Input.range(sc, "Score for student " + (i + 1) + " (0-100): ", 0, 100);
            sum += scores[i];
            if (scores[i] > high) high = scores[i];
            if (scores[i] < low) low = scores[i];
            if (scores[i] >= 75) pass++; else fail++;
        }
        System.out.printf("Average: %.2f%nHighest: %d%nLowest: %d%nPass: %d%nFail: %d%n", (double)sum/n, high, low, pass, fail);
        System.out.print("Highest score achieved by student(s): ");
        for (int i = 0; i < n; i++) if (scores[i] == high) System.out.print((i + 1) + " ");
    }
    public static void main(String[] args) { run(new Scanner(System.in)); }
}
