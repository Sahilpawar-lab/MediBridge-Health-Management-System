/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package medibridge_clg_project69;


import util.SessionManager;

/**
 *
 * @author SAHIL PAWAR
 */
public class Doctor_Dashboard extends javax.swing.JFrame {

    /**
     * Creates new form Doctor_Dashboard
     */
    
    private javax.swing.JLabel activeLabel = null;
    
        // --- Panels for each section ---
        D_DashboardPanel dashboardPanelD=new  D_DashboardPanel(); 
        D_PatientSearchPanel patientsearchPanel=new D_PatientSearchPanel();
        D_MedicalRecordPanel medicalrecordPanel=new D_MedicalRecordPanel();
        D_SettingPanel settingPanel=new D_SettingPanel();
        
    public Doctor_Dashboard() {
        initComponents();
        
         // Prepare ContentPanel for switching panels
        contentPanel.setLayout(new java.awt.BorderLayout());
        
         // Add default panel at startup (so it stays visible first)
        contentPanel.add(dashboardPanelD);
        dashboardPanelD.setBounds(0, 0, contentPanel.getWidth(), contentPanel.getHeight());

        showPanel(dashboardPanelD); // default panel

    addMenuEffect(dashboardTxt);
    addMenuEffect(patientSTxt);
    addMenuEffect(recordsTxt);
    addMenuEffect(settingTxt);
    addLogoutEffect(logoutTxt);
     
            SessionManager.setDashboardPanel(dashboardPanelD);

    //info Load into Dashboard 
    // Inject doctor info ONCE
    dashboardPanelD.setDoctorInfo(
        SessionManager.getDoctorName(),
        SessionManager.getDoctorSpecialization()
    );
    
    }

    private void showPanel(javax.swing.JPanel panel) {
    contentPanel.removeAll();
    contentPanel.add(panel);
    panel.setBounds(0, 0, contentPanel.getWidth(), contentPanel.getHeight());
    contentPanel.revalidate();
    contentPanel.repaint();
}
    
    //Hover and Forground Effect :
    private void addMenuEffect(javax.swing.JLabel label) {

    java.awt.Color defaultColor = java.awt.Color.BLACK;
    java.awt.Color hoverColor = new java.awt.Color(100, 149, 237); // light blue
    java.awt.Color activeColor = new java.awt.Color(30, 144, 255); // blue

    label.setForeground(defaultColor);
    label.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));

    label.addMouseListener(new java.awt.event.MouseAdapter() {

        @Override
        public void mouseEntered(java.awt.event.MouseEvent e) {
            if (label != activeLabel) {
                label.setForeground(hoverColor);
            }
        }

        @Override
        public void mouseExited(java.awt.event.MouseEvent e) {
            if (label != activeLabel) {
                label.setForeground(defaultColor);
            }
        }

        @Override
        public void mouseClicked(java.awt.event.MouseEvent e) {
            if (activeLabel != null) {
                activeLabel.setForeground(defaultColor);
            }
            activeLabel = label;
            label.setForeground(activeColor);
        }
        
        
    });
}
    
    // Logout Hover + Click Effect (RED theme)
private void addLogoutEffect(javax.swing.JLabel label) {

    java.awt.Color defaultColor = new java.awt.Color(255, 51, 51);   // red
    java.awt.Color hoverColor   = new java.awt.Color(200, 0, 0);    // dark red
    java.awt.Color activeColor  = new java.awt.Color(160, 0, 0);    // deeper red

    label.setForeground(defaultColor);
    label.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));

    label.addMouseListener(new java.awt.event.MouseAdapter() {

        @Override
        public void mouseEntered(java.awt.event.MouseEvent e) {
            label.setForeground(hoverColor);
        }

        @Override
        public void mouseExited(java.awt.event.MouseEvent e) {
            label.setForeground(defaultColor);
        }

        @Override
        public void mouseClicked(java.awt.event.MouseEvent e) {

            label.setForeground(activeColor);

            int choice = javax.swing.JOptionPane.showConfirmDialog(
                    Doctor_Dashboard.this,
                    "Are you sure you want to logout?",
                    "Logout Confirmation",
                    javax.swing.JOptionPane.YES_NO_OPTION
            );

            if (choice == javax.swing.JOptionPane.YES_OPTION) {

                // OPEN HOME / LOGIN SCREEN
                HomePage h=new HomePage();
                     h.setSize(1090,750);
                     h.setResizable(false);
                     h.setVisible(true); 
                // OR Login_Page()

                // CLOSE ONLY THIS DASHBOARD
                Doctor_Dashboard.this.dispose();

            } else {
                label.setForeground(defaultColor);
            }
        }
    });
}

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        ddMainPanel = new javax.swing.JPanel();
        hdsidebarPanel = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        dashboardTxt = new javax.swing.JLabel();
        recordsTxt = new javax.swing.JLabel();
        patientSTxt = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        logoutTxt = new javax.swing.JLabel();
        settingTxt = new javax.swing.JLabel();
        contentPanel = new javax.swing.JPanel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Doctor Dashboard -by MediBridge");
        setPreferredSize(new java.awt.Dimension(1903, 1100));

        ddMainPanel.setBackground(new java.awt.Color(255, 255, 255));
        ddMainPanel.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        hdsidebarPanel.setBackground(new java.awt.Color(250, 250, 250));
        hdsidebarPanel.setBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 0, 1, new java.awt.Color(204, 204, 204)));

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Icons/ChatGPT_Image_Dec_29__2025__04_27_14_PM-removebg-preview.png"))); // NOI18N

        jLabel3.setForeground(new java.awt.Color(204, 204, 204));
        jLabel3.setText("__________________________________________________\n\n");

        dashboardTxt.setFont(new java.awt.Font("Verdana", 1, 18)); // NOI18N
        dashboardTxt.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Hospital_Dashboard_Icons/icons8-dashboard-layout-48 (1).png"))); // NOI18N
        dashboardTxt.setText(" Dashboard");
        dashboardTxt.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                dashboardTxtMouseClicked(evt);
            }
        });

        recordsTxt.setFont(new java.awt.Font("Verdana", 1, 18)); // NOI18N
        recordsTxt.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Hospital_Dashboard_Icons/icons8-records-80.png"))); // NOI18N
        recordsTxt.setText(" Medical Records");
        recordsTxt.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                recordsTxtMouseClicked(evt);
            }
        });

        patientSTxt.setFont(new java.awt.Font("Verdana", 1, 18)); // NOI18N
        patientSTxt.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Hospital_Dashboard_Icons/icons8-search-50 new.png"))); // NOI18N
        patientSTxt.setText("Patient Search");
        patientSTxt.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                patientSTxtMouseClicked(evt);
            }
        });

        jLabel4.setForeground(new java.awt.Color(204, 204, 204));
        jLabel4.setText("__________________________________________________");

        logoutTxt.setBackground(new java.awt.Color(255, 102, 102));
        logoutTxt.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        logoutTxt.setForeground(new java.awt.Color(255, 51, 51));
        logoutTxt.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Hospital_Dashboard_Icons/icons8-logout-48.png"))); // NOI18N
        logoutTxt.setText("  Logout");

        settingTxt.setFont(new java.awt.Font("Verdana", 1, 18)); // NOI18N
        settingTxt.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Hospital_Dashboard_Icons/icons8-settings-50.png"))); // NOI18N
        settingTxt.setText(" Settings");
        settingTxt.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                settingTxtMouseClicked(evt);
            }
        });

        javax.swing.GroupLayout hdsidebarPanelLayout = new javax.swing.GroupLayout(hdsidebarPanel);
        hdsidebarPanel.setLayout(hdsidebarPanelLayout);
        hdsidebarPanelLayout.setHorizontalGroup(
            hdsidebarPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(hdsidebarPanelLayout.createSequentialGroup()
                .addGroup(hdsidebarPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 350, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 350, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(0, 0, Short.MAX_VALUE))
            .addGroup(hdsidebarPanelLayout.createSequentialGroup()
                .addGroup(hdsidebarPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(hdsidebarPanelLayout.createSequentialGroup()
                        .addGap(15, 15, 15)
                        .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(hdsidebarPanelLayout.createSequentialGroup()
                        .addGap(22, 22, 22)
                        .addGroup(hdsidebarPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(logoutTxt, javax.swing.GroupLayout.PREFERRED_SIZE, 221, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(hdsidebarPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                .addComponent(settingTxt, javax.swing.GroupLayout.PREFERRED_SIZE, 292, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGroup(hdsidebarPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(dashboardTxt, javax.swing.GroupLayout.PREFERRED_SIZE, 292, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(patientSTxt, javax.swing.GroupLayout.PREFERRED_SIZE, 292, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(recordsTxt, javax.swing.GroupLayout.PREFERRED_SIZE, 292, javax.swing.GroupLayout.PREFERRED_SIZE))))
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addContainerGap())
        );
        hdsidebarPanelLayout.setVerticalGroup(
            hdsidebarPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(hdsidebarPanelLayout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 14, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(dashboardTxt, javax.swing.GroupLayout.PREFERRED_SIZE, 51, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(patientSTxt, javax.swing.GroupLayout.PREFERRED_SIZE, 51, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(recordsTxt, javax.swing.GroupLayout.PREFERRED_SIZE, 51, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(settingTxt, javax.swing.GroupLayout.PREFERRED_SIZE, 51, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 586, Short.MAX_VALUE)
                .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 14, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(logoutTxt, javax.swing.GroupLayout.PREFERRED_SIZE, 53, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(8, 8, 8))
        );

        ddMainPanel.add(hdsidebarPanel, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, -1));

        contentPanel.setBackground(new java.awt.Color(249, 250, 251));
        contentPanel.setPreferredSize(new java.awt.Dimension(1573, 1060));

        javax.swing.GroupLayout contentPanelLayout = new javax.swing.GroupLayout(contentPanel);
        contentPanel.setLayout(contentPanelLayout);
        contentPanelLayout.setHorizontalGroup(
            contentPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 1550, Short.MAX_VALUE)
        );
        contentPanelLayout.setVerticalGroup(
            contentPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );

        ddMainPanel.add(contentPanel, new org.netbeans.lib.awtextra.AbsoluteConstraints(353, 0, 1550, 1061));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(ddMainPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(ddMainPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void dashboardTxtMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_dashboardTxtMouseClicked
        // TODO add your handling code here:
        showPanel(dashboardPanelD);
         
    }//GEN-LAST:event_dashboardTxtMouseClicked

    private void recordsTxtMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_recordsTxtMouseClicked
        // TODO add your handling code here:
        showPanel(medicalrecordPanel);
    }//GEN-LAST:event_recordsTxtMouseClicked

    private void patientSTxtMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_patientSTxtMouseClicked
        // TODO add your handling code here:
        showPanel(patientsearchPanel);
    }//GEN-LAST:event_patientSTxtMouseClicked

    private void settingTxtMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_settingTxtMouseClicked
        // TODO add your handling code here:
        showPanel(settingPanel);
    }//GEN-LAST:event_settingTxtMouseClicked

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
            java.util.logging.Logger.getLogger(Doctor_Dashboard.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Doctor_Dashboard.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Doctor_Dashboard.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Doctor_Dashboard.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Doctor_Dashboard().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel contentPanel;
    private javax.swing.JLabel dashboardTxt;
    private javax.swing.JPanel ddMainPanel;
    private javax.swing.JPanel hdsidebarPanel;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel logoutTxt;
    private javax.swing.JLabel patientSTxt;
    private javax.swing.JLabel recordsTxt;
    private javax.swing.JLabel settingTxt;
    // End of variables declaration//GEN-END:variables
}
