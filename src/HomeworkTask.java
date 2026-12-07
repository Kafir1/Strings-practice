import java.util.Scanner;

public class HomeworkTask {
    public static void main(String[] args){
        Scanner inp = new Scanner(System.in);


        //Task 1
        int check = 0;
        String pass = "";
        while (check == 0) {
            System.out.print("Enter password: ");
            pass = inp.next();
            if (pass.length() >= 8 && !pass.equals(pass.toLowerCase()) && !pass.equals(pass.toUpperCase())) {
                String nums = "0123456789";
                int count = 0;
                for (int i = 0; i <= 9; i++) {
                    for (int j = 0; j < pass.length(); j++) {
                        if (pass.charAt(j) == nums.charAt(i))
                            count++;
                    }
                }
                if (count > 0) {
                    System.out.println("Succeed!");
                    check++;
                } else {
                    System.out.println("Password should contain at least 8 characters, uppercase, lowercase and digits.");
                    System.out.println();
                }
            }
            else {
                System.out.println("Password should contain at least 8 characters, uppercase, lowercase and digits.");
                System.out.println();
            }
        }


        //Task2
        System.out.println();
        String shift = "JAVA";
        System.out.println("Original: " + shift);
        String rep = "";
        for (int i = 0; i < shift.length(); i++){
            if (shift.charAt(i) != 'Z')
                rep += (char) (shift.charAt(i) + 1);
            else {
                rep += 'A';
            }
        }
        System.out.println("Shifted: " + rep);

        //Task 3
        System.out.println();
        System.out.print("Enter word: ");
        String freq = inp.next();
        freq = freq.toLowerCase();
        int times = 0;
        char mostChar = ' ';
        for (int i = 0; i < freq.length(); i++) {
            times = 0;
            for (int j = 0; j < freq.length(); j++){
                if (freq.charAt(j) == freq.charAt(i) && j >= i)
                    times++;
                else if (freq.charAt(j) == freq.charAt(i) && j < i) {
                    break;
                }

            }
            if (times != 0)
                System.out.print(freq.charAt(i) + ":" + times + " ");
        }
    }
}
