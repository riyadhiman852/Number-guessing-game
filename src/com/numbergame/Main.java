package com.numbergame;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.GridLayout;
import java.util.Random;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            setSystemLookAndFeel();
            GuessTheNumberFrame frame = new GuessTheNumberFrame();
            frame.setVisible(true);
        });
    }

    private static void setSystemLookAndFeel() {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {
            // Fall back to default Swing look and feel when system look and feel is unavailable.
        }
    }

    private static class GuessTheNumberFrame extends JFrame {
        private static final int MIN_NUMBER = 1;
        private static final int MAX_NUMBER = 100;
        private static final int MAX_ATTEMPTS = 7;
        private static final int TOTAL_ROUNDS = 3;

        private final Random random;
        private final JLabel roundLabel;
        private final JLabel attemptsLabel;
        private final JLabel scoreLabel;
        private final JLabel instructionLabel;
        private final JLabel feedbackLabel;
        private final JTextField guessField;
        private final JButton guessButton;
        private final JButton restartButton;

        private int currentRound;
        private int attemptsUsed;
        private int score;
        private int roundsWon;
        private int targetNumber;

        private GuessTheNumberFrame() {
            random = new Random();

            setTitle("Guess The Number Game");
            setSize(520, 360);
            setLocationRelativeTo(null);
            setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            setLayout(new BorderLayout(12, 12));

            JLabel headingLabel = new JLabel("Guess The Number", SwingConstants.CENTER);
            headingLabel.setFont(new Font("Segoe UI", Font.BOLD, 24));
            headingLabel.setBorder(BorderFactory.createEmptyBorder(16, 10, 0, 10));
            add(headingLabel, BorderLayout.NORTH);

            JPanel contentPanel = new JPanel(new BorderLayout(12, 12));
            contentPanel.setBorder(BorderFactory.createEmptyBorder(0, 18, 18, 18));
            add(contentPanel, BorderLayout.CENTER);

            JPanel statusPanel = new JPanel(new GridLayout(3, 1, 6, 6));
            statusPanel.setBorder(BorderFactory.createTitledBorder("Game Status"));
            roundLabel = new JLabel();
            attemptsLabel = new JLabel();
            scoreLabel = new JLabel();
            statusPanel.add(roundLabel);
            statusPanel.add(attemptsLabel);
            statusPanel.add(scoreLabel);

            JPanel playPanel = new JPanel(new GridLayout(5, 1, 10, 10));
            playPanel.setBorder(BorderFactory.createTitledBorder("Make a Guess"));
            instructionLabel = new JLabel("Enter a number between 1 and 100");
            feedbackLabel = new JLabel(" ", SwingConstants.CENTER);
            feedbackLabel.setFont(new Font("Segoe UI", Font.BOLD, 15));
            feedbackLabel.setForeground(new Color(0, 102, 153));

            guessField = new JTextField();
            guessField.setHorizontalAlignment(SwingConstants.CENTER);
            guessField.setFont(new Font("Segoe UI", Font.PLAIN, 18));
            guessField.addActionListener(e -> handleGuess());

            guessButton = new JButton("Submit Guess");
            guessButton.addActionListener(e -> handleGuess());

            restartButton = new JButton("Restart Game");
            restartButton.addActionListener(e -> startNewGame());

            playPanel.add(instructionLabel);
            playPanel.add(guessField);
            playPanel.add(guessButton);
            playPanel.add(feedbackLabel);
            playPanel.add(restartButton);

            contentPanel.add(statusPanel, BorderLayout.NORTH);
            contentPanel.add(playPanel, BorderLayout.CENTER);

            showWelcomeDialog();
            startNewGame();
        }

        private void showWelcomeDialog() {
            String message = "Welcome to Guess The Number!\n\n"
                    + "Rules:\n"
                    + "- Guess a number between " + MIN_NUMBER + " and " + MAX_NUMBER + "\n"
                    + "- You get " + MAX_ATTEMPTS + " attempts in each round\n"
                    + "- There are " + TOTAL_ROUNDS + " rounds total\n"
                    + "- Faster correct guesses earn more points";

            JOptionPane.showMessageDialog(this, message, "Game Rules", JOptionPane.INFORMATION_MESSAGE);
        }

        private void startNewGame() {
            currentRound = 1;
            score = 0;
            roundsWon = 0;
            beginRound();
        }

        private void beginRound() {
            attemptsUsed = 0;
            targetNumber = random.nextInt(MAX_NUMBER - MIN_NUMBER + 1) + MIN_NUMBER;
            feedbackLabel.setText("Round " + currentRound + " started. Make your guess.");
            feedbackLabel.setForeground(new Color(0, 102, 153));
            guessField.setText("");
            guessField.setEnabled(true);
            guessButton.setEnabled(true);
            updateStatusLabels();
            guessField.requestFocusInWindow();
        }

        private void handleGuess() {
            String input = guessField.getText().trim();

            if (input.isEmpty()) {
                showError("Please enter a number.");
                return;
            }

            int guess;
            try {
                guess = Integer.parseInt(input);
            } catch (NumberFormatException exception) {
                showError("Please enter a valid whole number.");
                return;
            }

            if (guess < MIN_NUMBER || guess > MAX_NUMBER) {
                showError("Enter a number between " + MIN_NUMBER + " and " + MAX_NUMBER + ".");
                return;
            }

            attemptsUsed++;

            if (guess == targetNumber) {
                int roundPoints = calculatePoints(attemptsUsed);
                score += roundPoints;
                roundsWon++;
                feedbackLabel.setText("Correct! You earned " + roundPoints + " points.");
                feedbackLabel.setForeground(new Color(34, 139, 34));
                updateStatusLabels();
                moveToNextRound(true);
                return;
            }

            if (guess < targetNumber) {
                feedbackLabel.setText("Too low. Try a higher number.");
            } else {
                feedbackLabel.setText("Too high. Try a lower number.");
            }

            feedbackLabel.setForeground(new Color(178, 34, 34));
            updateStatusLabels();

            if (attemptsUsed >= MAX_ATTEMPTS) {
                moveToNextRound(false);
            } else {
                guessField.setText("");
                guessField.requestFocusInWindow();
            }
        }

        private void moveToNextRound(boolean guessedCorrectly) {
            String message;
            if (guessedCorrectly) {
                message = "You guessed the number in round " + currentRound + ".";
            } else {
                message = "No attempts left for round " + currentRound + ".\n"
                        + "The correct number was " + targetNumber + ".";
            }

            if (currentRound < TOTAL_ROUNDS) {
                JOptionPane.showMessageDialog(
                        this,
                        message + "\n\nGet ready for round " + (currentRound + 1) + ".",
                        "Round Complete",
                        JOptionPane.INFORMATION_MESSAGE);
                currentRound++;
                beginRound();
            } else {
                endGame(message);
            }
        }

        private void endGame(String roundMessage) {
            guessField.setEnabled(false);
            guessButton.setEnabled(false);
            updateStatusLabels();

            String finalMessage = roundMessage
                    + "\n\nGame finished!"
                    + "\nRounds won: " + roundsWon + "/" + TOTAL_ROUNDS
                    + "\nFinal score: " + score
                    + "\n\n" + getClosingRemark();

            JOptionPane.showMessageDialog(this, finalMessage, "Final Result", JOptionPane.INFORMATION_MESSAGE);
            feedbackLabel.setText("Game finished. Click Restart Game to play again.");
            feedbackLabel.setForeground(new Color(0, 102, 153));
        }

        private String getClosingRemark() {
            if (roundsWon == TOTAL_ROUNDS) {
                return "Excellent! You won every round.";
            }
            if (roundsWon > 0) {
                return "Well played! You guessed correctly in some rounds.";
            }
            return "Nice try! Restart and challenge the computer again.";
        }

        private int calculatePoints(int attemptNumber) {
            return (MAX_ATTEMPTS - attemptNumber + 1) * 10;
        }

        private void updateStatusLabels() {
            roundLabel.setText("Round: " + currentRound + " / " + TOTAL_ROUNDS);
            attemptsLabel.setText("Attempts left: " + (MAX_ATTEMPTS - attemptsUsed));
            scoreLabel.setText("Score: " + score);
        }

        private void showError(String message) {
            JOptionPane.showMessageDialog(this, message, "Invalid Input", JOptionPane.WARNING_MESSAGE);
            guessField.requestFocusInWindow();
        }
    }
}
