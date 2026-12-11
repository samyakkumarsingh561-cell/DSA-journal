import java.util.Scanner;

public class Armstrong {
    public static void main(String[] args) {
     Scanner sc = new Scanner(System.in);   

     int start = sc.nextInt();
     int end = sc.nextInt();
     for(int num=start;num<=end;num++){
       //count how many digits are there (/10)
       int digits = 0;
       int temp = num;
       while(temp>0){
        digits++;
        temp=temp/10;
       }
       //peel and then check the power then add thwe power to the sum (%10)
       int tempp = num;
       int sum=0;
       while(tempp>0){
        int digit = tempp%10;
       
       int power = 1;
       for (int i = 1;i<=digits;i++){
        power = power*digit;
       }
       sum = sum + power;
       tempp = tempp/10;
    }
      if (sum == num){
        System.out.print(num + " ");
      }
    }
      sc.close();
}
}
