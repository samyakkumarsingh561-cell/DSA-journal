import java.util.Scanner;

public class palindrome {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.next();
        
        int left = 0;
        int right = str.length()-1;
        boolean isPalindrome = true;
        while(left<right){
            if(str.charAt(left)!=str.charAt(right)){
                isPalindrome = false;
            }
            left++;
            right--;
         }
   if(isPalindrome){
    System.out.println("it is palindrome");
   }else{
    System.out.println("not palindrome");
   }
   sc.close();
}
}
