import java.util.Map;

import java.util.HashMap;
import java.util.Scanner;

class OccuranceOfEachCharacterLogic {
    public static void findOccurance(String s) {
        HashMap<Character, Integer> hm = new HashMap<Character, Integer>();
        for (int index = 0; index < s.length(); index++) {
            char currentCharacter = s.charAt(index);

            hm.put(
                    currentCharacter,
                    hm.getOrDefault(currentCharacter, 0) + 1
            );
        }
        for (Map.Entry<Character, Integer> entry : hm.entrySet()) {
            char character = entry.getKey();
            int count = entry.getValue();

            System.out.println(character + " = " + count);
        }
    }
}

public class OccuranceOfEachCharacter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a string: ");
        String s = sc.nextLine();

        OccuranceOfEachCharacterLogic.findOccurance(s);
    }
}
