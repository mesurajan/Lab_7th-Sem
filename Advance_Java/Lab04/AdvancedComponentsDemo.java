import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.io.File;

public class AdvancedComponentsDemo {

    public static void main(String[] args) {

        JFrame frame = new JFrame("Advanced Swing Components");
        frame.setSize(800, 600);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Desktop for Internal Frames
        JDesktopPane desktopPane = new JDesktopPane();

        // ===== MENU =====
        JMenuBar menuBar = new JMenuBar();
        JMenu menu = new JMenu("Options");

        JMenuItem fileChooserItem = new JMenuItem("Open File");
        JMenuItem tableItem = new JMenuItem("Show Table");
        JMenuItem internalFrameItem = new JMenuItem("New Internal Frame");

        menu.add(fileChooserItem);
        menu.add(tableItem);
        menu.add(internalFrameItem);
        menuBar.add(menu);

        frame.setJMenuBar(menuBar);

        // ===== JFileChooser =====
        fileChooserItem.addActionListener(e -> {
            JFileChooser fileChooser = new JFileChooser();
            int result = fileChooser.showOpenDialog(frame);

            if (result == JFileChooser.APPROVE_OPTION) {
                File file = fileChooser.getSelectedFile();
                JOptionPane.showMessageDialog(frame, "Selected File: " + file.getAbsolutePath());
            }
        });

        // ===== JTable =====
        tableItem.addActionListener(e -> {
            JInternalFrame tableFrame = new JInternalFrame("Student Table", true, true, true, true);
            tableFrame.setSize(400, 300);

            String[] columns = { "ID", "Name", "Department" };
            String[][] data = {
                    { "1", "Surajan shrestha", "Head. Chief" },
                    { "2", "Milan Kandel", "Dishwasher" },
                    { "3", "Siddhartha Bajracharya", "Manager" }
            };

            JTable table = new JTable(data, columns);
            JScrollPane scrollPane = new JScrollPane(table);

            tableFrame.add(scrollPane);
            tableFrame.setVisible(true);
            desktopPane.add(tableFrame);
        });

        // ===== Internal Frame =====
        internalFrameItem.addActionListener(e -> {
            JInternalFrame internalFrame = new JInternalFrame("New Window", true, true, true, true);
            internalFrame.setSize(300, 200);

            JLabel label = new JLabel("This is an Internal Frame", JLabel.CENTER);
            internalFrame.add(label);

            internalFrame.setVisible(true);
            desktopPane.add(internalFrame);
        });

        frame.add(desktopPane);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}