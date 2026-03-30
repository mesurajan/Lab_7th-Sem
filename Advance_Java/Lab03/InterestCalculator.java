import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class InterestCalculator {
    public static void main(String[] args) {
        JFrame f = new JFrame("Interest");
        f.setLayout(new FlowLayout());

        JTextField p = new JTextField(5);
        JTextField r = new JTextField(5);
        JTextField t = new JTextField(5);
        JTextField result = new JTextField(15);

        JButton calc = new JButton("Calculate");

        f.add(new JLabel("P"));
        f.add(p);
        f.add(new JLabel("R"));
        f.add(r);
        f.add(new JLabel("T"));
        f.add(t);
        f.add(calc);
        f.add(result);

        calc.addActionListener(e -> {
            double P = Double.parseDouble(p.getText());
            double R = Double.parseDouble(r.getText());
            double T = Double.parseDouble(t.getText());

            double SI = (P * R * T) / 100;
            double CI = P * Math.pow((1 + R / 100), T);

            result.setText("SI=" + SI + " | CI=" + CI);
        });

        f.setSize(350, 200);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setVisible(true);
    }
}