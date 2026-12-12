import java.util.Scanner;
class checkPalindromeLogic{
    public static boolean isPalindrome(String s){
        int start = 0;
        int end = s.length() - 1;

        while(start < end){
            while(start < end && !Character.isLetterOrDigit(s.charAt(start))){
                start++;
            }
            while(start<end && !Character.isLetterOrDigit(s.charAt(end))){
                end--;
            }
            if(Character.toLowerCase(s.charAt(start)) != Character.toLowerCase(s.charAt(end))){
                return false;
            }else{
                start++;
                end--;
            }
        }
        return true;
    }
}
public class CheckStringPalindrome {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a String: ");
        String s = sc.nextLine();

        System.out.println(checkPalindromeLogic.isPalindrome(s));

        boolean result = checkPalindromeLogic.isPalindrome(s);
        if(result == true){
            System.out.println("It is palindrome");
        }else{
            System.out.println("not a palindrome");
        }

    }
}