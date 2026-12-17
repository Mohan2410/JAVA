import java.util.Scanner;
class RemoveDupLogic{
    public static String removeDuplicate(String s){
        StringBuilder result = new StringBuilder();
        for(int index=0;index<s.length();index++){
            char currentCharacter = s.charAt(index);

            if(result.indexOf(String.valueOf(currentCharacter)) == -1){
                result.append(currentCharacter);
            }
        }
        return result.toString();
    }
}
public class RemoveDupllicateFromString {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a String: ");
        String s = sc.next();

        String output = RemoveDupLogic.removeDuplicate(s);
        System.out.println("After removing duplicate: "+output);

    }
}
