package com.mycompany.foreign_trading_system;

public class Dashboard extends javax.swing.JFrame {

    /**
     * Creates new form Dashboard
     */
    public Dashboard() {
        initComponents();
    }

    Dashboard(int userId) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @SuppressWarnings("unchecked")
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jButton1 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        jButton3 = new javax.swing.JButton();
        jButton4 = new javax.swing.JButton();
        jButton5 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 18));
        jLabel1.setForeground(new java.awt.Color(51, 0, 51));
        jLabel1.setText("DASHBOARD");

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 14));
        jLabel2.setForeground(new java.awt.Color(51, 0, 51));
        jLabel2.setText("Welcome, ");

        jButton1.setBackground(new java.awt.Color(0, 0, 0));
        jButton1.setFont(new java.awt.Font("Segoe UI", 3, 18));
        jButton1.setForeground(new java.awt.Color(255, 255, 255));
        jButton1.setText("Currency Exchange");

        jButton2.setBackground(new java.awt.Color(0, 0, 0));
        jButton2.setFont(new java.awt.Font("Segoe UI", 3, 18));
        jButton2.setForeground(new java.awt.Color(255, 255, 255));
        jButton2.setText("Buy / Sell Trade");

        jButton3.setBackground(new java.awt.Color(0, 0, 0));
        jButton3.setFont(new java.awt.Font("Segoe UI", 3, 18));
        jButton3.setForeground(new java.awt.Color(255, 255, 255));
        jButton3.setText("Wallet Balance");

        jButton4.setBackground(new java.awt.Color(0, 0, 0));
        jButton4.setFont(new java.awt.Font("Segoe UI", 3, 18));
        jButton4.setForeground(new java.awt.Color(255, 255, 255));
        jButton4.setText("Transaction History");

        jButton5.setBackground(new java.awt.Color(0, 0, 0));
        jButton5.setFont(new java.awt.Font("Segoe UI", 1, 14));
        jButton5.setForeground(new java.awt.Color(255, 255, 255));
        jButton5.setText("Logout");

        // ================= BUTTON ACTIONS =================

        // Currency Exchange
        jButton1.addActionListener(e -> {
            new Currency_Exchange().setVisible(true);
            this.dispose();
        });

        // Trade
        jButton2.addActionListener(e -> {
            new Trade().setVisible(true);
            this.dispose();
        });

        // Wallet
        jButton3.addActionListener(e -> {
            new Wallet().setVisible(true);
            this.dispose();
        });

        // Transaction
        jButton4.addActionListener(e -> {
            new Transaction("user").setVisible(true);
            this.dispose();
        });

        // Logout
        jButton5.addActionListener(e -> {
            new LoginPage().setVisible(true);
            this.dispose();
        });

        // ================= LAYOUT (UNCHANGED) =================

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);

        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(183)
                .addComponent(jLabel1)
                .addContainerGap(200, Short.MAX_VALUE))
            .addGroup(layout.createSequentialGroup()
                .addGap(117)
                .addComponent(jLabel2)
                .addContainerGap(300, Short.MAX_VALUE))
            .addGroup(layout.createSequentialGroup()
                .addGap(148)
                .addComponent(jButton1)
                .addContainerGap(148, Short.MAX_VALUE))
            .addGroup(layout.createSequentialGroup()
                .addGap(161)
                .addComponent(jButton2)
                .addContainerGap(161, Short.MAX_VALUE))
            .addGroup(layout.createSequentialGroup()
                .addGap(161)
                .addComponent(jButton3)
                .addContainerGap(161, Short.MAX_VALUE))
            .addGroup(layout.createSequentialGroup()
                .addGap(148)
                .addComponent(jButton4)
                .addContainerGap(148, Short.MAX_VALUE))
            .addGroup(layout.createSequentialGroup()
                .addGap(205)
                .addComponent(jButton5)
                .addContainerGap(205, Short.MAX_VALUE))
        );

        layout.setVerticalGroup(
            layout.createSequentialGroup()
                .addGap(21)
                .addComponent(jLabel1)
                .addGap(18)
                .addComponent(jLabel2)
                .addGap(41)
                .addComponent(jButton1)
                .addGap(29)
                .addComponent(jButton2)
                .addGap(24)
                .addComponent(jButton3)
                .addGap(24)
                .addComponent(jButton4)
                .addGap(24)
                .addComponent(jButton5)
                .addContainerGap(30, Short.MAX_VALUE)
        );

        pack();
        setLocationRelativeTo(null);
    }

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> new Dashboard().setVisible(true));
    }

    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JButton jButton4;
    private javax.swing.JButton jButton5;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
}