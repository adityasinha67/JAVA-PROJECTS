import java.util.*;

public class array2dhw {
    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter rows: ");
        int rows = sc.nextInt();

        System.out.print("Enter column: ");
        int column = sc.nextInt();

        int[][] hello = new int[rows][column];

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < column; j++) {
                hello[i][j] = sc.nextInt();
            }
        }

        int row_start = 0;
        int row_end = rows - 1;
        int column_start = 0;
        int column_end = column - 1;

        System.out.print("The spiral order matrix is: ");

        while (row_start <= row_end && column_start <= column_end) {

            
            for (int i = column_start; i <= column_end; i++) {
                System.out.print(hello[row_start][i] + " ");
            }
            row_start++;

            
            for (int i = row_start; i <= row_end; i++) {
                System.out.print(hello[i][column_end] + " ");
            }
            column_end--;

            
            if (row_start <= row_end) {
                for (int i = column_end; i >= column_start; i--) {
                    System.out.print(hello[row_end][i] + " ");
                }
                row_end--;
            }

            
            if (column_start <= column_end) {
                for (int i = row_end; i >= row_start; i--) {
                    System.out.print(hello[i][column_start] + " ");
                }
                column_start++;
            }
        }
    }
}
