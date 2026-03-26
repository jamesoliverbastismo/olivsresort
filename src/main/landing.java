package main;


import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.awt.geom.Ellipse2D;
import config.Session;
import config.config;
import java.awt.Image;
import java.awt.RenderingHints;
import java.io.File;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.Date;
import javax.imageio.ImageIO;
import javax.swing.ImageIcon;
import javax.swing.JOptionPane;
import javax.swing.Timer;


public class landing extends javax.swing.JFrame {
  
    public landing() {
        initComponents();
        setCustomBackground();
        this.setLocationRelativeTo(null);
        main_desktop.setBackground(new java.awt.Color(245, 245, 245));
        showDate(); 
   }
    public void displayStatistics() {
    try {
            config conf = new config();
            
            ResultSet rs1 = conf.getData("SELECT COUNT(*) FROM tbl_accounts");
            if(rs1.next()) acc_count.setText(String.valueOf(rs1.getInt(1)));
            
            ResultSet rs2 = conf.getData("SELECT COUNT(*) FROM tbl_rooms WHERE r_status = 'Available'");
            if(rs2.next()) rooms_avail.setText(String.valueOf(rs2.getInt(1))); 
            
            ResultSet rs3 = conf.getData("SELECT COUNT(*) FROM tbl_rooms WHERE r_status = 'Occupied'");
            if(rs3.next()) rooms_occ.setText(String.valueOf(rs3.getInt(1))); 
            
            ResultSet rs4 = conf.getData("SELECT SUM(b_total) FROM tbl_bookings WHERE b_status = 'Completed'");
            if(rs4.next()) {
                double total = rs4.getDouble(1);
                total_earn.setText("₱" + String.format("%.2f", total));
            }
        } catch(SQLException e) {
            System.out.println("Dashboard Error: " + e.getMessage());
        }
    }
    public void showDate() {
   Timer timer = new Timer(1000, e -> {
            Date d = new Date();
            SimpleDateFormat s = new SimpleDateFormat("MMMM dd, yyyy | hh:mm:ss a");
            if(date_time != null) {
                date_time.setText(s.format(d));
            }
        });
        timer.start();
    }
    public void countUsers() {
        try {
            config conf = new config();
            ResultSet rs = conf.getData("SELECT COUNT(*) FROM tbl_accounts");
            if(rs.next()){
                int count = rs.getInt(1);
                acc_count.setText("" + count);
            }
        } catch(SQLException e) {
            System.out.println("Count Error: " + e.getMessage());
        }
    }
    public void checkRole(String role) {
    if (role.equalsIgnoreCase("Staff")) {
        jButton4.setVisible(false); 
        jButton5.setVisible(false);
        jPanel6.setVisible(false);   
        jLabel9.setVisible(false);         
        jLabel8.setText("STAFF DASHBOARD");
        
    } else {
        jButton4.setVisible(true);
        jButton5.setVisible(true);
        jPanel6.setVisible(true);
        jLabel9.setVisible(true);
        jLabel8.setText("ADMIN DASHBOARD");
    }
}
    public void displayHeaderProfile() {
    if (user_icon == null) return; 

        if (Session.image != null && !Session.image.isEmpty()) {
            try {
                File imgFile = new File(Session.image);
                if (imgFile.exists()) {
                    BufferedImage master = ImageIO.read(imgFile);
                    
                    int diameter = Math.min(master.getWidth(), master.getHeight());
                    BufferedImage masked = new BufferedImage(diameter, diameter, BufferedImage.TYPE_INT_ARGB);
                    Graphics2D g2d = masked.createGraphics();
                    g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                    g2d.setClip(new Ellipse2D.Double(0, 0, diameter, diameter));
                    g2d.drawImage(master, 0, 0, null);
                    g2d.dispose();
                    Image scaled = masked.getScaledInstance(60, 60, Image.SCALE_SMOOTH);
                    user_icon.setIcon(new ImageIcon(scaled));
                } else {
                    System.out.println("Header image file not found.");
                }
            } catch (Exception e) {
                System.out.println("Header Profile Error: " + e.getMessage());
            }
        }
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel2 = new javax.swing.JPanel();
        jButton3 = new javax.swing.JButton();
        jButton4 = new javax.swing.JButton();
        jButton5 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        jLabel2 = new javax.swing.JLabel();
        roombtn = new javax.swing.JButton();
        main_desktop = new javax.swing.JDesktopPane();
        jPanel3 = new javax.swing.JPanel();
        jLabel8 = new javax.swing.JLabel();
        user_icon = new javax.swing.JLabel();
        nm = new javax.swing.JLabel();
        date_time = new javax.swing.JLabel();
        tp = new javax.swing.JLabel();
        jPanel1 = new javax.swing.JPanel();
        jLabel3 = new javax.swing.JLabel();
        acc_count = new javax.swing.JLabel();
        jPanel4 = new javax.swing.JPanel();
        rooms_avail = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        jPanel5 = new javax.swing.JPanel();
        rooms_occ = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jPanel6 = new javax.swing.JPanel();
        jLabel6 = new javax.swing.JLabel();
        total_earn = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setBackground(new java.awt.Color(255, 255, 255));
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowActivated(java.awt.event.WindowEvent evt) {
                formWindowActivated(evt);
            }
        });
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel2.setBackground(new java.awt.Color(0, 51, 102));
        jPanel2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jButton3.setBackground(new java.awt.Color(0, 51, 102));
        jButton3.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jButton3.setForeground(new java.awt.Color(255, 255, 255));
        jButton3.setText("Dashboard");
        jButton3.setBorder(null);
        jButton3.setMargin(new java.awt.Insets(2, 20, 2, 14));
        jButton3.setPreferredSize(new java.awt.Dimension(220, 50));
        jButton3.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                jButton3MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                jButton3MouseExited(evt);
            }
        });
        jButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton3ActionPerformed(evt);
            }
        });
        jPanel2.add(jButton3, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 190, 160, 50));

        jButton4.setBackground(new java.awt.Color(0, 51, 102));
        jButton4.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jButton4.setForeground(new java.awt.Color(255, 255, 255));
        jButton4.setText("Manage Users");
        jButton4.setBorder(null);
        jButton4.setHideActionText(true);
        jButton4.setMargin(new java.awt.Insets(2, 20, 2, 14));
        jButton4.setPreferredSize(new java.awt.Dimension(220, 50));
        jButton4.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                jButton4MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                jButton4MouseExited(evt);
            }
        });
        jButton4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton4ActionPerformed(evt);
            }
        });
        jPanel2.add(jButton4, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 280, 160, 50));

        jButton5.setBackground(new java.awt.Color(0, 51, 102));
        jButton5.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jButton5.setForeground(new java.awt.Color(255, 255, 255));
        jButton5.setText("Reports");
        jButton5.setBorder(null);
        jButton5.setMargin(new java.awt.Insets(2, 20, 2, 14));
        jButton5.setPreferredSize(new java.awt.Dimension(220, 50));
        jButton5.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                jButton5MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                jButton5MouseExited(evt);
            }
        });
        jButton5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton5ActionPerformed(evt);
            }
        });
        jPanel2.add(jButton5, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 460, 160, -1));

        jButton2.setBackground(new java.awt.Color(0, 51, 102));
        jButton2.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jButton2.setForeground(new java.awt.Color(255, 255, 255));
        jButton2.setText("Logout");
        jButton2.setBorder(null);
        jButton2.setMargin(new java.awt.Insets(2, 20, 2, 14));
        jButton2.setPreferredSize(new java.awt.Dimension(220, 50));
        jButton2.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                jButton2MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                jButton2MouseExited(evt);
            }
        });
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });
        jPanel2.add(jButton2, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 610, 160, 50));

        jLabel2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/image/resort.png"))); // NOI18N
        jPanel2.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 10, 170, 160));

        roombtn.setBackground(new java.awt.Color(0, 51, 102));
        roombtn.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        roombtn.setForeground(new java.awt.Color(255, 255, 255));
        roombtn.setText("Rooms");
        roombtn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                roombtnMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                roombtnMouseExited(evt);
            }
        });
        roombtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                roombtnActionPerformed(evt);
            }
        });
        jPanel2.add(roombtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 370, 160, 50));

        getContentPane().add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 200, 690));

        main_desktop.setBackground(java.awt.Color.lightGray);

        jPanel3.setBackground(new java.awt.Color(255, 255, 255));
        jPanel3.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel8.setFont(new java.awt.Font("Segoe UI", 1, 36)); // NOI18N
        jLabel8.setForeground(new java.awt.Color(0, 51, 102));
        jLabel8.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel8.setText("ADMIN DASHBOARD");
        jPanel3.add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(210, 50, 380, 80));

        user_icon.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        user_icon.setIcon(new javax.swing.ImageIcon(getClass().getResource("/image/person-icon.png"))); // NOI18N
        user_icon.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        user_icon.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                user_iconMouseClicked(evt);
            }
        });
        jPanel3.add(user_icon, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 0, 80, 80));

        nm.setFont(new java.awt.Font("Segoe UI", 0, 12)); // NOI18N
        nm.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jPanel3.add(nm, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 80, 140, 30));
        jPanel3.add(date_time, new org.netbeans.lib.awtextra.AbsoluteConstraints(570, 10, 210, 40));

        tp.setFont(new java.awt.Font("Segoe UI", 0, 12)); // NOI18N
        tp.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jPanel3.add(tp, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 110, 140, 30));

        main_desktop.add(jPanel3);
        jPanel3.setBounds(0, 0, 780, 170);

        jPanel1.setBackground(new java.awt.Color(135, 206, 235));
        jPanel1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(204, 204, 204)));
        jPanel1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jPanel1MouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                jPanel1MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                jPanel1MouseExited(evt);
            }
        });
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel3.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(255, 255, 255));
        jLabel3.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel3.setText("TOTAL ACCOUNTS");
        jPanel1.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 20, -1, -1));

        acc_count.setFont(new java.awt.Font("Segoe UI", 1, 38)); // NOI18N
        acc_count.setForeground(new java.awt.Color(255, 255, 255));
        acc_count.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        acc_count.setText("0");
        jPanel1.add(acc_count, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 50, -1, -1));

        main_desktop.add(jPanel1);
        jPanel1.setBounds(140, 240, 180, 120);

        jPanel4.setBackground(new java.awt.Color(102, 255, 102));
        jPanel4.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(204, 204, 204)));
        jPanel4.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jPanel4MouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                jPanel4MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                jPanel4MouseExited(evt);
            }
        });
        jPanel4.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        rooms_avail.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        rooms_avail.setIcon(new javax.swing.ImageIcon(getClass().getResource("/image/single-bed (2).png"))); // NOI18N
        jPanel4.add(rooms_avail, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 70, 70, 30));

        jLabel11.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel11.setForeground(new java.awt.Color(255, 255, 255));
        jLabel11.setText("AVAILABLE ROOMS");
        jPanel4.add(jLabel11, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 20, -1, -1));

        main_desktop.add(jPanel4);
        jPanel4.setBounds(510, 240, 190, 120);

        jPanel5.setBackground(new java.awt.Color(255, 51, 51));
        jPanel5.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(204, 204, 204)));
        jPanel5.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jPanel5MouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                jPanel5MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                jPanel5MouseExited(evt);
            }
        });
        jPanel5.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        rooms_occ.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        rooms_occ.setIcon(new javax.swing.ImageIcon(getClass().getResource("/image/single-bed (2).png"))); // NOI18N
        jPanel5.add(rooms_occ, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 70, 80, 30));

        jLabel4.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(255, 255, 255));
        jLabel4.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel4.setText("OCCUPIED ROOMS");
        jPanel5.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 10, -1, 30));

        main_desktop.add(jPanel5);
        jPanel5.setBounds(140, 450, 180, 120);

        jPanel6.setBackground(new java.awt.Color(255, 204, 0));
        jPanel6.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(204, 204, 204)));
        jPanel6.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jPanel6MouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                jPanel6MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                jPanel6MouseExited(evt);
            }
        });
        jPanel6.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel6.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(255, 255, 255));
        jLabel6.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel6.setText("TOTAL EARNINGS");
        jPanel6.add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 20, -1, -1));

        total_earn.setFont(new java.awt.Font("Tahoma", 0, 24)); // NOI18N
        total_earn.setText("₱");
        jPanel6.add(total_earn, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 70, 130, -1));

        main_desktop.add(jPanel6);
        jPanel6.setBounds(510, 450, 190, 120);

        jLabel7.setIcon(new javax.swing.ImageIcon(getClass().getResource("/image/group (2).png"))); // NOI18N
        main_desktop.add(jLabel7);
        jLabel7.setBounds(40, 260, 70, 70);

        jLabel9.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel9.setIcon(new javax.swing.ImageIcon(getClass().getResource("/image/key (1).png"))); // NOI18N
        main_desktop.add(jLabel9);
        jLabel9.setBounds(40, 470, 70, 80);

        jLabel5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/image/door.png"))); // NOI18N
        main_desktop.add(jLabel5);
        jLabel5.setBounds(420, 260, 64, 80);

        jLabel10.setIcon(new javax.swing.ImageIcon(getClass().getResource("/image/money (1).png"))); // NOI18N
        main_desktop.add(jLabel10);
        jLabel10.setBounds(420, 490, 64, 50);

        getContentPane().add(main_desktop, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 0, 780, 690));

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
    int confirm = JOptionPane.showConfirmDialog(null, "Are you sure you want to logout?", "Logout", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            new login().setVisible(true);
            this.dispose();
        
}    }//GEN-LAST:event_jButton2ActionPerformed

    private void jButton4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton4ActionPerformed
    main_desktop.removeAll(); 
    userPage up = new userPage(); 
    main_desktop.add(up).setVisible(true);
    up.setSize(main_desktop.getWidth(), main_desktop.getHeight());
    try {
        up.setMaximum(true); 
    } catch (Exception e) {}
    main_desktop.revalidate();
    main_desktop.repaint();
    
    }//GEN-LAST:event_jButton4ActionPerformed

    private void jButton3MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jButton3MouseEntered
    jButton3.setBackground(new java.awt.Color(0, 102, 204));    }//GEN-LAST:event_jButton3MouseEntered

    private void jButton4MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jButton4MouseEntered
    jButton4.setBackground(new java.awt.Color(0, 102, 204));    }//GEN-LAST:event_jButton4MouseEntered

    private void jButton5MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jButton5MouseEntered
    jButton5.setBackground(new java.awt.Color(0, 102, 204));    }//GEN-LAST:event_jButton5MouseEntered

    private void jButton2MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jButton2MouseEntered
    jButton2.setBackground(new java.awt.Color(0, 102, 204));    }//GEN-LAST:event_jButton2MouseEntered

    private void jButton3MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jButton3MouseExited
    jButton3.setBackground(new java.awt.Color(0, 51, 102));    }//GEN-LAST:event_jButton3MouseExited

    private void jButton4MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jButton4MouseExited
    jButton4.setBackground(new java.awt.Color(0, 51, 102));    }//GEN-LAST:event_jButton4MouseExited

    private void jButton5MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jButton5MouseExited
    jButton5.setBackground(new java.awt.Color(0, 51, 102));    }//GEN-LAST:event_jButton5MouseExited

    private void jButton2MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jButton2MouseExited
    jButton2.setBackground(new java.awt.Color(0, 51, 102));    }//GEN-LAST:event_jButton2MouseExited

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
    main_desktop.removeAll();
    main_desktop.add(jPanel3);
    jPanel3.setBounds(0, 0, 780, 170);
    main_desktop.add(jPanel1); 
    jPanel1.setBounds(140, 240, 180, 120);
    main_desktop.add(jPanel4); 
    jPanel4.setBounds(510, 240, 190, 120);
    main_desktop.add(jPanel5);
    jPanel5.setBounds(140, 450, 180, 120);
    main_desktop.add(jPanel6);
    jPanel6.setBounds(510, 450, 190, 120);    
    main_desktop.add(jLabel7); 
    jLabel7.setBounds(40, 260, 70, 70);
    main_desktop.add(jLabel9); 
    jLabel9.setBounds(40, 470, 70, 80);
    main_desktop.add(jLabel5); 
    jLabel5.setBounds(420, 260, 64, 80);
    main_desktop.add(jLabel10);
    jLabel10.setBounds(420, 490, 64, 50);
    nm.setText(Session.u_fullname); 
    tp.setText(Session.type);
    displayStatistics();
    checkRole(Session.type); 
    main_desktop.revalidate();
    main_desktop.repaint();
    
    }//GEN-LAST:event_jButton3ActionPerformed

    private void jPanel4MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jPanel4MouseClicked
    main_desktop.removeAll();
    roomPage rp = new roomPage();
    main_desktop.add(rp).setVisible(true);
    main_desktop.revalidate();
    main_desktop.repaint();    }//GEN-LAST:event_jPanel4MouseClicked

    private void jPanel1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jPanel1MouseClicked
    main_desktop.removeAll();
    userPage up = new userPage();
    main_desktop.add(up).setVisible(true);
    main_desktop.revalidate();
    main_desktop.repaint();    }//GEN-LAST:event_jPanel1MouseClicked

    private void jPanel5MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jPanel5MouseClicked
    checkInList cl = new checkInList(new javax.swing.JFrame(), true);
    cl.setVisible(true);

    }//GEN-LAST:event_jPanel5MouseClicked

    private void jPanel6MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jPanel6MouseClicked
  
    }//GEN-LAST:event_jPanel6MouseClicked

    private void jPanel1MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jPanel1MouseEntered
       jPanel1.setBackground(new java.awt.Color(100, 149, 237));
    }//GEN-LAST:event_jPanel1MouseEntered

    private void jPanel1MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jPanel1MouseExited
       jPanel1.setBackground(new java.awt.Color(135, 206, 235));
    }//GEN-LAST:event_jPanel1MouseExited

    private void jPanel4MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jPanel4MouseEntered
jPanel4.setBackground(new java.awt.Color(50, 205, 50));
    }//GEN-LAST:event_jPanel4MouseEntered

    private void jPanel4MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jPanel4MouseExited
     jPanel4.setBackground(new java.awt.Color(102, 255, 102));
    }//GEN-LAST:event_jPanel4MouseExited

    private void jPanel5MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jPanel5MouseEntered
jPanel5.setBackground(new java.awt.Color(204, 0, 0));
    }//GEN-LAST:event_jPanel5MouseEntered

    private void jPanel5MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jPanel5MouseExited
jPanel5.setBackground(new java.awt.Color(255, 51, 51));
    }//GEN-LAST:event_jPanel5MouseExited

    private void jPanel6MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jPanel6MouseEntered
jPanel6.setBackground(new java.awt.Color(218, 165, 32));
    }//GEN-LAST:event_jPanel6MouseEntered

    private void jPanel6MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jPanel6MouseExited
jPanel6.setBackground(new java.awt.Color(255, 204, 0));
    }//GEN-LAST:event_jPanel6MouseExited

    private void jButton5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton5ActionPerformed
        main_desktop.removeAll();
        reportPage rp = new reportPage();
        main_desktop.add(rp).setVisible(true);
        main_desktop.revalidate();
        main_desktop.repaint();
    }//GEN-LAST:event_jButton5ActionPerformed

    private void roombtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_roombtnActionPerformed
        main_desktop.removeAll();
        roomPage rp = new roomPage();
        main_desktop.add(rp).setVisible(true);
        main_desktop.revalidate();
        main_desktop.repaint();
    }//GEN-LAST:event_roombtnActionPerformed

    private void roombtnMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_roombtnMouseEntered
       roombtn.setBackground(new java.awt.Color(0, 102, 204));    
    }//GEN-LAST:event_roombtnMouseEntered

    private void roombtnMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_roombtnMouseExited
       roombtn.setBackground(new java.awt.Color(0, 51, 102));
    }//GEN-LAST:event_roombtnMouseExited

    private void user_iconMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_user_iconMouseClicked
    userProfile up = new userProfile();
    main_desktop.add(up); 
    up.setVisible(true);
    }//GEN-LAST:event_user_iconMouseClicked

    private void formWindowActivated(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowActivated
        if (Session.u_fullname == null || Session.u_fullname.trim().isEmpty()) {
        JOptionPane.showMessageDialog(this, "Access Denied! Please login first.", "Security Alert", JOptionPane.ERROR_MESSAGE);
        new login().setVisible(true);
        this.dispose();
    } else {
        nm.setText(Session.u_fullname);
        tp.setText(Session.type);
        
        displayHeaderProfile();
        displayStatistics();   
        checkRole(Session.type); 
    }
    }//GEN-LAST:event_formWindowActivated
     public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new landing().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel acc_count;
    private javax.swing.JLabel date_time;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    public javax.swing.JButton jButton4;
    public javax.swing.JButton jButton5;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JDesktopPane main_desktop;
    public javax.swing.JLabel nm;
    private javax.swing.JButton roombtn;
    private javax.swing.JLabel rooms_avail;
    private javax.swing.JLabel rooms_occ;
    private javax.swing.JLabel total_earn;
    private javax.swing.JLabel tp;
    private javax.swing.JLabel user_icon;
    // End of variables declaration//GEN-END:variables
    private void setCustomBackground() {
    main_desktop.setUI(new javax.swing.plaf.basic.BasicDesktopPaneUI() {
        public void paintComponent(java.awt.Graphics g) {
            java.awt.Graphics2D g2d = (java.awt.Graphics2D) g;
            int width = main_desktop.getWidth();
            int height = main_desktop.getHeight();
            java.awt.GradientPaint gp = new java.awt.GradientPaint(0, 0, new java.awt.Color(220, 235, 250), 0, height, java.awt.Color.WHITE);
            g2d.setPaint(gp);
            g2d.fillRect(0, 0, width, height);
        }
    });
}
}
