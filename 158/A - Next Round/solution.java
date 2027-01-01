import java.util.Scanner;
public class a158 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int k=sc.nextInt();
        //enter scores in array
        int[] scores = new int[n];
        for(int i=0;i<n;i++){
            scores[i]=sc.nextInt();
        }
        int threshold=scores[k-1];
        int count=0;
        for(int i=0;i<n;i++){
            if(scores[i]>=threshold && scores[i]>0){
                count=count+1;
            }
        }
        System.out.println(count);
 
 
 
 
 
 
    }
}