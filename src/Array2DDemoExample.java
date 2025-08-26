import java.util.Scanner;

public class Array2DDemoExample {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);


            System.out.print("Enter number of rows: ");
            int rows = sc.nextInt();
            System.out.print("Enter number of columns: ");
            int cols = sc.nextInt();


            int[][] a = new int[rows][cols];

            System.out.println("Enter the elements :");
            for (int i = 0; i < rows; i++) {
                for (int j = 0; j < cols; j++) {
                    System.out.print("Enter element [" + i + "][" + j + "]: ");
                    a[i][j] = sc.nextInt();
                }
            }

            System.out.println("The 2D array is:");
            for (int[] row : a) {
                for (int value : row) {
                    System.out.print(value + " ");
                }
                System.out.println();
            }

            sc.close();
        }
    }

