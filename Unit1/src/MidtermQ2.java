import java.util.zip.ZipError;

import javax.swing.JOptionPane;

import edu.fcps.karel2.Display;

public class MidtermQ2 {
    public static void main(String[] args) {
    String filename = JOptionPane.showInputDialog("What robot world?");
    Display.openDefaultWorld();
    Display.setSize(30, 23);
    Display.setSpeed(10);

    Zero zero= new Zero(1, 18);
    new E(2, 21).display();
    new E(8, 21).display();
    new C(14, 21).display();
    new S(20, 21).display();
    new Hyphen(8, 9).display();
    new Zero(14, 9).display();
    new Eight(20, 9).display();
}
}
