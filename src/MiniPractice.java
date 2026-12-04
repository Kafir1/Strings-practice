import java.util.Scanner;

public class MiniPractice {
    public static void main(String[] args) {
        Scanner inp = new Scanner(System.in);
        //Task 7
        System.out.println();
        System.out.print("Your word: ");
        String vowelW = inp.next();
        vowelW = vowelW.toLowerCase();
        int vowCount = 0;
        for (int i = 0; i < vowelW.length(); i++){
            char check = vowelW.toLowerCase().charAt(i);
            if (check == 'a' || check == 'i' || check == 'e' || check == 'u' || check == 'o' || check == 'y')
                vowCount++;
        }
        System.out.println("Vowels count: " + vowCount);

        //Task 8
        System.out.println();
        System.out.print("Your text: ");
        String textD = inp.nextLine();
        int count = 0;
        String nums = "0123456789";
        for (int i = 0; i <= 9; i++){
            for (int j = 0; j < textD.length(); j++){
                if (textD.charAt(j) == nums.charAt(i))
                    count++;
            }
        }
        System.out.println(count);

        //Task 9
        System.out.println();
        String origin = "Some random text";
        System.out.println("Original: " + origin);
        String reverse = "";
        for (int i = origin.length()-1; i >= 0; i--)
            reverse += origin.charAt(i);
        System.out.println("Reversed: " + reverse);

        //Task 10
        System.out.println();
        System.out.print("Enter any word: ");
        String pal = inp.next();
        String palRev = "";
        for (int i = pal.length()-1; i >= 0; i--)
            palRev += pal.charAt(i);
        if (palRev.equalsIgnoreCase(pal))
            System.out.println("Word is palindrome.");
        else {
            System.out.println("Word is NOT palindrome.");
        }

        //Task 11
        System.out.println();
        System.out.println("Enter text: ");
        String words = inp.nextLine();
        int wordCount = 0;
        if (words.length() > 0){
            words = words.trim();
            wordCount += 1;
            for (int i = 0; i < words.length(); i++){
                if (words.charAt(i) == ' ' && words.charAt(i+1) != ' ')
                    wordCount++;

            }
            System.out.println("Count: " + wordCount);
        }
        else {
            System.out.println("Zero words.");
        }

        //Task 12
        System.out.println();
        System.out.print("Enter word: ");
        String freq = inp.next();
        freq = freq.toLowerCase();
        double most = 0;
        double times = 0;
        char mostChar = ' ';
        for (int i = 0; i < freq.length(); i++) {
            times = 0;
            for (int j = 0; j < freq.length(); j++){
                if (freq.charAt(j) == freq.charAt(i))
                    times++;
            }
            if (times > most) {
                most = times;
                mostChar = freq.charAt(i);
            }
        }
        System.out.println("Most frequent character: " + mostChar);
    }

}
