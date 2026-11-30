import javax.swing.JOptionPane;

public class Calculater {
 public static void main(String[] args) {
    String strNum1, strNum2;
    strNum1 = JOptionPane.showInputDialog("Nhap so dau tien: ");
    strNum2 = JOptionPane.showInputDialog("Nhap so thu hai: ");

    double num1  = Double.parseDouble(strNum1);
    double num2  = Double.parseDouble(strNum2);
    double sum = num1 + num2;
    double sub = num1 - num2;
    double mul = num1 * num2;
    double div = num1 / num2;

    JOptionPane.showMessageDialog (null, "Tong: " + sum + 
                                    "\nHieu: " + sub + 
                                    "\nTich: " + mul + 
                                    "\nThuong: " + div);
     System.exit(0);
 }   
}
