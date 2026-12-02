import java.util.Scanner;

public class Program8 {
    static void run(Scanner sc) {
        int n=Input.range(sc,"Students (2-10): ",2,10);int[][] marks=new int[n][4];double[] avg=new double[n];int[] order=new int[n];
        for(int r=0;r<n;r++){for(int c=0;c<4;c++)marks[r][c]=Input.range(sc,"Student "+(r+1)+", subject "+(c+1)+" score: ",0,100);int sum=0;for(int c=0;c<4;c++)sum+=marks[r][c];avg[r]=sum/4.0;order[r]=r;}
        int[] subj=new int[4];for(int c=0;c<4;c++){for(int r=0;r<n;r++)subj[c]+=marks[r][c];}
        for(int r=0;r<n;r++){boolean qualify=avg[r]>=75;for(int c=0;c<4;c++)if(marks[r][c]<60)qualify=false;System.out.printf("Student %d average %.2f: %s%n",r+1,avg[r],qualify?"Qualified":"Not qualified");}
        double min=subj[0]/(double)n;for(int c=1;c<4;c++)if(subj[c]/(double)n<min)min=subj[c]/(double)n;System.out.println("Subject averages:");for(int c=0;c<4;c++){System.out.printf("Subject %d: %.2f%n",c+1,subj[c]/(double)n);if(subj[c]/(double)n==min)System.out.println("Lowest average subject: "+(c+1));}
        for(int i=0;i<n-1;i++)for(int j=i+1;j<n;j++)if(avg[order[j]]>avg[order[i]]){int tmp=order[i];order[i]=order[j];order[j]=tmp;}
        System.out.println("Ranking:");int rank=1;for(int i=0;i<n;i++){if(i>0&&avg[order[i]]!=avg[order[i-1]])rank=i+1;System.out.printf("Rank %d: Student %d (%.2f)%n",rank,order[i]+1,avg[order[i]]);}
    }
    public static void main(String[] args) { run(new Scanner(System.in)); }
}
