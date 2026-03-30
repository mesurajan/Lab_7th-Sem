import javax.swing.*;
import java.awt.*;

public class FormApp {
    public static void main(String[] args) {
        JFrame f = new JFrame("Form");
        f.setLayout(new GridLayout(8, 2, 5, 5)); // 8 rows, 2 columns, with spacing

        // Input fields
        JTextField name = new JTextField();
        JTextField email = new JTextField();
        JTextField address = new JTextField();
        JPasswordField password = new JPasswordField();

        // Country selection
        String countries[] = { "Nepal", "India", "USA" };
        JComboBox<String> country = new JComboBox<>(countries);

        // Submit button
        JButton submit = new JButton("Submit");

        // Add components to frame
        f.add(new JLabel("Name:"));
        f.add(name);
        f.add(new JLabel("Address:"));
        f.add(address);
        f.add(new JLabel("Email:"));
        f.add(email);
        f.add(new JLabel("Password:"));
        f.add(password);
        f.add(new JLabel("Country:"));
        f.add(country);
        f.add(submit); // submit button spans a cell
        f.add(new JLabel("")); // empty label to fill grid

        // Action listener
        submit.addActionListener(e -> {
            JOptionPane.showMessageDialog(f,
                    "Name: " + name.getText() +
                            "\nAddress: " + address.getText() +
                            "\nEmail: " + email.getText() +
                            "\nPassword: " + new String(password.getPassword()) +
                            "\nCountry: " + country.getSelectedItem());
        });

        // Frame settings
        f.setSize(350, 300);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setVisible(true);
    }
}