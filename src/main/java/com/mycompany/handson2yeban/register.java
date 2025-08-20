
package com.mycompany.handson2yeban;
import com.mycompany.handson2yeban.Handson2yeban.User;

import static com.mycompany.handson2yeban.Handson2yeban.userlist;
import javax.swing.JOptionPane;

public class register extends javax.swing.JFrame {

   
    public register() {
        initComponents();
        setLocationRelativeTo(null);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        occupancy = new javax.swing.JComboBox<>();
        fnamereg = new javax.swing.JTextField();
        registeruser = new javax.swing.JTextField();
        jButton1 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        jButton3 = new javax.swing.JButton();
        registerpass = new javax.swing.JPasswordField();
        registerpass2 = new javax.swing.JPasswordField();
        pribado = new javax.swing.JCheckBox();
        jLabel1 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setMinimumSize(new java.awt.Dimension(960, 540));
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        occupancy.setBackground(new java.awt.Color(132, 178, 206));
        occupancy.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Admin", "Billing staff", "Doctor", "Nurse/Staff", "Pharmacist", " ", " " }));
        occupancy.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                occupancyActionPerformed(evt);
            }
        });
        getContentPane().add(occupancy, new org.netbeans.lib.awtextra.AbsoluteConstraints(630, 80, 220, 40));

        fnamereg.setBackground(new java.awt.Color(132, 178, 206));
        fnamereg.setBorder(null);
        fnamereg.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                fnameregActionPerformed(evt);
            }
        });
        getContentPane().add(fnamereg, new org.netbeans.lib.awtextra.AbsoluteConstraints(650, 150, 190, 40));

        registeruser.setBackground(new java.awt.Color(132, 178, 206));
        registeruser.setBorder(null);
        registeruser.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                registeruserActionPerformed(evt);
            }
        });
        getContentPane().add(registeruser, new org.netbeans.lib.awtextra.AbsoluteConstraints(640, 220, 190, 40));

        jButton1.setBorderPainted(false);
        jButton1.setContentAreaFilled(false);
        jButton1.setFocusPainted(false);
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });
        getContentPane().add(jButton1, new org.netbeans.lib.awtextra.AbsoluteConstraints(710, 440, 60, 40));

        jButton2.setBorderPainted(false);
        jButton2.setContentAreaFilled(false);
        jButton2.setFocusPainted(false);
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });
        getContentPane().add(jButton2, new org.netbeans.lib.awtextra.AbsoluteConstraints(780, 440, 60, 40));

        jButton3.setBorderPainted(false);
        jButton3.setContentAreaFilled(false);
        jButton3.setFocusPainted(false);
        jButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton3ActionPerformed(evt);
            }
        });
        getContentPane().add(jButton3, new org.netbeans.lib.awtextra.AbsoluteConstraints(870, 480, 70, 50));

        registerpass.setBackground(new java.awt.Color(133, 178, 206));
        registerpass.setBorder(null);
        registerpass.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                registerpassActionPerformed(evt);
            }
        });
        getContentPane().add(registerpass, new org.netbeans.lib.awtextra.AbsoluteConstraints(650, 300, 190, 40));

        registerpass2.setBackground(new java.awt.Color(133, 178, 206));
        registerpass2.setBorder(null);
        registerpass2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                registerpass2ActionPerformed(evt);
            }
        });
        getContentPane().add(registerpass2, new org.netbeans.lib.awtextra.AbsoluteConstraints(650, 380, 200, 40));

        pribado.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        pribado.setForeground(new java.awt.Color(255, 255, 255));
        pribado.setText("Data Privacy act of 2012");
        pribado.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                pribadoActionPerformed(evt);
            }
        });
        getContentPane().add(pribado, new org.netbeans.lib.awtextra.AbsoluteConstraints(640, 480, 200, 40));

        jLabel1.setIcon(new javax.swing.ImageIcon("C:\\Users\\Hezekiah\\Downloads\\tiberias (960 x 540 px)\\register.png")); // NOI18N
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, -1));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void registeruserActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_registeruserActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_registeruserActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
        registeruser.setText ("");
        registerpass.setText ("");
        registerpass2.setText ("");
        fnamereg.setText("");
    // TODO add your handling code here:
    }//GEN-LAST:event_jButton2ActionPerformed

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
        // TODO add your handling code here:
        int choice = JOptionPane.showConfirmDialog(this, "Are you sure you want to go back to Login?", "Confirm Exit",JOptionPane.YES_NO_OPTION);
        
        if (choice== JOptionPane.YES_OPTION){
           login back = new login();
            back.setVisible(true);
            this.dispose();
        }
    }//GEN-LAST:event_jButton3ActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
       String user = registeruser.getText();
       String fname = fnamereg.getText();
       String pass1 = new String(registerpass.getPassword());
       String pass2 = new String(registerpass2.getPassword());
       String role = occupancy.getSelectedItem().toString(); 
       
       
        if (user.length()==0 || pass1.length()==0 || pass2.length()==0 || fname.length()==0 || role.length()==0) {
            JOptionPane.showMessageDialog(this, "Please fill in all fields", "Incomplete", JOptionPane.WARNING_MESSAGE);
            return;
        }
       
        if (user.length()<3){
            JOptionPane.showMessageDialog(this,"Username too short", "Minimum 3 characters required", JOptionPane.WARNING_MESSAGE);
            registeruser.setText("");
            return;
        } else if (user.length()>20){
            JOptionPane.showMessageDialog(this, "Username too long", "Maximum Characters are met", JOptionPane.WARNING_MESSAGE);
            registeruser.setText("");
            return;
        }
        
      
        for (User u : Handson2yeban.userlist) {
            
            if (u.getUsername().equals(user)) {
                JOptionPane.showMessageDialog(this, "Username already exists.", "Duplicate Username", JOptionPane.WARNING_MESSAGE);
                registeruser.setText("");
                return;
        }
            if (u.getFullname().equals(fname)) {
                JOptionPane.showMessageDialog(this, "Full name already exists.", "Duplicate Name", JOptionPane.WARNING_MESSAGE);
                fnamereg.setText("");
                return;
                
            }
        
        }
        if (!pass1.equals(pass2)) {
            JOptionPane.showMessageDialog(this, "Passwords do not match.", "Password mismatch", JOptionPane.WARNING_MESSAGE);
            registerpass.setText("");
            registerpass2.setText("");
            return;
        }

        if (pass1.length() < 8 || !pass1.matches(".*\\d.*")) {
            JOptionPane.showMessageDialog(this, "Password must be at least 8 characters long and contain a number.", "Weak password", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        if (!pribado.isSelected()) {
            JOptionPane.showMessageDialog(this, "You must agree with the privacy policy to proceed.", "Privacy Agreement Required", JOptionPane.WARNING_MESSAGE);
            return;
        }
        Handson2yeban.userlist.add(new User(user, pass1, fname, role));
        
        int reg2 = JOptionPane.showConfirmDialog(this, "Register another account?", "Register Another", JOptionPane.YES_NO_OPTION);
        
        if (reg2 == JOptionPane.NO_OPTION) {
            JOptionPane.showMessageDialog(this, "Welcome " + user + ", Registration Successful!");
            new login().setVisible(true);
            this.dispose();
        } else {
            registeruser.setText("");
            registerpass.setText("");
            registerpass2.setText("");
            fnamereg.setText(""); 
        }
     // TODO add your handling code here:
    }//GEN-LAST:event_jButton1ActionPerformed

    private void registerpass2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_registerpass2ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_registerpass2ActionPerformed

    private void registerpassActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_registerpassActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_registerpassActionPerformed

    private void fnameregActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_fnameregActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_fnameregActionPerformed

    private void occupancyActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_occupancyActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_occupancyActionPerformed

    private void pribadoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_pribadoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_pribadoActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel *
        /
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
            java.util.logging.Logger.getLogger(register.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(register.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(register.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(register.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new register().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTextField fnamereg;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JComboBox<String> occupancy;
    private javax.swing.JCheckBox pribado;
    private javax.swing.JPasswordField registerpass;
    private javax.swing.JPasswordField registerpass2;
    private javax.swing.JTextField registeruser;
    // End of variables declaration//GEN-END:variables
}
