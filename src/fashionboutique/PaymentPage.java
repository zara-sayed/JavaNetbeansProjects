package fashionboutique;

import javax.swing.*;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.ArrayList;

public class PaymentPage extends JFrame {

    String custName, custMobile, custAddress;
    ArrayList<CartPage.CartItem> cartItems;
    String productName;
    int productPrice;
    boolean singleProduct = false;

    int total;

    
    public PaymentPage(String name,int price,String cname,String cmobile,String caddress){
        singleProduct = true;
        productName = name;
        productPrice = price;
        custName = cname;
        custMobile = cmobile;
        custAddress = caddress;
        initUI();
    }

 
    public PaymentPage(ArrayList<CartPage.CartItem> items,String cname,String cmobile,String caddress){
        cartItems = items;
        custName = cname;
        custMobile = cmobile;
        custAddress = caddress;
        initUI();
    }

    void initUI(){

        setTitle("Payment Page");
        setSize(600,450);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

       
        JPanel backgroundPanel = new JPanel() {
            Image bg = new ImageIcon("D:\\Humairaa\\Java\\loginbg.jpg").getImage();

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

                g2.setColor(new Color(255,255,255,120));
                g2.fillRoundRect(0,0,getWidth(),getHeight(),30,30);

                g2.setColor(new Color(255,255,255,180));
                g2.setStroke(new BasicStroke(2));
                g2.drawRoundRect(0,0,getWidth()-1,getHeight()-1,30,30);

                g2.dispose();
                super.paintComponent(g);
            }
        };

        formPanel.setOpaque(false);
        formPanel.setPreferredSize(new Dimension(450,350));
        formPanel.setLayout(new GridBagLayout());
        formPanel.setBorder(BorderFactory.createEmptyBorder(30,40,30,40));

        backgroundPanel.add(formPanel);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10,10,10,10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // ===== Title =====
        JLabel lblTitle = new JLabel("Payment",SwingConstants.CENTER);
        lblTitle.setFont(new Font("Segoe UI",Font.BOLD,20));
        gbc.gridx=0; gbc.gridy=0; gbc.gridwidth=2;
        formPanel.add(lblTitle,gbc);
        gbc.gridwidth=1;

       
        total = 0;
        if(singleProduct){
            total = productPrice;
        } else {
            for(CartPage.CartItem i : cartItems){
                total += i.price * i.quantity;
            }
        }

        gbc.gridy++;
        gbc.gridx=0;
        formPanel.add(new JLabel("Total Amount:"),gbc);

        gbc.gridx=1;
        JLabel lblTotal = new JLabel("₹"+total);
        formPanel.add(lblTotal,gbc);

       
        gbc.gridy++;
        gbc.gridx=0;
        formPanel.add(new JLabel("Payment Mode:"),gbc);

        gbc.gridx=1;
        String[] modes = {"Cash on Delivery","Credit Card","UPI"};
        JComboBox<String> modeBox = new JComboBox<>(modes);
        formPanel.add(modeBox,gbc);

        
        gbc.gridy++;
        gbc.gridx=0; gbc.gridwidth=2;
        JPanel dynamicPanel = new JPanel(new GridLayout(2,2,10,10));
        dynamicPanel.setOpaque(false);
        formPanel.add(dynamicPanel,gbc);
        gbc.gridwidth=1;

        JLabel lblCard = new JLabel("Card Number:");
        JTextField txtCard = new JTextField();
        JLabel lblCVV = new JLabel("CVV:");
        JPasswordField txtCVV = new JPasswordField();
        JLabel lblUPI = new JLabel("UPI ID:");
        JTextField txtUPI = new JTextField();

        modeBox.addActionListener(e -> {
            dynamicPanel.removeAll();
            String mode = modeBox.getSelectedItem().toString();

            if(mode.equals("Credit Card")){
                dynamicPanel.add(lblCard);
                dynamicPanel.add(txtCard);
                dynamicPanel.add(lblCVV);
                dynamicPanel.add(txtCVV);
            }
            else if(mode.equals("UPI")){
                dynamicPanel.add(lblUPI);
                dynamicPanel.add(txtUPI);
            }

            dynamicPanel.revalidate();
            dynamicPanel.repaint();
        });

       
        gbc.gridy++;
        gbc.gridx=0;
        JButton btnBack = new JButton("Back");
        formPanel.add(btnBack,gbc);

        gbc.gridx=1;
        JButton btnPay = new JButton("Pay & Confirm");
        formPanel.add(btnPay,gbc);

        
        btnBack.addActionListener(e -> {
            if(singleProduct){
                new CustomerDetailsPage(productName, productPrice,true);
            } else {
                new CustomerDetailsPage(cartItems);
            }
            dispose();
        });

      
        btnPay.addActionListener(e -> {

            String mode = modeBox.getSelectedItem().toString();

            if(mode.equals("Credit Card")){
                if(txtCard.getText().length()!=16 ||
                        String.valueOf(txtCVV.getPassword()).length()!=3){
                    JOptionPane.showMessageDialog(this,"Invalid Card Details ❌");
                    return;
                }
            }

            if(mode.equals("UPI")){
                if(!txtUPI.getText().contains("@")){
                    JOptionPane.showMessageDialog(this,"Invalid UPI ID ❌");
                    return;
                }
            }

            try {
                Connection con = DBConnection.getConnection();

                String sql = "INSERT INTO orders(customer_name,total_amount,payment_mode) VALUES(?,?,?)";
                PreparedStatement ps = con.prepareStatement(sql);

                ps.setString(1, custName);
                ps.setInt(2, total);
                ps.setString(3, mode);

                ps.executeUpdate();

            } catch(Exception ex){
                ex.printStackTrace();
                JOptionPane.showMessageDialog(this,"Database Error!");
                return;
            }

            JOptionPane.showMessageDialog(this,"Payment Successful ✅");

            new BillPage(
                    custName,
                    custMobile,
                    custAddress,
                    singleProduct ? productName : null,
                    singleProduct ? productPrice : 0,
                    cartItems,
                    mode
            );

            dispose();
        });

        setVisible(true);
    }
}
