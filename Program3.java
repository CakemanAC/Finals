import java.util.Scanner;

public class Program3 {
    static void run(Scanner sc) {
        int[][] sales = new int[3][5]; int[] branch = new int[3], day = new int[5]; int grand = 0, high = 0;
        for (int r=0;r<3;r++) for(int c=0;c<5;c++) sales[r][c] = Input.range(sc,"Branch "+(r+1)+", day "+(c+1)+" sales (0-1000000): ",0,1000000);
        for(int r=0;r<3;r++){ for(int c=0;c<5;c++){branch[r]+=sales[r][c]; day[c]+=sales[r][c];} grand+=branch[r]; if(branch[r]>high)high=branch[r]; }
        for(int r=0;r<3;r++)System.out.println("Branch "+(r+1)+" total: PHP "+branch[r]);
        for(int c=0;c<5;c++)System.out.println("Day "+(c+1)+" total: PHP "+day[c]);
        System.out.println("Grand total: PHP "+grand+"\nHighest branch total: PHP "+high+" (branch(es): ");
        for(int r=0;r<3;r++)if(branch[r]==high)System.out.print((r+1)+" "); System.out.println(");");
    }
    public static void main(String[] args) { run(new Scanner(System.in)); }
}
