import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class Calculator extends JFrame {

    JTextField display;
    ArrayList<String> history = new ArrayList<>();

    double firstNumber = 0;
    String operator = "";
    boolean newInput = true;


    public Calculator() {

        setTitle("Advanced Calculator");
        setSize(400, 550);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        setLayout(new BorderLayout(10, 10));

        // Display
        display = new JTextField("0");
        display.setFont(new Font("Arial", Font.BOLD, 30));
        display.setHorizontalAlignment(JTextField.RIGHT);
        display.setEditable(false);

        add(display, BorderLayout.NORTH);

        // Buttons
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(6, 4, 5, 5));

        String[] buttons = {
                "C", "DEL", "%", "/",
                "7", "8", "9", "*",
                "4", "5", "6", "-",
                "1", "2", "3", "+",
                "+/-", "0", ".", "=",
                "x²", "√", "History", "Exit"
        };

        // Create buttons
        for (String text : buttons) {

            JButton button = new JButton(text);
            button.setFont(new Font("Arial", Font.BOLD, 18));

            button.addActionListener(e -> buttonAction(text));

            panel.add(button);
        }

        add(panel, BorderLayout.CENTER);

        setVisible(true);
    }

    // Button actions
    public void buttonAction(String value) {

        if (value.matches("[0-9]")) {

            enterNumber(value);

        } else if (value.equals(".")) {

            enterDecimal();

        } else if (value.equals("C")) {

            clear();

        } else if (value.equals("DEL")) {

            delete();

        } else if (value.equals("+/-")) {

            changeSign();

        } else if (value.equals("%")) {

            percentage();

        } else if (value.equals("x²")) {

            square();

        } else if (value.equals("√")) {

            squareRoot();

        } else if (value.equals("History")) {

            showHistory();

        } else if (value.equals("Exit")) {

            System.exit(0);

        } else if (value.equals("=")) {

            calculate();

        } else {

            setOperator(value);
        }
    }

    // Enter numbers
    public void enterNumber(String number) {

        if (newInput || display.getText().equals("0")) {

            display.setText(number);
            newInput = false;

        } else {

            display.setText(display.getText() + number);
        }
    }

    // Decimal point
    public void enterDecimal() {

        if (newInput) {

            display.setText("0.");
            newInput = false;

        } else if (!display.getText().contains(".")) {

            display.setText(display.getText() + ".");
        }
    }

    // Select operator
    public void setOperator(String selectedOperator) {

        if (!operator.isEmpty() && !newInput) {
            calculate();
        }

        firstNumber = getNumber();

        operator = selectedOperator;

        newInput = true;
    }

    // Calculate result
    public void calculate() {

        if (operator.isEmpty() || newInput) {
            return;
        }

        double secondNumber = getNumber();
        double result = 0;

        switch (operator) {

            case "+":
                result = firstNumber + secondNumber;
                break;

            case "-":
                result = firstNumber - secondNumber;
                break;

            case "*":
                result = firstNumber * secondNumber;
                break;

            case "/":

                if (secondNumber == 0) {

                    showError("Cannot divide by zero!");
                    return;
                }

                result = firstNumber / secondNumber;
                break;
        }

        // Save calculation
        String record = firstNumber + " " + operator
                + " " + secondNumber + " = " + result;

        history.add(record);

        display.setText(formatNumber(result));

        operator = "";
        newInput = true;
    }

    // Get number from display
    public double getNumber() {

        return Double.parseDouble(display.getText());
    }

    // Percentage
    public void percentage() {

        double number = getNumber();

        display.setText(formatNumber(number / 100));

        newInput = true;
    }

    // Square
    public void square() {

        double number = getNumber();

        display.setText(formatNumber(number * number));

        newInput = true;
    }

    // Square root
    public void squareRoot() {

        double number = getNumber();

        if (number < 0) {

            showError("Cannot calculate square root of a negative number!");
            return;
        }

        display.setText(formatNumber(Math.sqrt(number)));

        newInput = true;
    }

    // Change positive and negative
    public void changeSign() {

        double number = getNumber();

        display.setText(formatNumber(number * -1));
    }

    // Delete last digit
    public void delete() {

        if (newInput) {
            return;
        }

        String number = display.getText();

        if (number.length() > 1) {

            display.setText(
                    number.substring(0, number.length() - 1)
            );

        } else {

            display.setText("0");
        }
    }

    // Clear calculator
    public void clear() {

        display.setText("0");

        firstNumber = 0;
        operator = "";

        newInput = true;
    }

    // Format result
    public String formatNumber(double number) {

        if (number == (long) number) {

            return String.valueOf((long) number);
        }

        return String.valueOf(number);
    }

    // Show error message
    public void showError(String message) {

        JOptionPane.showMessageDialog(
                this,
                message,
                "Error",
                JOptionPane.ERROR_MESSAGE
        );

        clear();
    }

    // Show calculation history
    public void showHistory() {

        if (history.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "No calculation history available."
            );

            return;
        }

        String result = "";

        for (String item : history) {

            result += item + "\n";
        }

        JOptionPane.showMessageDialog(
                this,
                result,
                "Calculation History",
                JOptionPane.INFORMATION_MESSAGE
        );
    }

    // Main method
    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            Calculator calculator = new Calculator();

        });
    }
}
