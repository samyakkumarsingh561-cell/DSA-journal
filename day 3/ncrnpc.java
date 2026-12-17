import java.util.Scanner;
public class ncrnpc {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int r = sc.nextInt();
        if(n<0||r<0||n<r){
            sc.close();
            return;
        }

        long factn = 1;
        for(int i =1;i<n;i++){
            factn *= i;
        }
        long factr=1;
        for(int i=1;i<r;i++){
            factr*=i;
        }
        long factnr=1;
        for(int i=1;i<(n-r);i++){
            factnr  *= i;
        }
        long npr = factn/factnr;
        long ncr = factn/(factr*factnr);

        System.out.println(npr);
        System.out.println(ncr);
        sc.close();
    
    }
    
}
