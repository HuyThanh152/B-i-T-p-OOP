package JavaBasics;

import java.util.Scanner;

public class DisplayTriangle {
    public static void main(String[] args) {
        System.out.println("Nhap chieu cao cua tam giac: ");
       Scanner scanner = new Scanner(System.in);
        int height = scanner.nextInt();
        for (int i = 1; i <= height; i++) {
            for (int j = 1; j <= height - i; j++) {
                System.out.print(" ");
            }
            for (int k = 1; k <= 2 * i - 1; k++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}