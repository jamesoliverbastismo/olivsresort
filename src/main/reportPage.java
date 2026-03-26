package main;

import config.config;
import java.sql.ResultSet;
import java.sql.SQLException;
import net.proteanit.sql.DbUtils;


public class reportPage extends javax.swing.JInternalFrame {

   
    public reportPage() {
        initComponents();
        displayReports();
        searchReports("");
    }
    public void displayReports() {
    try {
        config conf = new config();
        // Ginamit ang tamang column names: b_checkin, b_checkout, b_total
        String query = "SELECT b_id AS 'Booking ID', r_id AS 'Room ID', b_checkin AS 'Check In', "
                     + "b_checkout AS 'Check Out', b_total AS 'Amount' "
                     + "FROM tbl_bookings WHERE b_status = 'Completed'";
        
        ResultSet rs = conf.getData(query);
        report_table.setModel(DbUtils.resultSetToTableModel(rs));
        
        // Compute Grand Total gamit ang b_total
       ResultSet rs2 = conf.getData("SELECT SUM(b_total) FROM tbl_bookings WHERE b_status = 'Completed'");
        if(rs2.next()){
        double grandTotal = rs2.getDouble(1);
        total_income.setText("Grand Total Income: ₱ " + String.format("%.2f", grandTotal));
        }
        
    } catch(SQLException e) {
        System.out.println("Error: " + e.getMessage());
    }
}
    public void searchReports(String id) {
    try {
        config conf = new config();
        // Ginamit ang CAST(b_id AS TEXT) para gumana ang search sa numbers
        String query = "SELECT b_id AS 'Booking ID', r_id AS 'Room ID', b_checkin AS 'Check In', "
                     + "b_checkout AS 'Check Out', b_total AS 'Amount' "
                     + "FROM tbl_bookings WHERE b_status = 'Completed' AND CAST(b_id AS TEXT) LIKE '%" + id + "%'";
        
        ResultSet rs = conf.getData(query);
        report_table.setModel(DbUtils.resultSetToTableModel(rs));
        
    } catch(SQLException e) {
        System.out.println("Search Error: " + e.getMessage());
    
    }
}

    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        report_table = new javax.swing.JTable();
        total_income = new javax.swing.JLabel();
        jButton1 = new javax.swing.JButton();
        search_field = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();

        setClosable(true);
        setMaximizable(true);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 20)); // NOI18N
        jLabel1.setText("TRANSACTION REPORTS");
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(310, 10, -1, 30));

        report_table.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane1.setViewportView(report_table);

        getContentPane().add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 80, 820, 540));
        getContentPane().add(total_income, new org.netbeans.lib.awtextra.AbsoluteConstraints(310, 630, 310, 30));

        jButton1.setText("PRINT");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });
        getContentPane().add(jButton1, new org.netbeans.lib.awtextra.AbsoluteConstraints(700, 30, -1, -1));

        search_field.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                search_fieldKeyTyped(evt);
            }
        });
        getContentPane().add(search_field, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 20, 50, -1));

        jLabel2.setText("Search Booking ID:");
        getContentPane().add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 20, -1, -1));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
try {
    report_table.print();
} catch (java.awt.print.PrinterException e) {
    System.err.format("Cannot print %s%n", e.getMessage());
}    }//GEN-LAST:event_jButton1ActionPerformed

    private void search_fieldKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_search_fieldKeyTyped
    searchReports(search_field.getText());
    }//GEN-LAST:event_search_fieldKeyTyped


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButton1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable report_table;
    private javax.swing.JTextField search_field;
    private javax.swing.JLabel total_income;
    // End of variables declaration//GEN-END:variables
}
