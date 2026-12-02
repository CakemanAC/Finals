import java.util.Scanner;

public class Program4 {
    static void display(int[][] seats) { int count=0; System.out.println("\nSeat map (0=available, 1=booked):"); for(int r=0;r<4;r++){for(int c=0;c<5;c++){System.out.print(seats[r][c]+" ");if(seats[r][c]==0)count++;}System.out.println();}System.out.println("Available seats: "+count); }
    static void run(Scanner sc) {
        int[][] seats=new int[4][5]; int choice;
        do { display(seats); System.out.println("1 Book  2 Cancel  3 Display  0 Exit"); choice=Input.range(sc,"Choice: ",0,3);
            if(choice==1||choice==2){int r=Input.range(sc,"Row (1-4): ",1,4)-1,c=Input.range(sc,"Column (1-5): ",1,5)-1;
                if(choice==1){if(seats[r][c]==1)System.out.println("Seat already booked.");else{seats[r][c]=1;System.out.println("Seat booked.");}}
                else{if(seats[r][c]==0)System.out.println("Seat is empty.");else{seats[r][c]=0;System.out.println("Booking cancelled.");}}}
        }while(choice!=0);
    }
    public static void main(String[] args) { run(new Scanner(System.in)); }
}
