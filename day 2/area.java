import java.util.Scanner;

public class area{
    public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int side = sc.nextInt();
    double area = (Math.sqrt(3)/4) * side * side;
    System.out.println(area);
    sc.close();    
    }
}