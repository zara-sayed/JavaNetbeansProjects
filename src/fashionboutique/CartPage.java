package fashionboutique;

import javax.swing.*;
import java.awt.*;
import java.sql.*;
import java.util.ArrayList;

public class CartPage extends JFrame {

    JPanel cartPanel;
    JLabel totalLabel;
    ArrayList<CartItem> cartItems = new ArrayList<>();

    public CartPage() {

        setTitle("Shopping Cart");
        setSize(950, 650);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        Color primary = new Color(45, 62, 80);
        Color accent = new Color(255, 111, 97);

        
        JPanel backgroundPanel = new JPanel() {
            Image bg = new ImageIcon("D:\\Humairaa\\java\\lgbg.jpg").getImage();

            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                g.drawImage(bg, 0, 0, getWidth(), getHeight(), this);

              
                g.setColor(new Color(255, 255, 255, 180));
                g.fillRect(0, 0, getWidth(), getHeight());
            }
        };

        backgroundPanel.setLayout(new BorderLayout(20, 20));
        backgroundPanel.setBorder(BorderFactory.createEmptyBorder(20, 40, 20, 40));
        setContentPane(backgroundPanel);

       
        JLabel title = new JLabel("Your Shopping Cart");
        title.setFont(new Font("Segoe UI", Font.BOLD, 28));
        title.setForeground(primary);
        backgroundPanel.add(title, BorderLayout.NORTH);

       
        cartPanel = new JPanel();
        cartPanel.setLayout(new BoxLayout(cartPanel, BoxLayout.Y_AXIS));
        cartPanel.setOpaque(false);

        JScrollPane scrollPane = new JScrollPane(cartPanel);
        scrollPane.setBorder(null);
        scrollPane.setOpaque(false);
        scrollPane.getViewport().setOpaque(false);
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);

        backgroundPanel.add(scrollPane, BorderLayout.CENTER);

   
        JPanel bottomPanel = new JPanel(new BorderLayout());
        bottomPanel.setOpaque(false);

        totalLabel = new JLabel("Total: ₹0");
        totalLabel.setFont(new Font("Segoe UI", Font.BOLD, 22));
        totalLabel.setForeground(primary);
        bottomPanel.add(totalLabel, BorderLayout.WEST);

        JPanel buttonPanel = new JPanel();
        buttonPanel.setOpaque(false);

        JButton btnBack = new JButton("Continue Shopping");
        JButton btnCheckout = new JButton("Checkout");

        btnBack.setBackground(primary);
        btnBack.setForeground(Color.WHITE);
        btnCheckout.setBackground(accent);
        btnCheckout.setForeground(Color.WHITE);

        btnBack.setFocusPainted(false);
        btnCheckout.setFocusPainted(false);

        btnBack.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnCheckout.setFont(new Font("Segoe UI", Font.BOLD, 14));

        buttonPanel.add(btnBack);
        buttonPanel.add(btnCheckout);

        bottomPanel.add(buttonPanel, BorderLayout.EAST);
        backgroundPanel.add(bottomPanel, BorderLayout.SOUTH);

       
        btnBack.addActionListener(e -> {
            new ProductPage();
            dispose();
        });

        btnCheckout.addActionListener(e -> {
            if (cartItems.size() == 0) {
                JOptionPane.showMessageDialog(this, "Cart is empty ❌");
                return;
            }
            new CustomerDetailsPage(cartItems);
            dispose();
        });

        loadCartItems();

        setVisible(true);
    }

    void loadCartItems() {

        cartPanel.removeAll();
        cartItems.clear();

        int grandTotal = 0;

        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement("SELECT * FROM cart");
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                String name = rs.getString("product_name");
                int price = rs.getInt("price");
                int qty = rs.getInt("quantity");

                CartItem item = new CartItem(name, price, qty);
                cartItems.add(item);

                int total = price * qty;
                grandTotal += total;

                JPanel card = new JPanel(new BorderLayout(10, 10));
                card.setMaximumSize(new Dimension(Integer.MAX_VALUE, 100));
                card.setBackground(Color.WHITE);
                card.setBorder(BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(new Color(220,220,220)),
                        BorderFactory.createEmptyBorder(15, 20, 15, 20)
                ));

                JLabel nameLabel = new JLabel(name);
                nameLabel.setFont(new Font("Segoe UI", Font.BOLD, 16));

                JLabel detailLabel = new JLabel(
                        "₹" + price + "  ×  " + qty + "   =   ₹" + total
                );
                detailLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
                detailLabel.setForeground(Color.DARK_GRAY);

                JPanel textPanel = new JPanel();
                textPanel.setLayout(new BoxLayout(textPanel, BoxLayout.Y_AXIS));
                textPanel.setBackground(Color.WHITE);
                textPanel.add(nameLabel);
                textPanel.add(Box.createVerticalStrut(5));
                textPanel.add(detailLabel);

                JButton removeBtn = new JButton("Remove");
                removeBtn.setBackground(new Color(220, 53, 69));
                removeBtn.setForeground(Color.WHITE);
                removeBtn.setFocusPainted(false);

                removeBtn.addActionListener(e -> removeFromCart(name));

                card.add(textPanel, BorderLayout.CENTER);
                card.add(removeBtn, BorderLayout.EAST);

                cartPanel.add(card);
                cartPanel.add(Box.createVerticalStrut(15));
            }

            totalLabel.setText("Total: ₹" + grandTotal);

            cartPanel.revalidate();
            cartPanel.repaint();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    void removeFromCart(String name) {
        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(
                    "DELETE FROM cart WHERE product_name=?"
            );
            ps.setString(1, name);
            ps.executeUpdate();

            loadCartItems();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    static class CartItem {
        String name;
        int price;
        int quantity;

        public CartItem(String n, int p, int q) {
            name = n;
            price = p;
            quantity = q;
        }
    }
}
