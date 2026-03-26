package main;

import config.config;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableModel;
import net.proteanit.sql.DbUtils;


public class userPage extends javax.swing.JInternalFrame {

    public userPage() {
        initComponents();
        displayData();
    }
    public void displayData() {
    config conf = new config();
    // Gumawa ng variables sa labas para ma-access sa 'finally' block
    java.sql.Connection conn = null;
    java.sql.Statement stmt = null;
    ResultSet rs = null;

    try {
        conn = conf.connectDB(); // Manually connect para ma-close natin later
        stmt = conn.createStatement();
        rs = stmt.executeQuery("SELECT u_id, u_fullname, u_username, u_status FROM tbl_accounts");

        DefaultTableModel model = (DefaultTableModel) jTable1.getModel();
        model.setRowCount(0);

        while (rs.next()) {
            model.addRow(new Object[]{
                rs.getString("u_id"),
                rs.getString("u_fullname"),
                rs.getString("u_username"),
                rs.getString("u_status")
            });
        }
    } catch (SQLException e) {
        System.out.println("Error: " + e.getMessage());
    } finally {
        try {
            if (rs != null) rs.close();
            if (stmt != null) stmt.close();
            if (conn != null) conn.close();
        } catch (SQLException ex) {
            System.out.println("Closing Error: " + ex.getMessage());
        }
    }
}

    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        addBtn = new javax.swing.JButton();
        editBtn = new javax.swing.JButton();
        refreshBtn = new javax.swing.JButton();
        deleteBtn = new javax.swing.JButton();
        search = new javax.swing.JTextField();
        jLabel1 = new javax.swing.JLabel();

        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "User ID", "Full Name", "Username", "Status"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jTable1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jTable1MouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(jTable1);

        getContentPane().add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 40, 770, 630));

        addBtn.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        addBtn.setText("ADD");
        addBtn.setBorder(null);
        addBtn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                addBtnMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                addBtnMouseEntered(evt);
            }
        });
        addBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                addBtnActionPerformed(evt);
            }
        });
        getContentPane().add(addBtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 0, 50, 40));

        editBtn.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        editBtn.setText("EDIT");
        editBtn.setBorder(null);
        editBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                editBtnActionPerformed(evt);
            }
        });
        getContentPane().add(editBtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(540, 0, 50, 40));

        refreshBtn.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        refreshBtn.setText("REFRESH");
        refreshBtn.setBorder(null);
        refreshBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                refreshBtnActionPerformed(evt);
            }
        });
        getContentPane().add(refreshBtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(680, 0, 80, 40));

        deleteBtn.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        deleteBtn.setText("DELETE");
        deleteBtn.setBorder(null);
        deleteBtn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                deleteBtnMouseClicked(evt);
            }
        });
        deleteBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                deleteBtnActionPerformed(evt);
            }
        });
        getContentPane().add(deleteBtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(600, 0, 70, 40));

        search.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        search.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                searchActionPerformed(evt);
            }
        });
        search.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                searchKeyTyped(evt);
            }
        });
        getContentPane().add(search, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 10, 180, -1));

        jLabel1.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("Search:");
        jLabel1.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                jLabel1KeyReleased(evt);
            }
        });
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 10, -1, -1));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void addBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_addBtnActionPerformed
        createUserForm cf = new createUserForm();
        cf.setVisible(true);
    }//GEN-LAST:event_addBtnActionPerformed

    private void addBtnMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_addBtnMouseEntered

    }//GEN-LAST:event_addBtnMouseEntered

    private void addBtnMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_addBtnMouseClicked
       
    }//GEN-LAST:event_addBtnMouseClicked

    private void refreshBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_refreshBtnActionPerformed
    displayData();
    }//GEN-LAST:event_refreshBtnActionPerformed

    private void jTable1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jTable1MouseClicked
       

    }//GEN-LAST:event_jTable1MouseClicked

    private void editBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_editBtnActionPerformed
      int rowIndex = jTable1.getSelectedRow();
        if (rowIndex < 0) {
            JOptionPane.showMessageDialog(null, "Please Select an Account first!");
        } else {
            TableModel model = jTable1.getModel();
            createUserForm crf = new createUserForm();
            
            // I-pasa ang data sa form fields
            crf.id.setText("" + model.getValueAt(rowIndex, 0));
            crf.fn.setText("" + model.getValueAt(rowIndex, 1));
            crf.un.setText("" + model.getValueAt(rowIndex, 2));
            crf.ss.setSelectedItem(model.getValueAt(rowIndex, 3).toString());
            
            crf.setVisible(true); 
            crf.saveBtn.setText("UPDATE"); // Binabago ang text ng button para sa update logic
        }

    }//GEN-LAST:event_editBtnActionPerformed

    private void deleteBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_deleteBtnActionPerformed
    int rowIndex = jTable1.getSelectedRow();

    if (rowIndex < 0) {
        JOptionPane.showMessageDialog(null, "Please select an account to delete!");
    } else {
        TableModel model = jTable1.getModel();
        Object idValue = model.getValueAt(rowIndex, 0); 
        
        int a = JOptionPane.showConfirmDialog(null, "Are you sure you want to delete ID: " + idValue + "?", "Warning", JOptionPane.YES_NO_OPTION);
        
        if (a == JOptionPane.YES_OPTION) {
            config conf = new config();
            String sql = "DELETE FROM tbl_accounts WHERE u_id = ?";
            conf.addRecord(sql, idValue); // Buburahin na sa database
            
            JOptionPane.showMessageDialog(null, "Deleted Successfully!");
            displayData(); // Refresh ang table
        }
    }
    }//GEN-LAST:event_deleteBtnActionPerformed

    private void deleteBtnMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_deleteBtnMouseClicked
  
      }//GEN-LAST:event_deleteBtnMouseClicked

    private void jLabel1KeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_jLabel1KeyReleased
    config conf = new config();
    try {
        // SQL query gamit ang LIKE para mahanap ang kahit anong match sa ID, Fullname, o Username
        String query = "SELECT * FROM tbl_accounts WHERE u_id LIKE '%"+search.getText()+"%' "
                     + "OR u_fullname LIKE '%"+search.getText()+"%' "
                     + "OR u_username LIKE '%"+search.getText()+"%'";
        
        ResultSet rs = conf.getData(query);
        DefaultTableModel model = (DefaultTableModel) jTable1.getModel();
        model.setRowCount(0); // I-clear ang table bago ilagay ang filtered data
        
        while(rs.next()){
            model.addRow(new Object[]{
                rs.getString("u_id"), 
                rs.getString("u_fullname"), 
                rs.getString("u_username"),
                rs.getString("u_status")
            });
        }
    } catch(SQLException e) {
        System.out.println("Search Error: " + e.getMessage());
    }
    }//GEN-LAST:event_jLabel1KeyReleased

    private void searchActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_searchActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_searchActionPerformed

    private void searchKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_searchKeyTyped
      try {
        config conf = new config();
        // Ang query na ito ay titingin sa lahat ng columns base sa tinype mo
        String query = "SELECT u_id, u_fullname, u_username, u_status FROM tbl_accounts WHERE "
        + "CAST(u_id AS TEXT) LIKE '%" + search.getText() + "%' OR "  // Eto ang solusyon
        + "u_fullname LIKE '%" + search.getText() + "%' OR "
        + "u_username LIKE '%" + search.getText() + "%' OR "
        + "u_status LIKE '%" + search.getText() + "%'";
        
        ResultSet rs = conf.getData(query);
        // I-update ang model ng iyong table (siguraduhin na 'userTable' ang variable name ng table mo)
        jTable1.setModel(DbUtils.resultSetToTableModel(rs)); 
        
    } catch (SQLException e) {
        System.out.println("Search Error: " + e.getMessage());
    }
    }//GEN-LAST:event_searchKeyTyped


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton addBtn;
    private javax.swing.JButton deleteBtn;
    private javax.swing.JButton editBtn;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTable1;
    private javax.swing.JButton refreshBtn;
    private javax.swing.JTextField search;
    // End of variables declaration//GEN-END:variables
}
