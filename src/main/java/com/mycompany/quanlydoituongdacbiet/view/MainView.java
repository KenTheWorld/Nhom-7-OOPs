/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package com.mycompany.quanlydoituongdacbiet.view;
import java.awt.event.ActionListener;
import javax.swing.ImageIcon;
import javax.swing.SwingConstants;

/**
 *
 * @author PC
 */
public class MainView extends javax.swing.JFrame {

    public MainView() {
        initComponents();
    }

    @SuppressWarnings("unchecked")
    private void initComponents() {

        jLabel3 = new javax.swing.JLabel();
        btnChooseSpecialPerson = new javax.swing.JButton();
        btnChooseResidents = new javax.swing.JButton();
        btnChooseLaborInfoResident = new javax.swing.JButton();
        btnChooseLaborInfoSpecialPerson = new javax.swing.JButton();
        jLabel4 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();

        jLabel3.setFont(new java.awt.Font("Times New Roman", 1, 36));
        jLabel3.setForeground(new java.awt.Color(255, 255, 255));
        jLabel3.setText("<html>Quản lý tình hình dân cư<br> ");

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setSize(new java.awt.Dimension(960, 679));

        btnChooseSpecialPerson.setBackground(new java.awt.Color(0, 0, 102));
        btnChooseSpecialPerson.setFont(new java.awt.Font("Times New Roman", 0, 36));
        btnChooseSpecialPerson.setForeground(new java.awt.Color(255, 255, 255));
        btnChooseSpecialPerson.setText("<html><div style='text-align: center;'>Quản lý các đối tượng đặc biệt<br></div>");
        btnChooseSpecialPerson.setToolTipText("");
        btnChooseSpecialPerson.setBorder(null);
        btnChooseSpecialPerson.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnChooseSpecialPerson.setOpaque(true);
        btnChooseSpecialPerson.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnChooseSpecialPersonActionPerformed(evt);
            }
        });

        btnChooseResidents.setBackground(new java.awt.Color(0, 0, 102));
        btnChooseResidents.setFont(new java.awt.Font("Times New Roman", 0, 36));
        btnChooseResidents.setForeground(new java.awt.Color(255, 255, 255));
        btnChooseResidents.setText("<html><div style='text-align: center;'>Quản lý dân cư<br></div>");
        btnChooseResidents.setToolTipText("");
        btnChooseResidents.setBorder(null);
        btnChooseResidents.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnChooseResidents.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        btnChooseResidents.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnChooseResidentsActionPerformed(evt);
            }
        });

        btnChooseLaborInfoResident.setBackground(new java.awt.Color(0, 0, 102));
        btnChooseLaborInfoResident.setFont(new java.awt.Font("Times New Roman", 0, 28));
        btnChooseLaborInfoResident.setForeground(new java.awt.Color(255, 255, 255));
        btnChooseLaborInfoResident.setText("<html><div style='text-align: center;'>Quản lý lao động<br>theo hộ dân cư</div>");
        btnChooseLaborInfoResident.setToolTipText("");
        btnChooseLaborInfoResident.setBorder(null);
        btnChooseLaborInfoResident.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnChooseLaborInfoResident.setOpaque(true);
        btnChooseLaborInfoResident.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnChooseLaborInfoResidentActionPerformed(evt);
            }
        });

        btnChooseLaborInfoSpecialPerson.setBackground(new java.awt.Color(0, 0, 102));
        btnChooseLaborInfoSpecialPerson.setFont(new java.awt.Font("Times New Roman", 0, 28));
        btnChooseLaborInfoSpecialPerson.setForeground(new java.awt.Color(255, 255, 255));
        btnChooseLaborInfoSpecialPerson.setText("<html><div style='text-align: center;'>Quản lý lao động<br>đối tượng đặc biệt</div>");
        btnChooseLaborInfoSpecialPerson.setToolTipText("");
        btnChooseLaborInfoSpecialPerson.setBorder(null);
        btnChooseLaborInfoSpecialPerson.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnChooseLaborInfoSpecialPerson.setOpaque(true);
        btnChooseLaborInfoSpecialPerson.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnChooseLaborInfoSpecialPersonActionPerformed(evt);
            }
        });

        jLabel4.setBackground(new java.awt.Color(51, 51, 51));
        jLabel4.setFont(new java.awt.Font("Times New Roman", 1, 36));
        jLabel4.setForeground(new java.awt.Color(51, 51, 51));
        jLabel4.setText("<html><div style='text-align:center;'>Quản lý tình hình dân cư tại khu vực I<br></div></html>");
        jLabel4.setHorizontalAlignment(SwingConstants.CENTER);
        jLabel4.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);

        jLabel9.setIcon(new ImageIcon("src/main/java/com/mycompany/quanlydoituongdacbiet/view/Lovepik_com-500330964-blue-blazed-background.jpg"));
        jLabel9.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(110, 110, 110)
                        .addComponent(btnChooseResidents, javax.swing.GroupLayout.PREFERRED_SIZE, 387, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(55, 55, 55)
                        .addComponent(btnChooseSpecialPerson, javax.swing.GroupLayout.PREFERRED_SIZE, 377, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(110, 110, 110)
                        .addComponent(btnChooseLaborInfoResident, javax.swing.GroupLayout.PREFERRED_SIZE, 387, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(55, 55, 55)
                        .addComponent(btnChooseLaborInfoSpecialPerson, javax.swing.GroupLayout.PREFERRED_SIZE, 377, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(235, 235, 235)
                        .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 581, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(127, Short.MAX_VALUE))
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup()
                    .addComponent(jLabel9, javax.swing.GroupLayout.PREFERRED_SIZE, 1056, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(0, 0, Short.MAX_VALUE)))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(81, 81, 81)
                .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(40, 40, 40)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btnChooseResidents, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnChooseSpecialPerson, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(30, 30, 30)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btnChooseLaborInfoResident, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnChooseLaborInfoSpecialPerson, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(101, Short.MAX_VALUE))
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup()
                    .addComponent(jLabel9, javax.swing.GroupLayout.PREFERRED_SIZE, 642, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(0, 0, Short.MAX_VALUE)))
        );

        pack();
    }

    private void btnChooseSpecialPersonActionPerformed(java.awt.event.ActionEvent evt) {
        // TODO add your handling code here:
    }

    private void btnChooseResidentsActionPerformed(java.awt.event.ActionEvent evt) {
        // TODO add your handling code here:
    }

    private void btnChooseLaborInfoResidentActionPerformed(java.awt.event.ActionEvent evt) {
        // TODO add your handling code here:
    }

    private void btnChooseLaborInfoSpecialPersonActionPerformed(java.awt.event.ActionEvent evt) {
        // TODO add your handling code here:
    }

    public static void main(String args[]) {
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(MainView.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(MainView.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(MainView.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(MainView.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }

        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new MainView().setVisible(true);
            }
        });
    }

    public void addChooseSpecialPersonListener(ActionListener listener){
        btnChooseSpecialPerson.addActionListener(listener);
    }

    public void addChooseResidentsListener(ActionListener listener){
        btnChooseResidents.addActionListener(listener);
    }

    public void addChooseLaborInfoResidentListener(ActionListener listener){
        btnChooseLaborInfoResident.addActionListener(listener);
    }

    public void addChooseLaborInfoSpecialPersonListener(ActionListener listener){
        btnChooseLaborInfoSpecialPerson.addActionListener(listener);
    }


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnChooseResidents;
    private javax.swing.JButton btnChooseSpecialPerson;
    private javax.swing.JButton btnChooseLaborInfoResident;
    private javax.swing.JButton btnChooseLaborInfoSpecialPerson;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel9;
    // End of variables declaration//GEN-END:variables
}