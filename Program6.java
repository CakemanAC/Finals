import java.util.Scanner;

public class Program6 {
    static void run(Scanner sc) {
        String[] names={"USB","Notebook","Pen","Folder"}; int[] prices={350,200,20,15},stock={10,10,20,20},cart={0,0,0,0}; int choice;
        do {System.out.println("\n1 Add item  2 Remove quantity  3 View cart  4 Pay  0 Cancel");choice=Input.range(sc,"Choice: ",0,4);
            if(choice==1||choice==2){for(int i=0;i<4;i++)System.out.println((i+1)+" "+names[i]+" PHP "+prices[i]+" Stock "+stock[i]+" Cart "+cart[i]);int p=Input.range(sc,"Product (1-4): ",1,4)-1;int q=Input.range(sc,"Quantity: ",1,10000);
                if(choice==1){if(cart[p]+q>stock[p])System.out.println("Not enough stock.");else cart[p]+=q;}else{if(q>cart[p])System.out.println("Cannot remove more than cart quantity.");else cart[p]-=q;}}
            else if(choice==3)show(names,prices,cart);
            else if(choice==4){int sub=0;for(int i=0;i<4;i++)sub+=cart[i]*prices[i];if(sub==0){System.out.println("Cart is empty.");continue;}int discount=sub>=1000?sub*10:0;int totalCentavos=sub*100-discount;System.out.printf("Subtotal: PHP %d.00 Discount: PHP %.2f Total: PHP %.2f%n",sub,discount/100.0,totalCentavos/100.0);int cash=Input.range(sc,"Cash payment (whole pesos): ",0,10000000);if(cash*100<totalCentavos){System.out.println("Insufficient payment. Cart and stock unchanged.");}else{for(int i=0;i<4;i++)stock[i]-=cart[i];System.out.printf("Payment accepted. Change: PHP %.2f%n",(cash*100-totalCentavos)/100.0);show(names,prices,cart);return;}}
        }while(choice!=0);System.out.println("Sale cancelled. Stock unchanged.");
    }
    static void show(String[] n,int[] p,int[] c){int s=0;System.out.println("Cart:");for(int i=0;i<4;i++)if(c[i]>0){System.out.println(n[i]+" x"+c[i]+" = PHP "+(p[i]*c[i]));s+=p[i]*c[i];}System.out.println("Subtotal: PHP "+s);}
    public static void main(String[] args) { run(new Scanner(System.in)); }
}
