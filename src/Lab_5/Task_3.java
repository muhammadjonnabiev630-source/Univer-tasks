package Lab_5;

public class Task_3 {
    public class DiagonalMatrix {
        public static void main(String[] args) {
            int[][] matrix = new int[10][10];
            int sum = 0;


            for (int i = 0; i < 10; i++) {
                for (int j = 0; j < 10; j++) {
                    if (i == j) {
                        matrix[i][j] = i;
                    } else {
                        matrix[i][j] = 0;
                    }
                }
            }


            System.out.println("Matrix:");
            for (int i = 0; i < 10; i++) {
                for (int j = 0; j < 10; j++) {
                    System.out.print(matrix[i][j] + " ");
                }
                System.out.println();
            }


            for (int i = 0; i < 10; i++) {
                sum += matrix[i][i];
            }

            System.out.println("\nSum of diagonal elements: " + sum);
        }
    }

}
