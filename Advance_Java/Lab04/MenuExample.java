import javax.swing.*;
import java.awt.event.*;

public class MenuExample {
    public static void main(String[] args) {

        JFrame frame = new JFrame("Menu with Accelerator & Mnemonics");
        frame.setSize(500, 400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Label (just to avoid blank screen)
        JLabel label = new JLabel("Use Menu or Shortcut Keys", JLabel.CENTER);
        frame.add(label);

        // Menu Bar
        JMenuBar menuBar = new JMenuBar();

        // Menu
        JMenu fileMenu = new JMenu("File");
        fileMenu.setMnemonic('F'); // Alt + F

        // Menu Items
        JMenuItem openItem = new JMenuItem("Open");
        JMenuItem saveItem = new JMenuItem("Save");
        JMenuItem exitItem = new JMenuItem("Exit");

        // Mnemonics (Alt + key after opening menu)
        openItem.setMnemonic('O');
        saveItem.setMnemonic('S');
        exitItem.setMnemonic('E');

        // Accelerators (Shortcut keys)
        openItem.setAccelerator(KeyStroke.getKeyStroke("ctrl O"));
        saveItem.setAccelerator(KeyStroke.getKeyStroke("ctrl S"));
        exitItem.setAccelerator(KeyStroke.getKeyStroke("ctrl E"));

        // Event Handling
        openItem.addActionListener(e -> JOptionPane.showMessageDialog(frame, "Open Clicked"));

        saveItem.addActionListener(e -> JOptionPane.showMessageDialog(frame, "Save Clicked"));

        exitItem.addActionListener(e -> System.exit(0));

        // Add items to menu
        fileMenu.add(openItem);
        fileMenu.add(saveItem);
        fileMenu.add(exitItem);

        // Add menu to bar
        menuBar.add(fileMenu);

        // Set menu bar
        frame.setJMenuBar(menuBar);

        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}