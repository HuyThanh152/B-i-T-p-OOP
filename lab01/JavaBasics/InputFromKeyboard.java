package JavaBasics;

import java.util.Scanner;
public class InputFromKeyboard {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("What is your name? ");
        String strName = scanner.nextLine();
        System.out.print("How old are you? ");
        int iAge = scanner.nextInt();
        System.out.print("How tall are you (m)? ");
        double dHeight = scanner.nextDouble();
        System.out.println("Mr/Mrs " + strName + ", " 
                            + iAge + " years old. Your height is " + dHeight + " m.");
    }

}
