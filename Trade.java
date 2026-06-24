/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package com.mycompany.foreign_trading_system;
import com.mycompany.foreign_trading_system.Session;

import java.sql.*;
import java.net.*;
import java.io.*;
import org.json.JSONObject;
import javax.swing.JOptionPane;

public class Trade extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(Trade.class.getName());
    Connection conn;
    /**
     * Creates new form Trade
     */
    public Trade() {
    initComponents();
    connectDB();        // ADD
    loadData();         // ADD
}

    private void connectDB() {
    try {
        Class.forName("org.sqlite.JDBC");
        conn = DriverManager.getConnection("jdbc:sqlite:D:\\Foreign_Trading_System\\Tradingdb.db");
    } catch (Exception e) {
        e.printStackTrace();
    }
}
    
     private void loadData() {

    // Trade Types
    jComboBox1.addItem("BUY");
    jComboBox1.addItem("SELL");

    // Currencies
    String[] currencies = {"USD","INR","EUR","GBP","JPY","AUD","CAD"};

    for (String c : currencies) {
        jComboBox2.addItem(c);
    }
}
     
    private double getRate(String from, String to) {
    try {
        String urlStr = "https://api.exchangerate-api.com/v4/latest/" + from;

        URL url = new URL(urlStr);
        HttpURLConnection con = (HttpURLConnection) url.openConnection();
        con.setRequestMethod("GET");

        BufferedReader in = new BufferedReader(
                new InputStreamReader(con.getInputStream()));

        String inputLine;
        StringBuilder content = new StringBuilder();

        while ((inputLine = in.readLine()) != null) {
            content.append(inputLine);
        }
        in.close();

        JSONObject obj = new JSONObject(content.toString());

        return obj.getJSONObject("rates").getDouble(to);

    } catch (Exception e) {
        e.printStackTrace();
    }
    return 0;
}
    
    private void saveTrade(String type, String currency, double amount, double rate) {

    try {
        double converted = amount * rate;

        // 1️⃣ Save into trade_orders
        String sql = "INSERT INTO trade_orders (user_id, trade_type, from_currency, to_currency, amount, rate, status, created_at) VALUES (?, ?, ?, ?, ?, ?, ?, datetime('now'))";

        PreparedStatement pst = conn.prepareStatement(sql);

        pst.setInt(1, Session.userId);   // ✅ USER ID
        pst.setString(2, type);
        pst.setString(3, currency);
        pst.setString(4, "INR");
        pst.setDouble(5, amount);
        pst.setDouble(6, rate);
        pst.setString(7, "SUCCESS");

        pst.executeUpdate();

        // 2️⃣ Save into transactions table
        String transSql = "INSERT INTO transactions (user_ID, from_currency, to_currency, amount, converted_amount, transaction_date) VALUES (?, ?, ?, ?, ?, datetime('now'))";

        PreparedStatement pst2 = conn.prepareStatement(transSql);

        pst2.setInt(1, Session.userId);
        pst2.setString(2, currency);
        pst2.setString(3, "INR");
        pst2.setDouble(4, amount);
        pst2.setDouble(5, converted);

        pst2.executeUpdate();

        // 3️⃣ UPDATE WALLET
        updateWallet(type, currency, amount, converted);

    } catch (Exception e) {
        e.printStackTrace();
    }
}
    
    private void updateWallet(String type, String currency, double amount, double converted) {

    try {
        if (type.equals("BUY")) {

            // Add foreign currency
            String sql1 = "UPDATE wallet SET balance = balance + ? WHERE user_id=? AND currency=?";
            PreparedStatement pst1 = conn.prepareStatement(sql1);
            pst1.setDouble(1, amount);
            pst1.setInt(2, Session.userId);
            pst1.setString(3, currency);
            pst1.executeUpdate();

            // Deduct INR
            String sql2 = "UPDATE wallet SET balance = balance - ? WHERE user_id=? AND currency='INR'";
            PreparedStatement pst2 = conn.prepareStatement(sql2);
            pst2.setDouble(1, converted);
            pst2.setInt(2, Session.userId);
            pst2.executeUpdate();

        } else { // SELL

            // Deduct foreign currency
            String sql1 = "UPDATE wallet SET balance = balance - ? WHERE user_id=? AND currency=?";
            PreparedStatement pst1 = conn.prepareStatement(sql1);
            pst1.setDouble(1, amount);
            pst1.setInt(2, Session.userId);
            pst1.setString(3, currency);
            pst1.executeUpdate();

            // Add INR
            String sql2 = "UPDATE wallet SET balance = balance + ? WHERE user_id=? AND currency='INR'";
            PreparedStatement pst2 = conn.prepareStatement(sql2);
            pst2.setDouble(1, converted);
            pst2.setInt(2, Session.userId);
            pst2.executeUpdate();
        }

    } catch (Exception e) {
        e.printStackTrace();
    }
}

    
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jComboBox1 = new javax.swing.JComboBox<>();
        jComboBox2 = new javax.swing.JComboBox<>();
        jLabel4 = new javax.swing.JLabel();
        jTextField1 = new javax.swing.JTextField();
        jButton1 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(51, 0, 0));
        jLabel1.setText("TRADE PAGE");

        jLabel2.setFont(new java.awt.Font("Segoe UI", 3, 14)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(51, 0, 51));
        jLabel2.setText("Trade Type");

        jLabel3.setFont(new java.awt.Font("Segoe UI", 3, 14)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(51, 0, 51));
        jLabel3.setText("Currency");

        jComboBox1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jComboBox1.addActionListener(this::jComboBox1ActionPerformed);

        jComboBox2.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jComboBox2.addActionListener(this::jComboBox2ActionPerformed);

        jLabel4.setFont(new java.awt.Font("Segoe UI", 3, 14)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(51, 0, 51));
        jLabel4.setText("Amount");

        jTextField1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jTextField1.addActionListener(this::jTextField1ActionPerformed);

        jButton1.setBackground(new java.awt.Color(0, 0, 0));
        jButton1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jButton1.setForeground(new java.awt.Color(255, 255, 255));
        jButton1.setText("Execute Trade");
        jButton1.addActionListener(this::jButton1ActionPerformed);

        jButton2.setBackground(new java.awt.Color(0, 0, 0));
        jButton2.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jButton2.setForeground(new java.awt.Color(255, 255, 255));
        jButton2.setText("back");
        jButton2.addActionListener(this::jButton2ActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(150, 150, 150)
                        .addComponent(jLabel1))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(103, 103, 103)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel3)
                            .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 85, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel4))
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addGap(54, 54, 54)
                                .addComponent(jComboBox1, javax.swing.GroupLayout.PREFERRED_SIZE, 87, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                .addGap(53, 53, 53)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jComboBox2, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 88, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jTextField1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 87, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(145, 145, 145)
                        .addComponent(jButton1))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(171, 171, 171)
                        .addComponent(jButton2)))
                .addContainerGap(88, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(22, 22, 22)
                .addComponent(jLabel1)
                .addGap(40, 40, 40)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(jComboBox1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(29, 29, 29)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jComboBox2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel3))
                .addGap(27, 27, 27)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(28, 28, 28)
                .addComponent(jButton1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jButton2)
                .addContainerGap(20, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        try {
        if (jTextField1.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Enter Amount");
            return;
        }

        String type = jComboBox1.getSelectedItem().toString();
        String currency = jComboBox2.getSelectedItem().toString();

        double amount = Double.parseDouble(jTextField1.getText());

        double rate = getRate(currency, "INR");

        if (rate == 0) {
            JOptionPane.showMessageDialog(this, "API Error / No Internet");
            return;
        }

        double result = amount * rate;

        JOptionPane.showMessageDialog(this,
                "Trade Successful!\nConverted Amount: " + result);

        saveTrade(type, currency, amount, rate);

    } catch (Exception e) {
        JOptionPane.showMessageDialog(this, "Enter valid number");
    }
    }//GEN-LAST:event_jButton1ActionPerformed

    private void jComboBox1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jComboBox1ActionPerformed
        jTextField1.requestFocus();
    }//GEN-LAST:event_jComboBox1ActionPerformed

    private void jComboBox2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jComboBox2ActionPerformed
        jTextField1.requestFocus();
    }//GEN-LAST:event_jComboBox2ActionPerformed

    private void jTextField1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextField1ActionPerformed
        jButton1.doClick();
    }//GEN-LAST:event_jTextField1ActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
         new Dashboard().setVisible(true); // open dashboard
         this.dispose();
    }//GEN-LAST:event_jButton2ActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
    try {
        for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
            if ("Nimbus".equals(info.getName())) {
                javax.swing.UIManager.setLookAndFeel(info.getClassName());
                break;
            }
        }
    } catch (Exception ex) {
        logger.log(java.util.logging.Level.SEVERE, null, ex);
    }

    java.awt.EventQueue.invokeLater(new Runnable() {
        public void run() {
            new Trade().setVisible(true);
        }
    });
}
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JComboBox<String> jComboBox1;
    private javax.swing.JComboBox<String> jComboBox2;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JTextField jTextField1;
    // End of variables declaration//GEN-END:variables



  
}
