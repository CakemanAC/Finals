import java.util.Scanner;

public class Program10 {
    static void run(Scanner sc){String[] names={"Product 1","Product 2","Product 3"};int[] stock={10,15,20},reorder={5,5,5},price={100,50,25};int[][] received=new int[3][7],demand=new int[3][7],sold=new int[3][7],closing=new int[3][7],lost=new int[3][7];int[] dailyRevenue=new int[7];
        for(int d=0;d<7;d++){System.out.println("Day "+(d+1));for(int p=0;p<3;p++){received[p][d]=Input.range(sc,names[p]+" delivery (0-1000): ",0,1000);demand[p][d]=Input.range(sc,names[p]+" demand (0-1000): ",0,1000);int available=stock[p]+received[p][d];sold[p][d]=Math.min(available,demand[p][d]);lost[p][d]=demand[p][d]-sold[p][d];closing[p][d]=available-sold[p][d];stock[p]=closing[p][d];dailyRevenue[d]+=sold[p][d]*price[p];}}
        int highest=0;for(int d=0;d<7;d++){System.out.println("Day "+(d+1)+" revenue: PHP "+dailyRevenue[d]);if(dailyRevenue[d]>highest)highest=dailyRevenue[d];}
        for(int p=0;p<3;p++){int totalSold=0,totalLost=0,revenue=0;for(int d=0;d<7;d++){totalSold+=sold[p][d];totalLost+=lost[p][d];revenue+=sold[p][d]*price[p];}System.out.println(names[p]+": sold "+totalSold+", lost "+totalLost+", revenue PHP "+revenue+", final stock "+stock[p]);if(stock[p]<=reorder[p])System.out.println("LOW STOCK ALERT: "+names[p]);}
        System.out.print("Highest revenue day(s): ");for(int d=0;d<7;d++)if(dailyRevenue[d]==highest)System.out.print((d+1)+" ");System.out.println();
        for(int p=0;p<3;p++){int deliveries=0,unitsSold=0;for(int d=0;d<7;d++){deliveries+=received[p][d];unitsSold+=sold[p][d];}System.out.println(names[p]+" stock check: opening "+new int[]{10,15,20}[p]+" + deliveries "+deliveries+" - sold "+unitsSold+" = closing "+stock[p]);}
    }
    public static void main(String[] args){run(new Scanner(System.in));}
}
