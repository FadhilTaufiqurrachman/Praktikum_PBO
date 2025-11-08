package Jobsheet11.PercobaanGUI2;
import javax.swing.SwingUtilities;

public class PercobaanGUI2 {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                new Swing2().setVisible(true);
            }
        });
    }
}