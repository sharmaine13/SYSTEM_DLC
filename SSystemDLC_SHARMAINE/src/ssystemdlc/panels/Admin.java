/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package ssystemdlc.panels;

/**
 *
 * @author jerone
 */

import java.awt.Color;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import ssystemdlc.Main;
import java.util.HashMap;
import javax.swing.DefaultCellEditor;
import javax.swing.JComboBox;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import ssystemdlc.db.Db_conn;
import javax.swing.table.DefaultTableModel;
public class Admin extends javax.swing.JFrame {
    String username;
    String password;
    String role;
    DefaultTableModel table;
    String orgUsername = "";

    /**
     * Creates new form AdminMain
     */
      private boolean usernameExists (String username) {
        boolean exists = false;
        
        try {
            Connection conn = new Db_conn().con();
            String query = "SELECT * FROM users WHERE username=?";
            PreparedStatement ps = conn.prepareStatement(query);
            ResultSet rs = ps.executeQuery();
            
            ps.setString(1, username);
            exists = rs.next();
            rs.close();
            ps.close();
            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        return exists;
    }
  private void insertUser (String username, String password, String role) {
      try {
           Connection conn = new Db_conn().con();
           String query = "INSERT INTO users(username, password, role) VALUES(?, ?, ?)";
           PreparedStatement ps = conn.prepareStatement(query);
           
           ps.setString(1, username);
           ps.setString(2, password);
           ps.setString(3, role);
           ps.executeUpdate();
           
           ps.close();
           conn.close();
           
      } catch (Exception e) {
       e.printStackTrace();
       JOptionPane.showMessageDialog(this, "Error inserting user");
      }
  }
    private void updateRoleInDB(String username, String newRole) {
        
        try {
              Connection conn = new Db_conn().con();
        String query = "UPDATE users SET role=? WHERE username =?";
        PreparedStatement ps = conn.prepareStatement(query);
        
        ps.setString(1, newRole);
        ps.setString(2, username);
        ps.executeUpdate();
        
        ps.close();
        conn.close();
        
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "error updating");
        }
    }
    
    private void openRoleDialog (int row) {
        Role dialog = new Role(this, true);
        
        String currentRole = jTable1.getValueAt(row, 2).toString();
        dialog.getComboRole().setSelectedItem(currentRole);
        
        dialog.setLocationRelativeTo(this);
        dialog.setVisible(true);
        
        if(dialog.isConfirmed()) {
            String newRole = dialog.getComboRole().getSelectedItem().toString();
            
            jTable1.setValueAt(newRole, row, 2);
            
            updateRoleInDB(jTable1.getValueAt(row, 0).toString(), newRole);
            
           JOptionPane.showMessageDialog(this, "Role updated");
        }
  
    }
     public void load(){
         table = new DefaultTableModel(new String[]{"Username", "Pssword", "Role"}, 0);
         
         jTable1.setModel(table);
          Connection conn = new Db_conn().con();
          String query = "SELECT * FROM users";
          
        try {
             PreparedStatement ps = conn.prepareStatement(query);
        ResultSet rs = ps.executeQuery();
        
        
        DefaultTableModel model = (DefaultTableModel) jTable1.getModel();
        model.setRowCount(0);

        while(rs.next()) {
            model.addRow(new Object[]{
                rs.getString("username"),
                rs.getString("password"),
                rs.getString("role")
            });
        }
        
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error Loading table: " + e.getMessage());
        }
    }
    public Admin() {
        initComponents();
          load();
        
        jTable1.addMouseListener(new java.awt.event.MouseAdapter() {
            
            public void mouseClicked (java.awt.event.MouseEvent evt) {
                int row = jTable1.getSelectedRow();
                int column = jTable1.getSelectedColumn();
                
                if (column == 2 && row != -1) {
                    openRoleDialog(row);
                }
            }
        });
        
        
        
        String []roles = {"Student", "Teacher"};
        JComboBox<String> roleCombo = new JComboBox<>(roles);
        jTable1.getColumnModel().getColumn(2).setCellEditor(new DefaultCellEditor(roleCombo));
        
         table = new DefaultTableModel(new String[]{"Username", "Pssword", "Role"}, 0);
         

         jTable1.setModel(table);
          Connection conn = new Db_conn().con();
        String query = "SELECT * FROM users;";
        
        int row = 0;
        try {
         PreparedStatement ps = conn.prepareStatement(query);
        ResultSet rs = ps.executeQuery();
        
         while (rs.next()) {
             username = rs.getString(2);
                password = rs.getString(3);
                role = rs.getString(4);
             
                row++;
                table.setRowCount(row);
                
                
                table.setValueAt(username, row - 1, 0);
                table.setValueAt(password, row - 1, 1);
                table.setValueAt(role, row - 1, 2);
               
         }
        
         } catch (Exception e) {
     
}
        HolderAdmin.setBackground(new Color(11, 18, 27, 1));
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jButton1 = new javax.swing.JButton();
        jButton4 = new javax.swing.JButton();
        jButton3 = new javax.swing.JButton();
        jButton5 = new javax.swing.JButton();
        HolderAdmin = new javax.swing.JPanel();
        jScrollPane2 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        SAVE = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setPreferredSize(new java.awt.Dimension(150, 367));

        jButton1.setText("LOG OUT");

        jButton4.setText("ADD");
        jButton4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton4ActionPerformed(evt);
            }
        });

        jButton3.setText("EDIT");
        jButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton3ActionPerformed(evt);
            }
        });

        jButton5.setText("DELETE");
        jButton5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton5ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(35, 35, 35)
                .addComponent(jButton1)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jButton5, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addComponent(jButton3, javax.swing.GroupLayout.DEFAULT_SIZE, 140, Short.MAX_VALUE)
                            .addComponent(jButton4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
                .addGap(14, 14, 14))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addGap(61, 61, 61)
                .addComponent(jButton4)
                .addGap(18, 18, 18)
                .addComponent(jButton3)
                .addGap(18, 18, 18)
                .addComponent(jButton5)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 107, Short.MAX_VALUE)
                .addComponent(jButton1)
                .addGap(55, 55, 55))
        );

        getContentPane().add(jPanel1, java.awt.BorderLayout.LINE_START);

        HolderAdmin.setBackground(new java.awt.Color(153, 153, 153));

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null},
                {null, null, null},
                {null, null, null}
            },
            new String [] {
                "Username", "Password", "Role"
            }
        ));
        jTable1.getTableHeader().setReorderingAllowed(false);
        jTable1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jTable1MouseClicked(evt);
            }
        });
        jScrollPane2.setViewportView(jTable1);

        SAVE.setText("SAVE");
        SAVE.setEnabled(false);
        SAVE.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                SAVEActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout HolderAdminLayout = new javax.swing.GroupLayout(HolderAdmin);
        HolderAdmin.setLayout(HolderAdminLayout);
        HolderAdminLayout.setHorizontalGroup(
            HolderAdminLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(HolderAdminLayout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(HolderAdminLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, HolderAdminLayout.createSequentialGroup()
                        .addComponent(SAVE, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(193, 193, 193))
                    .addComponent(jScrollPane2, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 456, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        HolderAdminLayout.setVerticalGroup(
            HolderAdminLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(HolderAdminLayout.createSequentialGroup()
                .addGap(53, 53, 53)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 261, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(SAVE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        getContentPane().add(HolderAdmin, java.awt.BorderLayout.CENTER);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void SAVEActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SAVEActionPerformed
        // TODO add your handling code here:
        int row = jTable1.getSelectedRow();

        if (row == -1) {
            JOptionPane.showMessageDialog(this, "No row selected");
            return;
        }

        String newUsername = jTable1.getValueAt(row, 0).toString();
        String newPassword = jTable1.getValueAt(row, 1).toString();
        String newRole = jTable1.getValueAt(row, 2).toString();

        if  (newUsername.isEmpty() || newPassword.isEmpty() || newRole.isEmpty()) {
            JOptionPane.showMessageDialog(this, "All fields must not be empty");
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(this, "Are you sure you want to update user: " + username + "?", "Confirm Update", JOptionPane.YES_NO_OPTION);
        if (confirm != JOptionPane.YES_OPTION) {
            return;
        }

        try {
            table = new DefaultTableModel(new String[]{"Username", "Pssword", "Role"}, 0);

            jTable1.setModel(table);
            Connection conn = new Db_conn().con();
            String query = "UPDATE users SET username=?, password=?, role=? WHERE username=?";
            PreparedStatement pst = conn.prepareStatement(query);

            pst.setString(1, newUsername);
            pst.setString(2, newPassword);
            pst.setString(3, newRole);
            pst.setString(4, orgUsername);

            pst.executeUpdate();

            JOptionPane.showMessageDialog(this, "User Updated Successfully");

            jTable1.setDefaultEditor(Object.class, null);

            load();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error:" + e.getMessage());
        }
    }//GEN-LAST:event_SAVEActionPerformed

    private void jButton4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton4ActionPerformed
        // TODO add your handling code here:
         SAVE.setEnabled(true);
        Add add = new Add (this, true);
        add.setLocationRelativeTo(this);
        add.setVisible(true);
        
        if(add.isConfirm()) {
            String user = add.getUser();
            String pass = add.getPass();
            String role = add.getRole();
            
            if (usernameExists(user)){
                JOptionPane.showMessageDialog(this, "Username already exists");
                return;
            }
            
            insertUser(user, pass, role);
            
            load();
            
            JOptionPane.showMessageDialog(this, "User added successfully");
        }
    }//GEN-LAST:event_jButton4ActionPerformed

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
        // TODO add your handling code here:
        SAVE.setEnabled(true);
        
        int selectedRow = jTable1.getSelectedRow();
        
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a row you want to edit");
            return;
        }
        Object [] options = {"Continue", "Cancel"};
        int choice = JOptionPane.showOptionDialog(this,
                "Do you want to continue editing this user?",
                "Edit confirmation",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE,
                null,
                options,
                options[0]);
        
        if (choice == 0) {
            jTable1.setDefaultEditor(Object.class, new DefaultCellEditor(new JTextField()));
        }
    }//GEN-LAST:event_jButton3ActionPerformed

    private void jButton5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton5ActionPerformed
        // TODO add your handling code here:
        Connection conn = new Db_conn().con();

        
        int selectedRow = jTable1.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a row you want to delete");
            return;
        }
        
        String username = jTable1.getValueAt(selectedRow, 0).toString();
        String role = jTable1.getValueAt(selectedRow, 2).toString();
        
        int confirm = JOptionPane.showConfirmDialog(this, "Are you sure you want to delete user: " + username + "?", "Confirm Delete", JOptionPane.YES_NO_OPTION);
        if (confirm != JOptionPane.YES_OPTION) {
            return;
        }
        try {
            String query = "DELETE FROM users WHERE username = ?";
            PreparedStatement ps = conn.prepareStatement(query);
            
            ps.setString(1, username);
            int rowsAffected = ps.executeUpdate();
            
            if (rowsAffected > 0) {
                DefaultTableModel model = (DefaultTableModel) jTable1.getModel();
                model.removeRow(selectedRow);
                
                if(role.equalsIgnoreCase("teacher")){
                        JOptionPane.showMessageDialog(rootPane, "Teacher deleted successfully");
                }
                else if (role.equalsIgnoreCase("student")) {
                        JOptionPane.showMessageDialog(rootPane, "Student deleted successfully");

                }
                else {       
                JOptionPane.showMessageDialog(this, "User Deleted Successfully");
                }
            conn.close();
        }
        }catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
    }//GEN-LAST:event_jButton5ActionPerformed

    private void jTable1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jTable1MouseClicked
        // TODO add your handling code here:
        int row = jTable1.getSelectedRow();
        if (row != -1) {
            orgUsername = jTable1.getValueAt(row, 0).toString();
        }
    }//GEN-LAST:event_jTable1MouseClicked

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
            java.util.logging.Logger.getLogger(Admin.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Admin.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Admin.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Admin.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Admin().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel HolderAdmin;
    private javax.swing.JButton SAVE;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton3;
    private javax.swing.JButton jButton4;
    private javax.swing.JButton jButton5;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTable jTable1;
    // End of variables declaration//GEN-END:variables
}
