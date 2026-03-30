import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class PopupMenuExample {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Popup Menu");
        JTextArea textArea = new JTextArea();

        JPopupMenu popup = new JPopupMenu();

        JMenuItem red = new JMenuItem("Red");
        JMenuItem green = new JMenuItem("Green");
        JMenuItem blue = new JMenuItem("Blue");

        popup.add(red);
        popup.add(green);
        popup.add(blue);

        red.addActionListener(e -> textArea.setBackground(Color.RED));
        green.addActionListener(e -> textArea.setBackground(Color.GREEN));
        blue.addActionListener(e -> textArea.setBackground(Color.BLUE));

        textArea.setComponentPopupMenu(popup);

        frame.add(textArea);
        frame.setSize(400, 300);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}