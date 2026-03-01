package fashionboutique;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class ProductPage extends JFrame {

    JPanel productPanel;
    String selectedCategory = "All";

    public ProductPage() {

        setTitle("Fashion Boutique");
        setSize(1100, 750);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JLabel background = new JLabel(new ImageIcon("D:\\Humairaa\\java\\lgbg.jpg"));
        background.setLayout(new BorderLayout());
        setContentPane(background);

        JPanel topPanel = new JPanel();
        topPanel.setOpaque(false);

        String[] categories = {"All", "Kurti", "Abaya", "Suits"};
        JComboBox<String> categoryBox = new JComboBox<>(categories);
        categoryBox.setPreferredSize(new Dimension(150, 35));

        topPanel.add(new JLabel("Select Category: "));
        topPanel.add(categoryBox);

        JButton btnCart = new JButton("View Cart 🛒");
        btnCart.setPreferredSize(new Dimension(150, 35));
        topPanel.add(btnCart);

        btnCart.addActionListener(e -> {
            new CartPage();
            dispose();
        });

        background.add(topPanel, BorderLayout.NORTH);

        productPanel = new JPanel();
        productPanel.setLayout(new GridLayout(0, 3, 30, 30));
        productPanel.setOpaque(false);

        JScrollPane scrollPane = new JScrollPane(productPanel);
        scrollPane.setOpaque(false);
        scrollPane.getViewport().setOpaque(false);
        scrollPane.setBorder(null);

        background.add(scrollPane, BorderLayout.CENTER);

        loadProducts("All");

        categoryBox.addActionListener(e -> {
            selectedCategory = categoryBox.getSelectedItem().toString();
            loadProducts(selectedCategory);
        });

        setVisible(true);
    }

    void loadProducts(String category) {

        productPanel.removeAll();

        // ✅ Tumhare original products untouched
        if (category.equals("All") || category.equals("Kurti")) {
            addProduct("Stylish  Kurti", 1200, "D:\\Humairaa\\Java\\kurti1.jpg");
            addProduct("Beautiful Kurti", 1500, "D:\\Humairaa\\java\\kurti2.jpg");
            addProduct("Cord Set", 1800, "D:\\Humairaa\\java\\kurti3.jpg");
            addProduct("Plain Kurti", 2000, "D:\\Humairaa\\java\\kurti4.jpg");
            addProduct("Whte Floral kurtii", 5000, "D:\\Humairaa\\java\\kurti5.jpg");
        }

        if (category.equals("All") || category.equals("Abaya")) {
            addProduct("Black Abaya", 2000, "D:\\Humairaa\\java\\abaya1.jpg");
            addProduct("Elegant Abaya", 5000, "D:\\Humairaa\\java\\abaya2.jpg");
            addProduct("Beige Abaya", 7500, "D:\\Humairaa\\java\\abaya3.jpg");
            addProduct("Classy Abaya", 5400, "D:\\Humairaa\\java\\abaya4.jpg");
            addProduct("Brown Abaya", 6200, "D:\\Humairaa\\java\\abaya5.jpg");
        }

        if (category.equals("All") || category.equals("Suits")) {
            addProduct("Farshi Suit",3500, "D:\\Humairaa\\java\\top1.jpg");
            addProduct("Plazo Suit", 5000, "D:\\Humairaa\\java\\top2.jpg");
            addProduct("Designer Suit", 15000, "D:\\Humairaa\\java\\top3.jpg");
            addProduct("Eid Collection", 10000, "D:\\Humairaa\\java\\top4.jpg");
            addProduct("Wedding Suit", 80000, "D:\\Humairaa\\java\\top5.jpg");
        }

        productPanel.revalidate();
        productPanel.repaint();
    }

    void addProduct(String name, int price, String imagePath) {

        JPanel card = new JPanel();
        card.setLayout(null);
        card.setPreferredSize(new Dimension(300, 480));
        card.setBackground(new Color(255, 255, 255, 220));

        JLabel imgLabel = new JLabel();
        ImageIcon icon = new ImageIcon(imagePath);
        Image img = icon.getImage().getScaledInstance(200, 200, Image.SCALE_DEFAULT);
        imgLabel.setIcon(new ImageIcon(img));
        imgLabel.setBounds(50, 20, 200, 200);
        card.add(imgLabel);

        JLabel lblName = new JLabel(name);
        lblName.setBounds(70, 230, 200, 25);
        lblName.setFont(new Font("Arial", Font.BOLD, 14));
        card.add(lblName);

        JLabel lblPrice = new JLabel("₹" + price);
        lblPrice.setBounds(110, 260, 100, 25);
        card.add(lblPrice);

        JComboBox<String> sizeBox = new JComboBox<>(new String[]{"S","M","L","XL"});
        sizeBox.setBounds(100, 290, 100, 30);
        card.add(sizeBox);

        JButton btnAdd = new JButton("Add To Cart");
        btnAdd.setBounds(75, 330, 150, 40);
        btnAdd.setBackground(new Color(233,30,99));
        btnAdd.setForeground(Color.WHITE);
        card.add(btnAdd);

        JButton btnBuy = new JButton("Buy Now");
        btnBuy.setBounds(75, 380, 150, 40);
        btnBuy.setBackground(new Color(0,150,136));
        btnBuy.setForeground(Color.WHITE);
        card.add(btnBuy);

        btnAdd.addActionListener(e -> addToCart(name, price));

        btnBuy.addActionListener(e -> {
            new CustomerDetailsPage(name, price, true);
            dispose();
        });

        productPanel.add(card);
    }

    void addToCart(String name, int price) {
        try {
            Connection con = DBConnection.getConnection();

            String check = "SELECT quantity FROM cart WHERE product_name=?";
            PreparedStatement ps1 = con.prepareStatement(check);
            ps1.setString(1, name);
            ResultSet rs = ps1.executeQuery();

            if (rs.next()) {
                int qty = rs.getInt("quantity");
                PreparedStatement ps2 = con.prepareStatement(
                        "UPDATE cart SET quantity=? WHERE product_name=?");
                ps2.setInt(1, qty + 1);
                ps2.setString(2, name);
                ps2.executeUpdate();
            } else {
                PreparedStatement ps3 = con.prepareStatement(
                        "INSERT INTO cart(product_name,price,quantity) VALUES(?,?,1)");
                ps3.setString(1, name);
                ps3.setInt(2, price);
                ps3.executeUpdate();
            }

            JOptionPane.showMessageDialog(this, name + " Added To Cart ✅");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        new ProductPage();
    }
}
