import java.util.Scanner;

public class Program5 {
    static void run(Scanner sc) {
        int[][] t=new int[3][4]; int max=-21;
        for(int r=0;r<3;r++)for(int c=0;c<4;c++)t[r][c]=Input.range(sc,"Sensor "+(r+1)+", period "+(c+1)+" (-20 to 60): ",-20,60);
        for(int r=0;r<3;r++){int sum=0;for(int c=0;c<4;c++){sum+=t[r][c];if(t[r][c]>max)max=t[r][c];}System.out.printf("Sensor %d average: %.2f%n",r+1,sum/4.0);}
        System.out.println("Alerts (above 35):");for(int r=0;r<3;r++)for(int c=0;c<4;c++)if(t[r][c]>35)System.out.println("Sensor "+(r+1)+", period "+(c+1)+": "+t[r][c]);
        System.out.println("Maximum: "+max+" at:");for(int r=0;r<3;r++)for(int c=0;c<4;c++)if(t[r][c]==max)System.out.println("Sensor "+(r+1)+", period "+(c+1));
    }
    public static void main(String[] args) { run(new Scanner(System.in)); }
}
