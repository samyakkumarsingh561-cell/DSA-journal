import java.util.Scanner;

public class bill {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        double units = sc.nextDouble();

        if(units<0){
            System.out.println("error");
        }else{
            double bill = 0;
            if(units <= 100){
                bill = units * 1.5;
            }else if(units <= 200){
                bill = (100 * 1.5) + ((units - 100)* 2.5);
            }else{
                bill = (100 * 1.5) + (200 * 2.5) + ((units-300)*4.0);
            }
            System.out.println(bill);
        }
        sc.close();
    }
    
}
