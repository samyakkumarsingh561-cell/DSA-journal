import java.util.Scanner;
public class fibonacci {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the no of times for fibonacci");
        int n = sc.nextInt();
        
        int a = 0;
        int b = 1;
        for (int i=1;i<=n;i++){
            System.out.println(a+"");
            int next = a + b;
            a = b;
            b = next;
        }
        sc.close();
    }
    
}
