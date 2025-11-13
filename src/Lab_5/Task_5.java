package Lab_5;


import java.util.Scanner;
public class Task_5 {


    public class PalindromeCheck {
        public static void main(String[] args) {
            Scanner input = new Scanner(System.in);


            System.out.print("Enter a word: ");
            String word = input.nextLine();


            word = word.toLowerCase();


            String reversed = "";
            for (int i = word.length() - 1; i >= 0; i--) {
                reversed += word.charAt(i);
            }


            if (word.equals(reversed)) {
                System.out.println("The word \"" + word + "\" is a palindrome.");
            } else {
                System.out.println("The word \"" + word + "\" is NOT a palindrome.");
            }

            input.close();
        }
    }

}
