import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class LoginGUI implements ActionListener {
    private JFrame frame;
    private JTextField userField;
    private JPasswordField passField;
    private JButton loginButton;

    public LoginGUI() {
        frame = new JFrame("Login - Dhaka Local Bus Finder");
        frame.setSize(420, 260);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new GridBagLayout());
        frame.getContentPane().setBackground(new Color(245,245,245));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(12,12,12,12);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel userLabel = new JLabel("Username:");
        userLabel.setFont(new Font("Segoe UI", Font.BOLD,14));
        gbc.gridx=0; gbc.gridy=0;
        frame.add(userLabel,gbc);

        userField = new JTextField(15);
        gbc.gridx=1; gbc.gridy=0;
        frame.add(userField,gbc);

        JLabel passLabel = new JLabel("Password:");
        passLabel.setFont(new Font("Segoe UI", Font.BOLD,14));
        gbc.gridx=0; gbc.gridy=1;
        frame.add(passLabel,gbc);

        passField = new JPasswordField(15);
        gbc.gridx=1; gbc.gridy=1;
        frame.add(passField,gbc);

        loginButton = new JButton("Login");
        loginButton.setBackground(new Color(30,144,255));
        loginButton.setForeground(Color.WHITE);
        loginButton.setFont(new Font("Segoe UI",Font.BOLD,14));
        loginButton.addActionListener(this);
        loginButton.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(MouseEvent e){ loginButton.setBackground(new Color(65,105,225)); }
            public void mouseExited(MouseEvent e){ loginButton.setBackground(new Color(30,144,255)); }
        });
        gbc.gridx=0; gbc.gridy=2; gbc.gridwidth=2;
        frame.add(loginButton,gbc);

        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e){
        String username = userField.getText().trim();
        String password = new String(passField.getPassword()).trim();
        if(username.equals("admin") && password.equals("1234")){
            frame.dispose();
            SwingUtilities.invokeLater(() -> new BusFinderGUI());
        } else {
            JOptionPane.showMessageDialog(frame,"Invalid Username or Password!","Error",JOptionPane.ERROR_MESSAGE);
            passField.setText("");
        }
    }

    // Optional main to run login directly
    public static void main(String[] args){
        SwingUtilities.invokeLater(() -> new LoginGUI());
    }
}
