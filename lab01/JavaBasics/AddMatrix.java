package JavaBasics;
import java.util.Scanner;
public class AddMatrix {
    public static void main (String[] args){
        int m, n;
        System.out.println("Enter the number of rows and columns of the matrix: ");
        Scanner scanner = new Scanner(System.in);
        m = scanner.nextInt();
        n = scanner.nextInt();
        int[][] matrix1 = new int[m][n];
        int[][] matrix2 = new int[m][n];
        System.out.println("Enter the elements of the first matrix: ");
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                matrix1[i][j] = scanner.nextInt();      
    }
}
        System.out.println("Enter the elements of the second matrix: ");
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                matrix2[i][j] = scanner.nextInt(); 
            }
        } 
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                matrix1[i][j] += matrix2[i][j];
            }
        }
        System.out.println("The sum of the two matrices is: ");
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print(matrix1[i][j] + " ");  
            }
            System.out.println();
        }
}
}