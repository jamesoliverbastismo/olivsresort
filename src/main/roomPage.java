package main;

import config.config;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableModel;
import net.proteanit.sql.DbUtils;

public class roomPage extends javax.swing.JInternalFrame {

    
    public roomPage() {
        initComponents();
        displayData();

    // Restriction Logic
    // Siguraduhin na ang config.login_role ay hindi NULL para hindi mag-crash
    if(config.login_role != null && config.login_role.equals("Staff")){
        addBtn.setVisible(false);  
        editBtn.setVisible(false); 
        delBtn.setVisible(false);
    }
    }
    public void displayData() {
    try {
        config conf = new config();
        
        /* Gagamit tayo ng CASE statement:
           I-check natin sa tbl_bookings kung may room ID na ang status ay 'Confirmed' o 'Occupied'.
           Kung meron, 'Occupied' ang ilalabas natin, kung wala, 'Available'.
        */
        String query = "SELECT r_id, r_name, r_type, r_price, " +
                       "CASE WHEN EXISTS (SELECT 1 FROM tbl_bookings WHERE tbl_bookings.r_id = tbl_rooms.r_id AND b_status IN ('Confirmed', 'Occupied')) " +
                       "THEN 'Occupied' ELSE 'Available' END AS r_status " +
                       "FROM tbl_rooms";
        
        ResultSet rs = conf.getData(query);
        DefaultTableModel model = (DefaultTableModel) roomTable.getModel();
        model.setRowCount(0);

        while (rs.next()) {
            model.addRow(new Object[]{
                rs.getString("r_id"),
                rs.getString("r_name"),
                rs.getString("r_type"),
                rs.getString("r_price"),
                rs.getString("r_status") // Lalabas na dito ang 'Occupied' kung may booking
            });
        }
    } catch (SQLException e) {
        System.out.println("Error: " + e.getMessage());
        }
}
    // Sa loob ng roomPage.java
public void restrictStaff() {
    addBtn.setVisible(false);    // Itatago ang Add button
    editBtn.setVisible(false);   // Itatago ang Edit button
    delBtn.setVisible(false); // Itatago ang Delete button
    // Pwede mo ring i-disable na lang kung ayaw mong mawala: btn_add.setEnabled(false);
}

    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        roomTable = new javax.swing.JTable();
        addBtn = new javax.swing.JButton();
        editBtn = new javax.swing.JButton();
        delBtn = new javax.swing.JButton();
        refreshBtn = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        searchField = new javax.swing.JTextField();

        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        roomTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null}
            },
            new String [] {
                "ID", "Room Name", "Type", "Price", "Status"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane1.setViewportView(roomTable);

        getContentPane().add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 40, 800, 630));

        addBtn.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        addBtn.setText("ADD");
        addBtn.setBorder(null);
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

        delBtn.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        delBtn.setText("DELETE");
        delBtn.setBorder(null);
        delBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                delBtnActionPerformed(evt);
            }
        });
        getContentPane().add(delBtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(600, 0, 70, 40));

        refreshBtn.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        refreshBtn.setText("REFRESH");
        refreshBtn.setBorder(null);
        refreshBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                refreshBtnActionPerformed(evt);
            }
        });
        getContentPane().add(refreshBtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(680, 0, 80, 40));

        jLabel1.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("Search:");
        jLabel1.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 2, 60, 30));

        searchField.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        searchField.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                searchFieldActionPerformed(evt);
            }
        });
        searchField.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                searchFieldKeyTyped(evt);
            }
        });
        getContentPane().add(searchField, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 6, 170, 30));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void refreshBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_refreshBtnActionPerformed
    displayData();    }//GEN-LAST:event_refreshBtnActionPerformed

    private void delBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_delBtnActionPerformed
    int rowIndex = roomTable.getSelectedRow();
    if (rowIndex < 0) {
        JOptionPane.showMessageDialog(null, "Please select a room to delete!");
    } else {
        TableModel model = roomTable.getModel();
        Object idValue = model.getValueAt(rowIndex, 0);
        int a = JOptionPane.showConfirmDialog(null, "Are you sure you want to delete Room ID: " + idValue + "?", "Warning", JOptionPane.YES_NO_OPTION);
        
        if (a == JOptionPane.YES_OPTION) {
            config conf = new config();
            // Gamitin ang deleteRecord method mula sa iyong config class
            String sql = "DELETE FROM tbl_rooms WHERE r_id = ?";
            conf.deleteRecord(sql, idValue); 
            
            JOptionPane.showMessageDialog(null, "Deleted Successfully!");
            displayData();
        }
    
        }    }//GEN-LAST:event_delBtnActionPerformed

    private void editBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_editBtnActionPerformed
    int rowIndex = roomTable.getSelectedRow();
        if (rowIndex < 0) {
            JOptionPane.showMessageDialog(null, "Please select a room first!");
        } else {
            TableModel model = roomTable.getModel();
            createRoomForm crf = new createRoomForm();
            
            // Ang mga ito ay mag-eerror kung hindi PUBLIC ang variables sa createRoomForm
            crf.r_id_field.setText("" + model.getValueAt(rowIndex, 0));
            crf.r_name.setText("" + model.getValueAt(rowIndex, 1));
            crf.r_type.setSelectedItem(model.getValueAt(rowIndex, 2).toString());
            crf.r_price.setText("" + model.getValueAt(rowIndex, 3));
            crf.r_status.setSelectedItem(model.getValueAt(rowIndex, 4).toString());

            crf.setVisible(true);
            crf.saveBtn.setText("UPDATE");
        }    }//GEN-LAST:event_editBtnActionPerformed

    private void addBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_addBtnActionPerformed
    createRoomForm crf = new createRoomForm();
    crf.setVisible(true);
    // Kapag pinindot ang add, siguraduhing "SAVE" ang nakasulat
    crf.saveBtn.setText("SAVE");    }//GEN-LAST:event_addBtnActionPerformed

    private void searchFieldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_searchFieldActionPerformed
            
    }//GEN-LAST:event_searchFieldActionPerformed

    private void searchFieldKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_searchFieldKeyTyped
      try {
    config conf = new config();
    // Pansinin ang searchField.getText() sa bawat linya
    String query = "SELECT r_id, r_name, r_type, r_price, r_status FROM tbl_rooms WHERE "
            + "(CAST(r_id AS TEXT) LIKE '%" + searchField.getText() + "%' OR "
            + "r_name LIKE '%" + searchField.getText() + "%' OR "
            + "r_type LIKE '%" + searchField.getText() + "%' OR "
            + "r_price LIKE '%" + searchField.getText() + "%' OR "
            + "r_status LIKE '%" + searchField.getText() + "%') ";
            
    
    ResultSet rs = conf.getData(query);
    
    // Siguraduhin na 'roomTable' talaga ang pangalan ng table mo 
    // (Kung Staff ito, baka staffTable dapat?)
    roomTable.setModel(DbUtils.resultSetToTableModel(rs)); 
    
} catch (SQLException e) {
    System.out.println("Error: " + e.getMessage());
    }
    }//GEN-LAST:event_searchFieldKeyTyped


    // Variables declaration - do not modify//GEN-BEGIN:variables
    public javax.swing.JButton addBtn;
    public javax.swing.JButton delBtn;
    public javax.swing.JButton editBtn;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JButton refreshBtn;
    private javax.swing.JTable roomTable;
    private javax.swing.JTextField searchField;
    // End of variables declaration//GEN-END:variables
}
