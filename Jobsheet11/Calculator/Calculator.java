package Jobsheet11.Calculator;

import javax.swing.*;
import java.awt.BorderLayout;
import java.awt.GridBagLayout;
import java.awt.GridBagConstraints;
import java.awt.Insets;
import java.awt.Font;
import java.awt.Color;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class Calculator extends JFrame implements ActionListener {
    private JTextField displayField;
    private JTextArea historyArea;
    private boolean isResultDisplayed = false;

    public Calculator() {
        setTitle("Kalkulator Scientific Ultimate");
        setSize(900, 550); 
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // --- 1. DISPLAY ---
        displayField = new JTextField();
        displayField.setEditable(false);
        displayField.setHorizontalAlignment(JTextField.RIGHT);
        displayField.setFont(new Font("Arial", Font.BOLD, 32));
        displayField.setBackground(Color.WHITE);
        displayField.setFocusable(true); 
        add(displayField, BorderLayout.NORTH);

        // --- KEYBOARD LISTENER ---
        displayField.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                char key = e.getKeyChar();
                int code = e.getKeyCode();
                
                if (Character.isDigit(key) || "+-*/^().%!".indexOf(key) != -1) {
                    processCommand(String.valueOf(key));
                } else if (code == KeyEvent.VK_ENTER) {
                    processCommand("=");
                } else if (code == KeyEvent.VK_BACK_SPACE) {
                    processCommand("<-");
                } else if (code == KeyEvent.VK_ESCAPE) {
                    processCommand("C");
                } 
                // Shortcut huruf
                else if (key == 's') processCommand("sin(");
                else if (key == 'c') processCommand("cos(");
                else if (key == 't') processCommand("tan(");
                else if (key == 'y') processCommand("y√"); // Shortcut untuk akar n
            }
        });

        // --- 2. TOMBOL ---
        JPanel buttonPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        
        gbc.fill = GridBagConstraints.BOTH;
        gbc.insets = new Insets(4, 4, 4, 4);
        gbc.weightx = 1.0;
        gbc.weighty = 1.0;

        // --- LAYOUT UPDATE ---
        // Menambahkan tombol "y√" (Akar Pangkat n) di baris ke-3
        String[][] buttonLayout = {
            {"sin", "cos", "tan", "C", "(", ")"},
            {"log", "ln", "!", "<-", "^", "√"},
            {"x²", "y√", "7", "8", "9", "/"}, // y√ menggantikan posisi 1/x
            {"e", "π", "4", "5", "6", "*"},
            {"abs", "mod", "1", "2", "3", "-"},
            {"+/-", "1/x", "0", ".", "=", "+"} // 1/x dipindah ke bawah (opsional)
        };

        for (int y = 0; y < buttonLayout.length; y++) {
            for (int x = 0; x < buttonLayout[y].length; x++) {
                String text = buttonLayout[y][x];
                JButton button = new JButton(text);
                button.setFont(new Font("Arial", Font.BOLD, 16));
                button.addActionListener(this);
                
                gbc.gridx = x;
                gbc.gridy = y;
                gbc.gridwidth = 1;

                // Pewarnaan
                if (text.equals("=")) {
                    button.setBackground(new Color(200, 230, 255)); 
                } else if ("0123456789.".contains(text) && text.length() == 1) {
                    button.setBackground(Color.WHITE); 
                } else if ("C <-".contains(text)) {
                    button.setBackground(new Color(255, 200, 200)); 
                } else if (text.equals("y√")) {
                    button.setBackground(new Color(255, 255, 200)); // Warna kuning muda agar menonjol
                } else {
                    button.setBackground(new Color(240, 240, 240)); 
                }

                buttonPanel.add(button, gbc);
            }
        }
        
        SwingUtilities.invokeLater(() -> displayField.requestFocusInWindow());
        add(buttonPanel, BorderLayout.CENTER);

        // --- 3. HISTORY ---
        historyArea = new JTextArea();
        historyArea.setEditable(false);
        historyArea.setFont(new Font("Monospaced", Font.PLAIN, 14));
        historyArea.setText("=== Riwayat ===\n");
        
        JScrollPane scrollPane = new JScrollPane(historyArea);
        scrollPane.setPreferredSize(new java.awt.Dimension(250, 0)); 
        scrollPane.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));
        
        add(scrollPane, BorderLayout.EAST);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        processCommand(e.getActionCommand());
        displayField.requestFocusInWindow();
    }

    private void processCommand(String command) {
        String currentText = displayField.getText();

        if (isResultDisplayed) {
            if (isNumeric(command) || command.matches("[a-zπe].*")) { 
                currentText = "";
                displayField.setText("");
            }
            isResultDisplayed = false;
        }

        switch (command) {
            case "C":
                displayField.setText("");
                break;
            case "<-":
                if (currentText.length() > 0) {
                    displayField.setText(currentText.substring(0, currentText.length() - 1));
                }
                break;
            case "=":
                try {
                    double result = eval(currentText);
                    String resultStr;
                    if (Math.abs(result - Math.round(result)) < 1e-9) {
                        resultStr = String.format("%d", Math.round(result));
                    } else {
                        resultStr = String.valueOf(result);
                    }
                    displayField.setText(resultStr);
                    historyArea.append(currentText + " =\n" + resultStr + "\n----------------\n");
                    isResultDisplayed = true;
                } catch (Exception ex) {
                    displayField.setText("Error");
                    isResultDisplayed = true;
                }
                break;
            
            case "sin": case "cos": case "tan": 
            case "log": case "ln": case "abs":
                displayField.setText(currentText + command + "(");
                break;
            
            case "x²":
                displayField.setText(currentText + "^2");
                break;
            case "1/x":
                displayField.setText(currentText + "^(-1)");
                break;
            case "y√": // Tombol Akar Pangkat n
                displayField.setText(currentText + "y√");
                break;
            case "mod":
                displayField.setText(currentText + "%");
                break;
            case "+/-":
                 if (currentText.isEmpty()) displayField.setText("-");
                 else displayField.setText(currentText + "-");
                 break;
                 
            default:
                if (isOperator(command) && !currentText.isEmpty() && isOperator(String.valueOf(currentText.charAt(currentText.length()-1)))) {
                     displayField.setText(currentText.substring(0, currentText.length()-1) + command);
                } else {
                     displayField.setText(currentText + command);
                }
                break;
        }
    }

    private boolean isNumeric(String str) { return str.matches("\\d"); }
    private boolean isOperator(String str) { return "+-*/^%".contains(str); }

    // --- PARSER MATEMATIKA ---
    public static double eval(final String str) {
        return new Object() {
            int pos = -1, ch;

            void nextChar() { ch = (++pos < str.length()) ? str.charAt(pos) : -1; }

            boolean eat(int charToEat) {
                while (ch == ' ') nextChar();
                if (ch == charToEat) { nextChar(); return true; }
                return false;
            }

            double parse() {
                nextChar();
                double x = parseExpression();
                if (pos < str.length()) throw new RuntimeException("Unexpected: " + (char)ch);
                return x;
            }

            double parseExpression() {
                double x = parseTerm();
                for (;;) {
                    if      (eat('+')) x += parseTerm();
                    else if (eat('-')) x -= parseTerm();
                    else return x;
                }
            }

            double parseTerm() {
                double x = parseFactor();
                for (;;) {
                    if      (eat('*')) x *= parseFactor();
                    else if (eat('/')) x /= parseFactor();
                    else if (eat('%')) x %= parseFactor();
                    else return x;
                }
            }

            double parseFactor() {
                if (eat('+')) return parseFactor();
                if (eat('-')) return -parseFactor();

                double x;
                int startPos = this.pos;
                
                if (eat('(')) {
                    x = parseExpression();
                    eat(')');
                } else if ((ch >= '0' && ch <= '9') || ch == '.') {
                    while ((ch >= '0' && ch <= '9') || ch == '.') nextChar();
                    x = Double.parseDouble(str.substring(startPos, this.pos));
                } else if (ch >= 'a' && ch <= 'z') { 
                    while (ch >= 'a' && ch <= 'z') nextChar();
                    String func = str.substring(startPos, this.pos);
                    
                    // Deteksi operator khusus y√ (Akar Pangkat n)
                    // Jika parser menemukan huruf 'y' diikuti simbol '√', ini adalah operator binary
                    if (func.equals("y")) {
                        if (eat('√')) {
                            // Ini akan ditangani di bagian bawah (setelah parsing angka kiri)
                            // Kita kembalikan x sebagai NaN atau penanda, tapi karena struktur recursive descent,
                            // logika binary operator harusnya di parent. 
                            // TAPI: Karena y√ menempel pada angka sebelumnya (misal 27y√3),
                            // Sebenarnya 'y' terbaca sebagai awal fungsi, padahal itu suffix.
                            
                            // KOREKSI: Recursive parser standar membaca Angka dulu, baru Operator.
                            // Jadi "27y√3": 27 dibaca parseFactor sebelumnya. Loop operator di parseFactor akan menangkapnya?
                            // Tidak, operator ada di parseExpression/Term. Tapi Pangkat (^) prioritasnya tinggi (di parseFactor).
                            // Kita harus mundur.
                            
                            // Mari kita anggap 'y' bukan fungsi jika berada di tengah.
                            // Strategi: Kembalikan posisi jika ternyata ini operator, bukan fungsi.
                            pos = startPos;
                            ch = str.charAt(pos); // Reset char
                            // Biarkan loop di bawah menangani operator pangkat/akar
                            // Kita throw exception sementara jika ini benar-benar fungsi tak dikenal
                            // TAPI untuk kasus ini, loop "eat('^')" di bawah adalah tempat yang tepat.
                            throw new RuntimeException("Syntax Error near 'y'");
                        }
                    }
                    
                    if (func.equals("e")) x = Math.E;
                    else if (func.equals("pi")) x = Math.PI;
                    else {
                        x = parseFactor();
                        if (func.equals("sin")) x = Math.sin(Math.toRadians(x));
                        else if (func.equals("cos")) x = Math.cos(Math.toRadians(x));
                        else if (func.equals("tan")) x = Math.tan(Math.toRadians(x));
                        else if (func.equals("log")) x = Math.log10(x);
                        else if (func.equals("ln")) x = Math.log(x);
                        else if (func.equals("sqrt") || func.equals("√")) x = Math.sqrt(x);
                        else if (func.equals("abs")) x = Math.abs(x);
                        else throw new RuntimeException("Unknown function: " + func);
                    }
                } else if (ch == 'π' || ch == '√') { 
                     char symbol = (char)ch;
                     nextChar();
                     if (symbol == 'π') x = Math.PI;
                     else x = Math.sqrt(parseFactor());
                } else {
                    throw new RuntimeException("Unexpected: " + (char)ch);
                }

                // --- MENANGANI OPERATOR PANGKAT (^) DAN AKAR PANGKAT N (y√) ---
                // Prioritasnya setara
                
                if (eat('^')) {
                    x = Math.pow(x, parseFactor());
                }
                
                // Deteksi simbol 'y' lalu '√' sebagai operator
                if (eat('y')) {
                    if (eat('√')) {
                        // Rumus Akar Pangkat n: x^(1/y)
                        x = Math.pow(x, 1.0 / parseFactor());
                    } else {
                         // Jika cuma 'y' tanpa akar, error
                         throw new RuntimeException("Expected √ after y");
                    }
                }
                
                if (eat('!')) {
                    long fact = 1;
                    for (int i = 1; i <= (long)x; i++) fact *= i;
                    x = (double) fact;
                }

                return x;
            }
        }.parse();
    }
}