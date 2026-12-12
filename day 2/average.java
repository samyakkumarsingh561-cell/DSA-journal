import java.util.Scanner;

public class average {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        if(n < 0){
            System.out.println("invalid");
        }else{
            double sum = 0;
            for(int i=0;i<n;i++){
                sum += sc.nextDouble();
            } 
            double avg = sum/n;
            System.out.println(avg);
        }
        sc.close();
    }    
}
