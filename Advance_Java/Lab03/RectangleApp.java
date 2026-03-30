import javax.swing.*;
import java.awt.*;

public class RectangleApp {
    public static void main(String[] args) {
        JFrame f = new JFrame("Rectangle");
        f.setLayout(new GridLayout(4, 2));

        JTextField l = new JTextField();
        JTextField w = new JTextField();
        JTextField result = new JTextField();

        JButton calc = new JButton("Calculate");

        f.add(new JLabel("Length"));
        f.add(l);
        f.add(new JLabel("Width"));
        f.add(w);
        f.add(calc);
        f.add(result);

        calc.addActionListener(e -> {
            int length = Integer.parseInt(l.getText());
            int width = Integer.parseInt(w.getText());

            int area = length * width;
            int perimeter = 2 * (length + width);

            result.setText("A=" + area + " P=" + perimeter);
        });

        f.setSize(300, 200);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setVisible(true);
    }
}