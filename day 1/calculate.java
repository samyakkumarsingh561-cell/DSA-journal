import java.util.Scanner;
public class calculate {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        double a = sc.nextDouble();
        double b = sc.nextDouble();
        String op = sc.next();

        if(op.equals("+")){
            System.out.println(a + b);
       }else if(op.equals("-")){
            System.out.println(a - b);
       }else if(op.equals("*")){
            System.out.println(a * b);
       }else if(op.equals(("/"))){
        if(b != 0){
            System.out.println(a/b);
        }else{
            System.out.println("ono");
        }
       }else{
        System.out.println("Invalid");
       }

    
sc.close();
    }
}
