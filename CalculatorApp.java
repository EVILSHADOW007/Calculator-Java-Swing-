import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * CalculatorApp is a basic GUI calculator implemented using Java Swing.
 * It supports addition, subtraction, multiplication, and division.
 */
public class CalculatorApp extends JFrame implements ActionListener {

    // Text field for display
    private final JTextField display;
    // Variables to store state
    private String currentInput = "";
    private double firstOperand = 0;
    private String operator = null;
    private boolean isNewNumber = true;

    // Button labels for the calculator grid
    private final String[] buttonLabels = {
        "7", "8", "9", "/",
        "4", "5", "6", "*",
        "1", "2", "3", "-",
        "C", "0", "=", "+"
    };

    /**
     * Constructor sets up the main frame and components.
     */
    public CalculatorApp() {
        setTitle("Simple Swing Calculator");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(300, 400); // Set a good default size
        setLayout(new BorderLayout());
        setResizable(false); // Make it look more like a dedicated calculator

        // 1. Display Panel (North)
        display = new JTextField("0");
        display.setFont(new Font("Arial", Font.BOLD, 30));
        display.setHorizontalAlignment(JTextField.RIGHT);
        display.setEditable(false);
        display.setBackground(Color.WHITE);
        display.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10)); // Padding
        add(display, BorderLayout.NORTH);

        // 2. Button Panel (Center)
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new GridLayout(4, 4, 10, 10)); // 4x4 grid with 10px gaps
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10)); // Padding

        // Create and add buttons
        for (String label : buttonLabels) {
            JButton button = new JButton(label);
            button.setFont(new Font("Arial", Font.BOLD, 20));
            button.addActionListener(this);
            customizeButton(button, label);
            buttonPanel.add(button);
        }

        add(buttonPanel, BorderLayout.CENTER);

        setLocationRelativeTo(null); // Center the frame on the screen
        setVisible(true);
    }

    /**
     * Customizes the look of specific buttons (operators and equals).
     * @param button The JButton to customize.
     * @param label The text label of the button.
     */
    private void customizeButton(JButton button, String label) {
        switch (label) {
            case "+":
            case "-":
            case "*":
            case "/":
                button.setBackground(new Color(255, 165, 0)); // Orange for operators
                button.setForeground(Color.WHITE);
                break;
            case "=":
                button.setBackground(new Color(0, 128, 0)); // Green for equals
                button.setForeground(Color.WHITE);
                break;
            case "C":
                button.setBackground(new Color(220, 20, 60)); // Crimson for Clear
                button.setForeground(Color.WHITE);
                break;
            default:
                button.setBackground(new Color(240, 240, 240)); // Light grey for numbers
                button.setForeground(Color.BLACK);
                break;
        }
        button.setFocusPainted(false); // Remove border around text on click
        button.setBorder(BorderFactory.createLineBorder(Color.GRAY, 1, true));
    }

    /**
     * Handles all button clicks.
     * @param e The action event triggered by the button click.
     */
    @Override
    public void actionPerformed(ActionEvent e) {
        String command = e.getActionCommand();

        if (command.matches("[0-9]")) {
            // Handle number input
            if (isNewNumber) {
                currentInput = command;
                isNewNumber = false;
            } else {
                currentInput += command;
            }
            display.setText(currentInput);

        } else if (command.matches("[+\\-*/]")) {
            // Handle operator input
            if (operator != null && !isNewNumber) {
                // If there's a previous operation pending, calculate it first
                calculate();
                firstOperand = Double.parseDouble(display.getText());
            } else if (!currentInput.isEmpty()) {
                firstOperand = Double.parseDouble(currentInput);
            }
            operator = command;
            isNewNumber = true; // Next input will start a new number

        } else if (command.equals("=")) {
            // Handle equals
            if (operator != null && !isNewNumber) {
                calculate();
                operator = null; // Reset the operator after calculation
                isNewNumber = true; // The result is a new number to start from
            }

        } else if (command.equals("C")) {
            // Handle clear
            currentInput = "0";
            firstOperand = 0;
            operator = null;
            isNewNumber = true;
            display.setText("0");
        }
    }

    /**
     * Performs the arithmetic operation based on the stored operator and operands.
     */
    private void calculate() {
        try {
            double secondOperand = Double.parseDouble(currentInput);
            double result = 0;

            switch (operator) {
                case "+":
                    result = firstOperand + secondOperand;
                    break;
                case "-":
                    result = firstOperand - secondOperand;
                    break;
                case "*":
                    result = firstOperand * secondOperand;
                    break;
                case "/":
                    if (secondOperand == 0) {
                        display.setText("Error: Div by 0");
                        resetCalculatorState();
                        return;
                    }
                    result = firstOperand / secondOperand;
                    break;
            }

            // Update display and state
            currentInput = String.valueOf(result);
            display.setText(currentInput);
            firstOperand = result; // The result becomes the first operand for the next calculation
            isNewNumber = true;

        } catch (NumberFormatException ex) {
            display.setText("Error");
            resetCalculatorState();
        }
    }

    /**
     * Resets all state variables after an error.
     */
    private void resetCalculatorState() {
        currentInput = "";
        firstOperand = 0;
        operator = null;
        isNewNumber = true;
    }

    /**
     * Main method to run the calculator application.
     */
    public static void main(String[] args) {
        // Run the GUI creation on the Event Dispatch Thread (EDT)
        SwingUtilities.invokeLater(CalculatorApp::new);
    }
}
