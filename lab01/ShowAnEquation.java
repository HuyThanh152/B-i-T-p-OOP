
import javax.swing.JOptionPane;
import java.lang.Math;
import java.lang.System;

public class ShowAnEquation {
     public void firstDegree (double a, double b) {
        if (a == 0){
            if (b == 0){
                JOptionPane.showMessageDialog(null, "Phuong trinh co vo so nghiem");
            }
            else {
                JOptionPane.showMessageDialog(null, "Phuong trinh vo nghiem");
            }
            System.exit(0);
        }
       else{
         JOptionPane.showMessageDialog(null, "Phuong trinh co nghiem duy nhat: " + (-b / a));
       }
}

    public void secondDegree (double a, double b, double c) {
        double delta = b * b - 4 * a * c;
        if (delta < 0){
            JOptionPane.showMessageDialog(null, "Phuong trinh vo nghiem");
            System.exit(0);
        }
        else if (delta == 0){
            double x = -b / (2 * a);
            JOptionPane.showMessageDialog(null, "Phuong trinh co nghiem kep: " + x);
        }
        else {
            double x1 = (-b + Math.sqrt(delta)) / (2 * a);
            double x2 = (-b - Math.sqrt(delta)) / (2 * a);
            JOptionPane.showMessageDialog(null, "Phuong trinh co hai nghiem phan biet: " + x1 + " va " + x2);
            System.exit(0);
        }
       
    }

    public void linearSystem (double a1, double b1, double c1, double a2, double b2, double c2) {
        double D = a1 * b2 - a2 * b1;
        double Dx = c1 * b2 - c2 * b1;
        double Dy = a1 * c2 - a2 * c1;
        if (D == 0){
            if (Dx == 0 && Dy == 0){
                JOptionPane.showMessageDialog(null, "He phuong trinh co vo so nghiem");
            }
            else {
                JOptionPane.showMessageDialog(null, "He phuong trinh vo nghiem");
            }
            System.exit(0);
        }
        else {
            double x = Dx / D;
            double y = Dy / D;
            JOptionPane.showMessageDialog(null, "He phuong trinh co nghiem duy nhat: x = " + x + ", y = " + y);
        }
    } 
    public static void main (String[] args){
        String command = JOptionPane.showInputDialog(null, "Nhap 1 de giai phuong trinh bac nhat, 2 de giai phuong trinh bac hai, 3 de giai he phuong trinh bac nhat", JOptionPane.INFORMATION_MESSAGE);
        if (command.equals("1")){
            ShowAnEquation equation = new ShowAnEquation();
            String strA, strB;
            strA = JOptionPane.showInputDialog(null, "Nhap he so a: ", JOptionPane.INFORMATION_MESSAGE);
            strB = JOptionPane.showInputDialog(null, "Nhap he so b: ", JOptionPane.INFORMATION_MESSAGE);

            double a = Double.parseDouble(strA);
            double b = Double.parseDouble(strB);

            equation.firstDegree(a, b);

        }
        else if (command.equals("2")){
             ShowAnEquation equation = new ShowAnEquation();
        String strA, strB, strC;
        strA = JOptionPane.showInputDialog(null, "Nhap he so a: ", JOptionPane.INFORMATION_MESSAGE);
        strB = JOptionPane.showInputDialog(null, "Nhap he so b: ", JOptionPane.INFORMATION_MESSAGE);
        strC = JOptionPane.showInputDialog(null, "Nhap he so c: ", JOptionPane.INFORMATION_MESSAGE);

        double a = Double.parseDouble(strA);
        double b = Double.parseDouble(strB);
        double c = Double.parseDouble(strC);

        if (a == 0){
            equation.firstDegree(b, c);
        }
        else {
            equation.secondDegree(a, b, c);
        }
        }
        else if (command.equals("3")){
            ShowAnEquation equation = new ShowAnEquation();
            String strA1, strB1, strC1, strA2, strB2, strC2;
            strA1 = JOptionPane.showInputDialog(null, "Nhap he so a1: ", JOptionPane.INFORMATION_MESSAGE);
            strB1 = JOptionPane.showInputDialog(null, "Nhap he so b1: ", JOptionPane.INFORMATION_MESSAGE);
            strC1 = JOptionPane.showInputDialog(null, "Nhap he so c1: ", JOptionPane.INFORMATION_MESSAGE);
            strA2 = JOptionPane.showInputDialog(null, "Nhap he so a2: ", JOptionPane.INFORMATION_MESSAGE);
            strB2 = JOptionPane.showInputDialog(null, "Nhap he so b2: ", JOptionPane.INFORMATION_MESSAGE);
            strC2 = JOptionPane.showInputDialog(null, "Nhap he so c2: ", JOptionPane.INFORMATION_MESSAGE);

            double a1 = Double.parseDouble(strA1);
            double b1 = Double.parseDouble(strB1);
            double c1 = Double.parseDouble(strC1);
            double a2 = Double.parseDouble(strA2);
            double b2 = Double.parseDouble(strB2);
            double c2 = Double.parseDouble(strC2);

            equation.linearSystem(a1, b1, c1, a2, b2, c2);
        }
        else {
            JOptionPane.showMessageDialog(null, "Khong hop le");
            System.exit(0);
        }
       

    }
}
