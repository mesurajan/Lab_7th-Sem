import javax.swing.*;
import java.awt.*;

public class LayoutDemo {

    public static void main(String[] args) {
        JFrame frame = new JFrame("Swing Layout Managers Demo");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(800, 600);
        frame.setLayout(new GridLayout(2, 2, 10, 10)); // 2x2 grid to show all layouts

        // -------- Flow Layout Panel --------
        JPanel flowPanel = new JPanel();
        flowPanel.setBorder(BorderFactory.createTitledBorder("Flow Layout"));
        flowPanel.setLayout(new FlowLayout());
        flowPanel.add(new JButton("Button 1"));
        flowPanel.add(new JButton("Button 2"));
        flowPanel.add(new JButton("Button 3"));

        // -------- Border Layout Panel --------
        JPanel borderPanel = new JPanel();
        borderPanel.setBorder(BorderFactory.createTitledBorder("Border Layout"));
        borderPanel.setLayout(new BorderLayout());
        borderPanel.add(new JButton("North"), BorderLayout.NORTH);
        borderPanel.add(new JButton("South"), BorderLayout.SOUTH);
        borderPanel.add(new JButton("East"), BorderLayout.EAST);
        borderPanel.add(new JButton("West"), BorderLayout.WEST);
        borderPanel.add(new JButton("Center"), BorderLayout.CENTER);

        // -------- Grid Layout Panel --------
        JPanel gridPanel = new JPanel();
        gridPanel.setBorder(BorderFactory.createTitledBorder("Grid Layout"));
        gridPanel.setLayout(new GridLayout(2, 3, 5, 5)); // 2 rows, 3 columns, gaps
        for (int i = 1; i <= 6; i++) {
            gridPanel.add(new JButton("Btn " + i));
        }

        // -------- GridBag Layout Panel --------
        JPanel gridBagPanel = new JPanel();
        gridBagPanel.setBorder(BorderFactory.createTitledBorder("GridBag Layout"));
        gridBagPanel.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(5, 5, 5, 5);

        JButton b1 = new JButton("Button 1");
        gbc.gridx = 0;
        gbc.gridy = 0;
        gridBagPanel.add(b1, gbc);

        JButton b2 = new JButton("Button 2");
        gbc.gridx = 1;
        gbc.gridy = 0;
        gridBagPanel.add(b2, gbc);

        JButton b3 = new JButton("Button 3 (span 2 cols)");
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.gridwidth = 2;
        gridBagPanel.add(b3, gbc);

        JButton b4 = new JButton("Button 4");
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.gridwidth = 1;
        gridBagPanel.add(b4, gbc);

        JButton b5 = new JButton("Button 5");
        gbc.gridx = 1;
        gbc.gridy = 2;
        gridBagPanel.add(b5, gbc);

        // Add all panels to frame
        frame.add(flowPanel);
        frame.add(borderPanel);
        frame.add(gridPanel);
        frame.add(gridBagPanel);

        frame.setVisible(true);
    }
}