import java.util.Scanner;

public class largets {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        if(n==0){
            System.out.println("lol");

        }else{

        
        int max = n;
        while(true){
            n=sc.nextInt();
            if(n == 0){
                break;
            }
            else if(n > max){
                max=n;
            }
        
        }
        System.out.println(max);
    }
        sc.close();
    }


    
}
