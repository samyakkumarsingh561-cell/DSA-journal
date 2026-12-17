import java.util.Scanner;

public class palindromeno {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        
        int reversed = 0;
        int original = num;
        while(num>0){
            int rem = num % 10;
            reversed = reversed * 10+rem;
            num = num/10;
        }
        if (original == reversed){
            System.out.println("palindrome");
        }else{
            System.out.println("no");
        }
        sc.close();

    }}

    

