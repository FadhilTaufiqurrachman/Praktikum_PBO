package Jobsheet11.Calculator;
import java.awt.EventQueue;

public class CalculatorMain {
    public static void main(String[] args) {
        EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Calculator();
            }
        });
    }
}