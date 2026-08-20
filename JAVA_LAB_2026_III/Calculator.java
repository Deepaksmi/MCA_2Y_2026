import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class Calculator extends JFrame implements ActionListener {

    JTextField display;
    double num1, num2, result;
    char operator;

    Calculator() {

        setTitle("Calculator");
        setSize(350, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Display
        display = new JTextField();
        display.setFont(new Font("Arial", Font.BOLD, 25));
        display.setHorizontalAlignment(JTextField.RIGHT);
        display.setEditable(false);

        add(display, BorderLayout.NORTH);

        // Button panel
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(5, 4, 5, 5));

        String[] buttons = {
            "7", "8", "9", "/",
            "4", "5", "6", "*",
            "1", "2", "3", "-",
            "0", ".", "%", "+",
            "C", "=", "", ""
        };

        for (String text : buttons) {

            JButton button = new JButton(text);
            button.setFont(new Font("Arial", Font.BOLD, 20));

            if (!text.equals("")) {
                button.addActionListener(this);
            }

            panel.add(button);
        }

        add(panel, BorderLayout.CENTER);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {

        String value = e.getActionCommand();

        // Number and decimal point
        if (value.matches("[0-9.]")) {
            display.setText(display.getText() + value);
        }

        // Clear
        else if (value.equals("C")) {
            display.setText("");
            num1 = 0;
            num2 = 0;
            result = 0;
        }

        // Equal
        else if (value.equals("=")) {

            if (display.getText().isEmpty()) {
                return;
            }

            num2 = Double.parseDouble(display.getText());

            switch (operator) {

                case '+':
                    result = num1 + num2;
                    break;

                case '-':
                    result = num1 - num2;
                    break;

                case '*':
                    result = num1 * num2;
                    break;

                case '/':
                    result = num1 / num2;
                    break;

                case '%':
                    result = num1 % num2;
                    break;
            }

            display.setText(String.valueOf(result));
        }

        // Operators
        else {

            if (display.getText().isEmpty()) {
                return;
            }

            num1 = Double.parseDouble(display.getText());
            operator = value.charAt(0);
            display.setText("");
        }
    }

    public static void main(String[] args) {
        new Calculator();
    }
}