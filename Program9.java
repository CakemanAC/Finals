import java.util.Scanner;

public class Program9 {
    static void display(int[][] seats){int available=0;System.out.println("Theater seats (0=free, booking ID otherwise):");for(int r=0;r<5;r++){for(int c=0;c<8;c++){System.out.printf("%3d",seats[r][c]);if(seats[r][c]==0)available++;}System.out.println();}System.out.println("Available seats: "+available);}
    static void run(Scanner sc){int[][] seats=new int[5][8];int next=1,choice;
        do{System.out.println("\n1 Group booking  2 Cancel booking  3 Display  0 Exit");choice=Input.range(sc,"Choice: ",0,3);
            if(choice==1){int size=Input.range(sc,"Group size (1-8): ",1,8),foundRow=-1,foundCol=-1;for(int r=0;r<5&&foundRow==-1;r++){int run=0;for(int c=0;c<8;c++){if(seats[r][c]==0)run++;else run=0;if(run==size){foundRow=r;foundCol=c-size+1;break;}}}if(foundRow==-1)System.out.println("No contiguous block available.");else{for(int c=foundCol;c<foundCol+size;c++)seats[foundRow][c]=next;System.out.println("Booked. ID: "+next);next++;}}
            else if(choice==2){int id=Input.range(sc,"Booking ID: ",1,1000000),found=0;for(int r=0;r<5;r++)for(int c=0;c<8;c++)if(seats[r][c]==id){seats[r][c]=0;found++;}if(found==0)System.out.println("Unknown or cancelled ID.");else System.out.println("Cancelled booking "+id+" ("+found+" seats).");}
            else if(choice==3)display(seats);
        }while(choice!=0);
    }
    public static void main(String[] args){run(new Scanner(System.in));}
}
