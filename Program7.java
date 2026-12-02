import java.util.Scanner;

public class Program7 {
    static void run(Scanner sc) {
        int[][] stock={{20,30,40,50},{15,25,35,45},{10,20,30,40}};int[][] history=new int[50][4];int count=0,choice;
        do {System.out.println("\n1 Transfer  2 Display stock  3 History  0 Exit");choice=Input.range(sc,"Choice: ",0,3);
            if(choice==1){int from=Input.range(sc,"Source warehouse (1-3): ",1,3)-1,to=Input.range(sc,"Destination warehouse (1-3): ",1,3)-1,p=Input.range(sc,"Product (1-4): ",1,4)-1,q=Input.range(sc,"Quantity: ",1,1000);
                if(from==to)System.out.println("Warehouses must differ.");else if(stock[from][p]<q)System.out.println("Insufficient source stock.");else if(stock[to][p]+q>1000)System.out.println("Destination capacity exceeded.");else if(count==50)System.out.println("History is full.");else{stock[from][p]-=q;stock[to][p]+=q;history[count][0]=from+1;history[count][1]=to+1;history[count][2]=p+1;history[count][3]=q;count++;System.out.println("Transfer recorded.");}}
            else if(choice==2){int[] totals=new int[4];for(int r=0;r<3;r++){System.out.print("Warehouse "+(r+1)+": ");for(int c=0;c<4;c++){System.out.print(stock[r][c]+" ");totals[c]+=stock[r][c];}System.out.println();}System.out.print("Product totals: ");for(int i=0;i<4;i++)System.out.print(totals[i]+" ");System.out.println();}
            else if(choice==3){if(count==0)System.out.println("No transfers yet.");for(int i=0;i<count;i++)System.out.println((i+1)+": From WH"+history[i][0]+" to WH"+history[i][1]+", product "+history[i][2]+", qty "+history[i][3]);}
        }while(choice!=0);
    }
    public static void main(String[] args) { run(new Scanner(System.in)); }
}
