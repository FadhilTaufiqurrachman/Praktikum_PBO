package Jobsheet11.Calculator;
import javax.swing.*;
import java.awt.BorderLayout;
import java.awt.GridBagLayout;
import java.awt.GridBagConstraints;
import java.awt.Insets;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class Calculator extends JFrame implements ActionListener {
    private JTextField displayField;
    private String firstOperand = "";
    private String secondOperand = "";
    private String operator = "";

    public Calculator() {
        setTitle("Kalkulator");
        setSize(300, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        displayField = new JTextField();
        displayField.setEditable(false);
        displayField.setHorizontalAlignment(JTextField.RIGHT);
        add(displayField, BorderLayout.NORTH);

        JPanel buttonPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        
        gbc.fill = GridBagConstraints.BOTH;
        gbc.insets = new Insets(2, 2, 2, 2);
        gbc.weightx = 1.0;
        gbc.weighty = 1.0;

        String[][] buttonLayout = {
            {"7", "8", "9", "/"},
            {"4", "5", "6", "*"},
            {"1", "2", "3", "-"},
            {"C", "0", ".", "+"}
        };

        for (int y = 0; y < buttonLayout.length; y++) {
            for (int x = 0; x < buttonLayout[y].length; x++) {
                String text = buttonLayout[y][x];
                JButton button = new JButton(text);
                button.addActionListener(this);
                gbc.gridx = x;
                gbc.gridy = y;
                gbc.gridwidth = 1;
                buttonPanel.add(button, gbc);
            }
        }
        
        JButton equalsButton = new JButton("=");
        equalsButton.addActionListener(this);
        gbc.gridx = 0;
        gbc.gridy = 4;
        gbc.gridwidth = 4;
        buttonPanel.add(equalsButton, gbc);
        
        add(buttonPanel, BorderLayout.CENTER);
        
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String command = e.getActionCommand();

        try {
            if ("C".equals(command)) {
                firstOperand = "";
                secondOperand = "";
                operator = "";
                displayField.setText("");
            } else if ("=".equals(command)) {
                double num1 = Double.parseDouble(firstOperand);
                double num2 = Double.parseDouble(secondOperand);
                double result = 0;

                switch (operator) {
                    case "+": result = num1 + num2; break;
                    case "-": result = num1 - num2; break;
                    case "*": result = num1 * num2; break;
                    case "/": 
                        if (num2 == 0) {
                            displayField.setText("Error: Div by 0");
                            return;
                        }
                        result = num1 / num2; 
                        break;
                }
                
                displayField.setText(String.valueOf(result));
                firstOperand = String.valueOf(result);
                secondOperand = "";
                operator = "";

            } else if ("+".equals(command) || "-".equals(command) || "*".equals(command) || "/".equals(command)) {
                if (!firstOperand.isEmpty()) {
                    operator = command;
                    displayField.setText(firstOperand + " " + operator);
                }
            } else {
                if (operator.isEmpty()) {
                    firstOperand += command;
                    displayField.setText(firstOperand);
                } else {
                    secondOperand += command;
                    displayField.setText(secondOperand);
                }
            }
        } catch (Exception ex) {
            displayField.setText("Error");
            firstOperand = "";
            secondOperand = "";
            operator = "";
        }
    }
}