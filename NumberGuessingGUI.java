import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Random;

public class NumberGuessingGUI extends JFrame {
    private int randomNumber;
    private int attempts;
    private JTextField guessField;
    private JLabel messageLabel;
    private JButton guessButton, resetButton;

    public NumberGuessingGUI() {
        setTitle("Number Guessing Game 🎯");
        setSize(400, 250);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // Center window
        setLayout(new GridLayout(4, 1, 10, 10));

        // Random number and attempt counter
        Random random = new Random();
        randomNumber = random.nextInt(100) + 1;
        attempts = 0;

        // Components
        JLabel titleLabel = new JLabel("Guess a number between 1 and 100", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 16));

        guessField = new JTextField();
        guessButton = new JButton("Submit Guess");
        resetButton = new JButton("Play Again");
        messageLabel = new JLabel("Start guessing!", SwingConstants.CENTER);

        // Disable reset initially
        resetButton.setEnabled(false);

        // Add components to frame
        add(titleLabel);
        add(guessField);
        add(guessButton);
        add(messageLabel);
        add(resetButton);

        // Button listeners
        guessButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    int guess = Integer.parseInt(guessField.getText());
                    attempts++;
                    if (guess < 1 || guess > 100) {
                        messageLabel.setText("Enter a number between 1–100!");
                    } else if (guess > randomNumber) {
                        messageLabel.setText("Too high! Try again.");
                    } else if (guess < randomNumber) {
                        messageLabel.setText("Too low! Try again.");
                    } else {
                        messageLabel.setText("🎉 Correct! You guessed it in " + attempts + " tries!");
                        guessButton.setEnabled(false);
                        resetButton.setEnabled(true);
                    }
                    guessField.setText("");
                } catch (NumberFormatException ex) {
                    messageLabel.setText("Please enter a valid number!");
                }
            }
        });

        resetButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                randomNumber = new Random().nextInt(100) + 1;
                attempts = 0;
                messageLabel.setText("New game started!");
                guessButton.setEnabled(true);
                resetButton.setEnabled(false);
                guessField.setText("");
            }
        });
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                new NumberGuessingGUI().setVisible(true);
            }
        });
    }
}

