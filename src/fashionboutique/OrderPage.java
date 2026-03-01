package fashionboutique;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class OrderPage extends JFrame {

    public OrderPage(String name, String mobile, String address, String singleProductName, int singleProductPrice, ArrayList<CartPage.CartItem> cartItems, String paymentMode) {
        setTitle("Order Summary");
        setSize(700, 600);
        setLocationRelativeTo(null);
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Background
        JLabel background = new JLabel(new ImageIcon("D:\\Humairaa\\java\\lgbg.jpg"));
        background.setLayout(null);
        setContentPane(background);

        // Thank You Label
        JLabel lblThank = new JLabel("Thank You, " + name + "!");
        lblThank.setBounds(220, 20, 400, 30);
        lblThank.setFont(new Font("Arial", Font.BOLD, 20));
        lblThank.setForeground(Color.WHITE);
        background.add(lblThank);

        // Customer Details
        JLabel lblDetails = new JLabel("<html>Mobile: " + mobile + "<br>Address: " + address + "<br>Payment Mode: " + paymentMode + "</html>");
        lblDetails.setBounds(50, 60, 400, 60);
        lblDetails.setForeground(Color.WHITE);
        background.add(lblDetails);

        // Items Panel
        JPanel itemsPanel = new JPanel();
        itemsPanel.setLayout(new BoxLayout(itemsPanel, BoxLayout.Y_AXIS));
        itemsPanel.setBounds(50, 130, 600, 350);
        itemsPanel.setOpaque(false);
        background.add(itemsPanel);

        int total = 0;

        // Single product
        if (singleProductName != null) {
            JLabel l = new JLabel(singleProductName + " - ₹" + singleProductPrice);
            l.setForeground(Color.WHITE);
            itemsPanel.add(l);
            total = singleProductPrice;
        } 
        // Cart items
        else if (cartItems != null && !cartItems.isEmpty()) {
            for (CartPage.CartItem i : cartItems) {
                JLabel l = new JLabel(i.name + " - ₹" + i.price + " x " + i.quantity + " = ₹" + (i.price * i.quantity));
                l.setForeground(Color.WHITE);
                itemsPanel.add(l);
                total += i.price * i.quantity;
            }
        } 
        // Empty cart fallback
        else {
            JLabel l = new JLabel("No items to display");
            l.setForeground(Color.WHITE);
            itemsPanel.add(l);
        }

        // Total Amount
        JLabel lblTotal = new JLabel("Total Amount: ₹" + total);
        lblTotal.setBounds(50, 500, 300, 30);
        lblTotal.setFont(new Font("Arial", Font.BOLD, 16));
        lblTotal.setForeground(Color.WHITE);
        background.add(lblTotal);

        // Back Button
        JButton btnBack = new JButton("Back to Products");
        btnBack.setBounds(400, 500, 180, 40);
        background.add(btnBack);

        btnBack.addActionListener(e -> {
            new ProductPage();
            dispose();
        });

        setVisible(true);
    }
}
