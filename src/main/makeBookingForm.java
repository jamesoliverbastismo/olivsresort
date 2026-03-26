package main;

import config.Session; // Siguraduhin na import ito para sa staffId
import config.config;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.concurrent.TimeUnit;
import javax.swing.JOptionPane;

/**
 *
 * @author james
 */
public class makeBookingForm extends javax.swing.JFrame {
    public int selectedRoomId = 0;
    public double selectedRoomPrice = 0;
 
    public makeBookingForm() {
       initComponents();
       this.setLocationRelativeTo(null);
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        btn_confirm = new javax.swing.JButton();
        cancelBtn = new javax.swing.JButton();
        jPanel1 = new javax.swing.JPanel();
        jLabel6 = new javax.swing.JLabel();
        txt_guestId = new javax.swing.JTextField();
        txt_guestName = new javax.swing.JTextField();
        btn_searchGuest = new javax.swing.JButton();
        txt_checkin = new javax.swing.JTextField();
        txt_checkout = new javax.swing.JTextField();
        jTextField1 = new javax.swing.JTextField();
        jButton1 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowActivated(java.awt.event.WindowEvent evt) {
                formWindowActivated(evt);
            }
        });
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        btn_confirm.setText("CONFIRM");
        btn_confirm.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_confirmActionPerformed(evt);
            }
        });
        getContentPane().add(btn_confirm, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 420, -1, -1));

        cancelBtn.setText("CANCEL");
        cancelBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cancelBtnActionPerformed(evt);
            }
        });
        getContentPane().add(cancelBtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(270, 420, -1, -1));

        jPanel1.setBackground(new java.awt.Color(0, 51, 102));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel6.setFont(new java.awt.Font("Segoe UI", 1, 28)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(255, 255, 255));
        jLabel6.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel6.setText("BOOKING FORM");
        jPanel1.add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 260, -1));

        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 30, 260, 40));

        txt_guestId.setEditable(false);
        getContentPane().add(txt_guestId, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 130, 40, -1));

        txt_guestName.setEditable(false);
        getContentPane().add(txt_guestName, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 180, 170, 30));

        btn_searchGuest.setText("Search");
        btn_searchGuest.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_searchGuestActionPerformed(evt);
            }
        });
        getContentPane().add(btn_searchGuest, new org.netbeans.lib.awtextra.AbsoluteConstraints(310, 180, -1, -1));

        txt_checkin.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        txt_checkin.setText("YYYY-MM-DD");
        getContentPane().add(txt_checkin, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 290, 170, 30));

        txt_checkout.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        txt_checkout.setText("YYYY-MM-DD");
        getContentPane().add(txt_checkout, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 350, 170, -1));

        jTextField1.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        getContentPane().add(jTextField1, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 240, 170, -1));

        jButton1.setText("Select Room");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });
        getContentPane().add(jButton1, new org.netbeans.lib.awtextra.AbsoluteConstraints(310, 230, -1, -1));

        pack();
    }// </editor-fold>//GEN-END:initComponents
   
    private void btn_confirmActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_confirmActionPerformed
       String gId = txt_guestId.getText();
    String cInStr = txt_checkin.getText();
    String cOutStr = txt_checkout.getText();

    // 1. Validation
    if (gId.isEmpty() || selectedRoomId == 0 || cInStr.equals("YYYY-MM-DD") || cOutStr.equals("YYYY-MM-DD")) {
        JOptionPane.showMessageDialog(this, "Please select Guest, Room, and enter valid dates!", "Validation Error", JOptionPane.ERROR_MESSAGE);
        return;
    }

    try {
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
        dateFormat.setLenient(false); // Para masiguro na valid ang date format

        // I-convert ang text mula sa JTextField papuntang Date objects
        java.util.Date d1 = dateFormat.parse(cInStr);
        java.util.Date d2 = dateFormat.parse(cOutStr);

        // Compute difference
        long diffInMillies = Math.abs(d2.getTime() - d1.getTime());
        long diffDays = TimeUnit.DAYS.convert(diffInMillies, TimeUnit.MILLISECONDS);

        if (diffDays <= 0) diffDays = 1; // Minimum 1 day charge

        double finalTotal = diffDays * selectedRoomPrice;

        // 2. Database Insert
        config conf = new config();
        String bookingSql = "INSERT INTO tbl_bookings (u_id, r_id, b_checkin, b_checkout, b_total, b_status, staff_id) "
                           + "VALUES (?, ?, ?, ?, ?, 'Confirmed', ?)";

        try (Connection conn = config.connectDB();
             PreparedStatement pstmt = conn.prepareStatement(bookingSql)) {
            
            pstmt.setInt(1, Integer.parseInt(gId));
            pstmt.setInt(2, selectedRoomId);
            pstmt.setString(3, cInStr);
            pstmt.setString(4, cOutStr);
            pstmt.setDouble(5, finalTotal); 
            pstmt.setInt(6, Session.u_id); 

            int result = pstmt.executeUpdate();
            
            if (result > 0) {
                conf.updateRecord("UPDATE tbl_rooms SET r_status = 'Occupied' WHERE r_id = " + selectedRoomId);
                JOptionPane.showMessageDialog(this, "Booking Successful!\nDays: " + diffDays + "\nTotal: ₱" + finalTotal);
                this.dispose();
            }
        }
    } catch (java.text.ParseException e) {
        JOptionPane.showMessageDialog(this, "Invalid Date Format! YYYY-MM-DD (e.g. 2026-02-09)");
    } catch (SQLException e) {
        JOptionPane.showMessageDialog(this, "Database Error: " + e.getMessage());
    }
    
    }//GEN-LAST:event_btn_confirmActionPerformed

    private void cancelBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cancelBtnActionPerformed
    this.dispose();    }//GEN-LAST:event_cancelBtnActionPerformed

    private void btn_searchGuestActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_searchGuestActionPerformed
      guestSelector gs = new guestSelector(new javax.swing.JFrame(), true);
        gs.setVisible(true);
        
        // Kapag may napiling guest sa guestSelector form
        if (gs.selectedID != 0) {
            txt_guestId.setText(String.valueOf(gs.selectedID));
            txt_guestName.setText(gs.selectedName);
        }
    }//GEN-LAST:event_btn_searchGuestActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
       roomSelector rs = new roomSelector(new javax.swing.JFrame(), true);
    rs.setVisible(true); // Lalabas ang listahan ng rooms

    if (rs.selectedID != 0) {
        // I-save ang mga data mula sa selector papunta sa booking form
        this.selectedRoomId = rs.selectedID; 
        this.selectedRoomPrice = rs.selectedPrice;
        jTextField1.setText(rs.selectedName); // Ipapakita ang pangalan sa screen
    }
    }//GEN-LAST:event_jButton1ActionPerformed

    private void formWindowActivated(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowActivated
        if (Session.u_fullname == null || Session.u_fullname.trim().isEmpty()) {
        JOptionPane.showMessageDialog(this, "Access Denied! Please login first.", "Security Alert", JOptionPane.ERROR_MESSAGE);
        new login().setVisible(true);
        this.dispose();
        }
    }//GEN-LAST:event_formWindowActivated

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(makeBookingForm.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(makeBookingForm.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(makeBookingForm.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(makeBookingForm.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new makeBookingForm().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btn_confirm;
    private javax.swing.JButton btn_searchGuest;
    private javax.swing.JButton cancelBtn;
    private javax.swing.JButton jButton1;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JTextField jTextField1;
    private javax.swing.JTextField txt_checkin;
    private javax.swing.JTextField txt_checkout;
    private javax.swing.JTextField txt_guestId;
    private javax.swing.JTextField txt_guestName;
    // End of variables declaration//GEN-END:variables
}
