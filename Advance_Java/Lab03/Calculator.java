import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Calculator {
    public static void main(String[] args) {
        JFrame f = new JFrame("Calculator");
        f.setLayout(new GridLayout(4, 2, 5, 5)); // 4 rows, 2 columns, 5px gaps

        // Input fields
        JTextField t1 = new JTextField();
        JTextField t2 = new JTextField();
        JTextField result = new JTextField();
        result.setEditable(false); // result should not be editable

        // Buttons
        JButton add = new JButton("Add");
        JButton sub = new JButton("Subtract");

        // Add labels and fields
        f.add(new JLabel("Number 1:"));
        f.add(t1);
        f.add(new JLabel("Number 2:"));
        f.add(t2);

        // Add buttons
        f.add(add);
        f.add(sub);

        // Add result
        f.add(new JLabel("Result:"));
        f.add(result);

        // Action listeners
        add.addActionListener(e -> {
            try {
                double a = Double.parseDouble(t1.getText());
                double b = Double.parseDouble(t2.getText());
                result.setText(String.valueOf(a + b));
            } catch (Exception ex) {
                result.setText("Invalid Input");
            }
        });

        sub.addActionListener(e -> {
            try {
                double a = Double.parseDouble(t1.getText());
                double b = Double.parseDouble(t2.getText());
                result.setText(String.valueOf(a - b));
            } catch (Exception ex) {
                result.setText("Invalid Input");
            }
        });

        // Frame settings
        f.setSize(300, 200);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setVisible(true);
    }
}