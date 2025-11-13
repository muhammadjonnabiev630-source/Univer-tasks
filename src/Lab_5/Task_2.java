package Lab_5;
import java.util.Random;
public class Task_2 {
    static void main() {
        class MinMaxArray {
            public static void main(String[] args) {
                int[] numbers = new int[10];
                Random rand = new Random();


                System.out.println("Array elements:");
                for (int i = 0; i < numbers.length; i++) {
                    numbers[i] = rand.nextInt(100) + 1;
                    System.out.print(numbers[i] + " ");
                }


                int min = numbers[0];
                int max = numbers[0];


                for (int i = 1; i < numbers.length; i++) {
                    if (numbers[i] < min) {
                        min = numbers[i];
                    }
                    if (numbers[i] > max) {
                        max = numbers[i];
                    }
                }


                System.out.println("\n\nSmallest element: " + min);
                System.out.println("Largest element: " + max);
            }
        }



    }
}
