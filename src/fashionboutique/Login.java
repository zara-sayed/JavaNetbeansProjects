package fashionboutique;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class Login extends JFrame {

    JTextField txtUser;
    JPasswordField txtPass;

    public Login() {

        setTitle("Fashion Boutique - Login");
        setSize(600, 450);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // ===== Background Panel =====
        JPanel backgroundPanel = new JPanel() {
            Image bg = new ImageIcon("D:\\Humairaa\\java\\loginbg.jpg").getImage();

            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                g.drawImage(bg, 0, 0, getWidth(), getHeight(), this);

                
                g.setColor(new Color(0, 0, 0, 120));
                g.fillRect(0, 0, getWidth(), getHeight());
            }
        };

        backgroundPanel.setLayout(new GridBagLayout());
        setContentPane(backgroundPanel);

       
        JPanel formPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                        RenderingHints.VALUE_ANTIALIAS_ON);

                g2.setColor(new Color(255, 255, 255, 120));
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 30, 30);

                g2.setColor(new Color(255,255,255,180));
                g2.setStroke(new BasicStroke(2));
                g2.drawRoundRect(0, 0, getWidth()-1, getHeight()-1, 30, 30);

                g2.dispose();
                super.paintComponent(g);
            }
        };

        formPanel.setOpaque(false);
        formPanel.setPreferredSize(new Dimension(420, 320));
        formPanel.setLayout(new GridBagLayout());
        formPanel.setBorder(BorderFactory.createEmptyBorder(30,40,30,40));

        backgroundPanel.add(formPanel);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10,10,10,10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

       
        JLabel lblTitle = new JLabel("Fashion Boutique Login", SwingConstants.CENTER);
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 22));
        lblTitle.setForeground(Color.BLACK);
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        formPanel.add(lblTitle, gbc);

        gbc.gridwidth = 1;

      
        gbc.gridy++;
        gbc.gridx = 0;
        formPanel.add(new JLabel("Username:"), gbc);

        gbc.gridx = 1;
        txtUser = new JTextField();
        formPanel.add(txtUser, gbc);

       
        gbc.gridy++;
        gbc.gridx = 0;
        formPanel.add(new JLabel("Password:"), gbc);

        gbc.gridx = 1;
        txtPass = new JPasswordField();
        formPanel.add(txtPass, gbc);

        
        gbc.gridy++;
        gbc.gridx = 0;
        JButton btnLogin = new JButton("Login");
        btnLogin.setFocusPainted(false);
        formPanel.add(btnLogin, gbc);

        gbc.gridx = 1;
        JButton btnRegister = new JButton("Register");
        btnRegister.setFocusPainted(false);
        formPanel.add(btnRegister, gbc);

   
        btnLogin.addActionListener(e -> login());
        btnRegister.addActionListener(e -> register());

        setVisible(true);
    }

    
    void login() {

        String username = txtUser.getText().trim();
        String password = String.valueOf(txtPass.getPassword()).trim();

        
        if (username.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Username and Password cannot be empty ❌");
            return;
        }

        try {

            Connection con = DBConnection.getConnection();

            if (con == null) {
                JOptionPane.showMessageDialog(this, "Database Not Connected");
                return;
            }

            String sql = "SELECT * FROM customers WHERE username=? AND password=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, username);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                JOptionPane.showMessageDialog(this, "Login Successful ✅");
                new ProductPage();
                dispose();
            } else {
                JOptionPane.showMessageDialog(this,
                        "Invalid Username or Password ❌");
            }

        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
    }

    
    void register() {

        String username = txtUser.getText().trim();
        String password = String.valueOf(txtPass.getPassword()).trim();

        
        if (username.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Please enter Username and Password ❌");
            return;
        }

        try {

            Connection con = DBConnection.getConnection();

            if (con == null) {
                JOptionPane.showMessageDialog(this, "Database Not Connected");
                return;
            }

            
            String checkSql = "SELECT * FROM customers WHERE username=?";
            PreparedStatement checkPs = con.prepareStatement(checkSql);
            checkPs.setString(1, username);

            ResultSet rs = checkPs.executeQuery();

            if (rs.next()) {
                JOptionPane.showMessageDialog(this,
                        "Username already exists ⚠️ Try another one");
                return;
            }

          
            String sql = "INSERT INTO customers(name,mobile,address,username,password) VALUES(?,?,?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, "New User");
            ps.setString(2, "9999999999");
            ps.setString(3, "Default Address");
            ps.setString(4, username);
            ps.setString(5, password);

            ps.executeUpdate();

            JOptionPane.showMessageDialog(this,
                    "Registration Successful ✅");

            txtUser.setText("");
            txtPass.setText("");

        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
    }

    public static void main(String args[]) {
        new Login();
    }
}
