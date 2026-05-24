package signup;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class FakebookLogin extends JFrame implements ActionListener {

    JLabel title, userLabel, passLabel;
    JTextField userText;
    JPasswordField passText;
    JButton signinBtn, clearBtn;

    FakebookLogin() {

        // Frame settings
        setTitle("wellcome Fakebook");
        setSize(450, 350);
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        getContentPane().setBackground(new Color(30, 144, 255));

        // Title
        title = new JLabel("wellcome Fakebook");
        title.setBounds(90, 20, 300, 40);
        title.setFont(new Font("Arial", Font.BOLD, 28));
        title.setForeground(Color.WHITE);
        add(title);

        // Username Label
        userLabel = new JLabel("Username:");
        userLabel.setBounds(60, 90, 100, 30);
        userLabel.setFont(new Font("Arial", Font.BOLD, 16));
        userLabel.setForeground(Color.WHITE);
        add(userLabel);

        // Username TextField
        userText = new JTextField();
        userText.setBounds(170, 90, 180, 30);
        userText.setBackground(Color.WHITE);
        userText.setForeground(Color.BLACK);
        add(userText);

        // Password Label
        passLabel = new JLabel("Password:");
        passLabel.setBounds(60, 140, 100, 30);
        passLabel.setFont(new Font("Arial", Font.BOLD, 16));
        passLabel.setForeground(Color.WHITE);
        add(passLabel);

        // Password Field
        passText = new JPasswordField();
        passText.setBounds(170, 140, 180, 30);
        passText.setBackground(Color.WHITE);
        add(passText);

        // Sign In Button
        signinBtn = new JButton("Sign In");
        signinBtn.setBounds(90, 220, 110, 40);
        signinBtn.setBackground(new Color(0, 100, 0));
        signinBtn.setForeground(Color.WHITE);
        signinBtn.setFont(new Font("Arial", Font.BOLD, 14));
        signinBtn.addActionListener(this);
        add(signinBtn);

        // Clear Button
        clearBtn = new JButton("Clear");
        clearBtn.setBounds(230, 220, 110, 40);
        clearBtn.setBackground(Color.RED);
        clearBtn.setForeground(Color.WHITE);
        clearBtn.setFont(new Font("Arial", Font.BOLD, 14));
        clearBtn.addActionListener(this);
        add(clearBtn);

        setVisible(true);
    }

    // Button Actions
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == signinBtn) {

            String username = userText.getText();
            String password = new String(passText.getPassword());

            if (username.equals("admin") && password.equals("1234")) {
                JOptionPane.showMessageDialog(this,
                        "Login Successful!");
            } else {
                JOptionPane.showMessageDialog(this,
                        "Wrong Username or Password!");
            }
        }

        if (e.getSource() == clearBtn) {
            userText.setText("");
            passText.setText("");
        }
    }

    // Main Method
    public static void main(String[] args) {
        new FakebookLogin();
    }
}
