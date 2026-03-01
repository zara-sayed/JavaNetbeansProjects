package fashionboutique;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class CustomerDetailsPage extends JFrame {

    JTextField txtName, txtMobile, txtAddress;
    ArrayList<CartPage.CartItem> cartItems;
    boolean singleProduct = false;
    String singleProductName;
    int singleProductPrice;

    // ✅ For Buy Now
    public CustomerDetailsPage(String name, int price, boolean single){
        singleProduct = true;
        singleProductName = name;
        singleProductPrice = price;
        initializeUI();
    }

    // ✅ For Cart Checkout
    public CustomerDetailsPage(ArrayList<CartPage.CartItem> items){
        cartItems = items;
        initializeUI();
    }

    void initializeUI(){

    setTitle("Customer Details");
    setSize(600,450);
    setLocationRelativeTo(null);
    setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

    // ===== Responsive Background Panel =====
    JPanel backgroundPanel = new JPanel() {
        Image bg = new ImageIcon("D:\\Humairaa\\Java\\loginbg.jpg").getImage();

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            g.drawImage(bg, 0, 0, getWidth(), getHeight(), this);

            // Dark overlay for better glass visibility
            g.setColor(new Color(0,0,0,120));
            g.fillRect(0, 0, getWidth(), getHeight());
        }
    };

    backgroundPanel.setLayout(new GridBagLayout());
    setContentPane(backgroundPanel);

    // ===== Glass Form Panel =====
    JPanel formPanel = new JPanel() {
        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON);

            // Glass background (transparent white)
            g2.setColor(new Color(255, 255, 255, 120));
            g2.fillRoundRect(0, 0, getWidth(), getHeight(), 30, 30);

            // Soft white border
            g2.setColor(new Color(255,255,255,180));
            g2.setStroke(new BasicStroke(2));
            g2.drawRoundRect(0, 0, getWidth()-1, getHeight()-1, 30, 30);

            g2.dispose();
            super.paintComponent(g);
        }
    };

    formPanel.setOpaque(false);
    formPanel.setPreferredSize(new Dimension(420, 340));
    formPanel.setBorder(BorderFactory.createEmptyBorder(30,40,30,40));
    formPanel.setLayout(new GridBagLayout());

    backgroundPanel.add(formPanel);

    GridBagConstraints gbc = new GridBagConstraints();
    gbc.insets = new Insets(10,10,10,10);
    gbc.fill = GridBagConstraints.HORIZONTAL;

    // ===== Title =====
    JLabel lblTitle = new JLabel("Enter Your Details", SwingConstants.CENTER);
    lblTitle.setFont(new Font("Segoe UI",Font.BOLD,20));
    lblTitle.setForeground(Color.BLACK);

    gbc.gridx = 0;
    gbc.gridy = 0;
    gbc.gridwidth = 2;
    formPanel.add(lblTitle, gbc);

    gbc.gridwidth = 1;

    // ===== Name =====
    gbc.gridy++;
    gbc.gridx = 0;
    formPanel.add(new JLabel("Name:"), gbc);

    gbc.gridx = 1;
    txtName = new JTextField();
    formPanel.add(txtName, gbc);

    // ===== Mobile =====
    gbc.gridy++;
    gbc.gridx = 0;
    formPanel.add(new JLabel("Mobile:"), gbc);

    gbc.gridx = 1;
    txtMobile = new JTextField();
    formPanel.add(txtMobile, gbc);

    // ===== Address =====
    gbc.gridy++;
    gbc.gridx = 0;
    formPanel.add(new JLabel("Address:"), gbc);

    gbc.gridx = 1;
    txtAddress = new JTextField();
    formPanel.add(txtAddress, gbc);

    // ===== Buttons =====
    gbc.gridy++;
    gbc.gridx = 0;
    JButton btnBack = new JButton("Back");
    formPanel.add(btnBack, gbc);

    gbc.gridx = 1;
    JButton btnNext = new JButton("Proceed to Payment");
    formPanel.add(btnNext, gbc);

    // ===== Actions =====
    btnBack.addActionListener(e -> {
        if(singleProduct){
            new ProductPage();
        } else {
            new CartPage();
        }
        dispose();
    });

    btnNext.addActionListener(e -> {

        if(txtName.getText().isEmpty() ||
           txtMobile.getText().isEmpty() ||
           txtAddress.getText().isEmpty()){

            JOptionPane.showMessageDialog(this,
                    "Please fill all fields ❌");
            return;
        }

        if(singleProduct){
            new PaymentPage(
                    singleProductName,
                    singleProductPrice,
                    txtName.getText(),
                    txtMobile.getText(),
                    txtAddress.getText()
            );
        } else {
            new PaymentPage(
                    cartItems,
                    txtName.getText(),
                    txtMobile.getText(),
                    txtAddress.getText()
            );
        }

        dispose();
    });

    setVisible(true);
}
}