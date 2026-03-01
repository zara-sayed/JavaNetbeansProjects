package fashionboutique;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class BillPage extends JFrame {

    public BillPage(String name,
                    String mobile,
                    String address,
                    String singleProductName,
                    int singleProductPrice,
                    ArrayList<CartPage.CartItem> cartItems,
                    String paymentMode) {

        setTitle("Final Bill");
        setSize(700, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        
        JPanel backgroundPanel = new JPanel() {
            Image bg = new ImageIcon("D:\\Humairaa\\java\\lgbg.jpg").getImage();

            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                g.drawImage(bg, 0, 0, getWidth(), getHeight(), this);

                g.setColor(new Color(0,0,0,120));
                g.fillRect(0,0,getWidth(),getHeight());
            }
        };

        backgroundPanel.setLayout(new GridBagLayout());
        setContentPane(backgroundPanel);

       
        JPanel formPanel = new JPanel(){
            protected void paintComponent(Graphics g){
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                        RenderingHints.VALUE_ANTIALIAS_ON);

                g2.setColor(new Color(255,255,255,130));
                g2.fillRoundRect(0,0,getWidth(),getHeight(),30,30);

                g2.setColor(new Color(255,255,255,180));
                g2.setStroke(new BasicStroke(2));
                g2.drawRoundRect(0,0,getWidth()-1,getHeight()-1,30,30);

                g2.dispose();
                super.paintComponent(g);
            }
        };

        formPanel.setOpaque(false);
        formPanel.setPreferredSize(new Dimension(550, 500));
        formPanel.setLayout(new BorderLayout());
        formPanel.setBorder(BorderFactory.createEmptyBorder(30,40,30,40));

        backgroundPanel.add(formPanel);

      
        JPanel topPanel = new JPanel();
        topPanel.setOpaque(false);
        topPanel.setLayout(new BoxLayout(topPanel, BoxLayout.Y_AXIS));

        JLabel lblTitle = new JLabel("Final Bill Receipt", SwingConstants.CENTER);
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 22));
        lblTitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        topPanel.add(lblTitle);
        topPanel.add(Box.createVerticalStrut(15));

        JLabel lblCustomer = new JLabel(
                "<html>Name: " + name +
                        "<br>Mobile: " + mobile +
                        "<br>Address: " + address +
                        "<br>Payment Mode: " + paymentMode + "</html>");

        topPanel.add(lblCustomer);

        formPanel.add(topPanel, BorderLayout.NORTH);

       
        JPanel itemsPanel = new JPanel();
        itemsPanel.setLayout(new BoxLayout(itemsPanel, BoxLayout.Y_AXIS));
        itemsPanel.setOpaque(false);

        JScrollPane scrollPane = new JScrollPane(itemsPanel);
        scrollPane.setOpaque(false);
        scrollPane.getViewport().setOpaque(false);
        scrollPane.setBorder(null);

        formPanel.add(scrollPane, BorderLayout.CENTER);

        int total = 0;

       
        if (singleProductName != null) {

            JLabel item = new JLabel(
                    singleProductName + " - ₹" + singleProductPrice);
            itemsPanel.add(item);

            total = singleProductPrice;

        }
     
        else if (cartItems != null && !cartItems.isEmpty()) {

            for (CartPage.CartItem i : cartItems) {

                int itemTotal = i.price * i.quantity;

                JLabel item = new JLabel(
                        i.name + " - ₹" + i.price +
                                " x " + i.quantity +
                                " = ₹" + itemTotal);

                itemsPanel.add(item);

                total += itemTotal;
            }
        }

       
        JPanel bottomPanel = new JPanel(new BorderLayout());
        bottomPanel.setOpaque(false);

        JLabel lblTotal = new JLabel("Total Bill Amount: ₹" + total);
        lblTotal.setFont(new Font("Segoe UI", Font.BOLD, 22));

        JButton btnDone = new JButton("Done");

        bottomPanel.add(lblTotal, BorderLayout.WEST);
        bottomPanel.add(btnDone, BorderLayout.EAST);

        formPanel.add(bottomPanel, BorderLayout.SOUTH);

        btnDone.addActionListener(e -> {
            new ProductPage();
            dispose();
        });

        setVisible(true);
    }
}
