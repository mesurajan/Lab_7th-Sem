import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class StringOperationsGUI {
    public static void main(String[] args) {
        JFrame frame = new JFrame("String Operations");
        frame.setSize(400, 300);
        frame.setLayout(new FlowLayout());

        JLabel label = new JLabel("Input any String:");
        JTextField textField = new JTextField(20);

        JButton palindromeBtn = new JButton("Check Palindrome");
        JButton reverseBtn = new JButton("Reverse");
        JButton vowelBtn = new JButton("Find Vowels");

        JLabel resultLabel = new JLabel("Result:");

        frame.add(label);
        frame.add(textField);
        frame.add(palindromeBtn);
        frame.add(reverseBtn);
        frame.add(vowelBtn);
        frame.add(resultLabel);

        // Palindrome
        palindromeBtn.addActionListener(e -> {
            String str = textField.getText();
            String rev = new StringBuilder(str).reverse().toString();
            if (str.equalsIgnoreCase(rev)) {
                resultLabel.setText("Result: Palindrome");
            } else {
                resultLabel.setText("Result: Not Palindrome");
            }
        });

        // Reverse
        reverseBtn.addActionListener(e -> {
            String str = textField.getText();
            String rev = new StringBuilder(str).reverse().toString();
            resultLabel.setText("Reverse: " + rev);
        });

        // Vowels
        vowelBtn.addActionListener(e -> {
            String str = textField.getText().toLowerCase();
            String vowels = "";
            for (char c : str.toCharArray()) {
                if ("aeiou".indexOf(c) != -1) {
                    vowels += c + " ";
                }
            }
            resultLabel.setText("Vowels: " + vowels);
        });

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}