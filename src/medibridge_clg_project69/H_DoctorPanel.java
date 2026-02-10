/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package medibridge_clg_project69;

import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import model.Doctor;
import service.DoctorService;
import java.util.List;
import service.HospitalService;
import util.SessionManager;

/**
 *
 * @author SAHIL PAWAR
 */
public class H_DoctorPanel extends javax.swing.JPanel {

    /**
     * Creates new form H_DoctorPanel
     */
    //button COlours 
    private final java.awt.Color BTN_DEFAULT_BG = new java.awt.Color(243, 244, 246);
    private final java.awt.Color BTN_DEFAULT_FG = java.awt.Color.BLACK;

    private final java.awt.Color BTN_ACTIVE_BG = new java.awt.Color(21, 93, 252);
    private final java.awt.Color BTN_ACTIVE_FG = java.awt.Color.WHITE;

    public H_DoctorPanel() {
        //Constructor
        initComponents();
        //loading the data >>
        loadDoctorsIntoTable();

        TableActionEvent event = new TableActionEvent() {
            @Override
            public void ViewDPR(int row) {

                if (doctorManagementTable.isEditing()) {
                    doctorManagementTable.getCellEditor().stopCellEditing();
                }

                DefaultTableModel model
                        = (DefaultTableModel) doctorManagementTable.getModel();

                // Doctor ID is in column 0
                String doctorId = model.getValueAt(row, 0).toString();

                // Fetch doctor full data from DB
                Doctor doctor = DoctorService.getDoctorByIdModel(doctorId);

                if (doctor == null) {
                    JOptionPane.showMessageDialog(null,
                            "Doctor data not found!");
                    return;
                }

                DR_Profile profile = new DR_Profile(doctor);
                profile.setSize(600, 550);
                profile.setLocationRelativeTo(null);
                profile.setVisible(true);
            }

            @Override
            public void EditDPR(int row) {

                if (doctorManagementTable.isEditing()) {
                    doctorManagementTable.getCellEditor().stopCellEditing();
                }

                DefaultTableModel model
                        = (DefaultTableModel) doctorManagementTable.getModel();

                String doctorId = model.getValueAt(row, 0).toString();

                Doctor doctor = DoctorService.getDoctorByIdModel(doctorId);

                if (doctor == null) {
                    JOptionPane.showMessageDialog(null,
                            "Doctor data not found!");
                    return;
                }

                Dr_ProfileEdit editFrame = new Dr_ProfileEdit(doctor);
                editFrame.setSize(1150, 820);
                editFrame.setLocationRelativeTo(null);
                editFrame.setVisible(true);
            }

            @Override
            public void DeleteDPR(int row) {

                if (doctorManagementTable.isEditing()) {
                    doctorManagementTable.getCellEditor().stopCellEditing();
                }

                DefaultTableModel model = (DefaultTableModel) doctorManagementTable.getModel();
                String doctorId = model.getValueAt(row, 0).toString(); // DR ID

                // Step 1: Confirm
                int choice = JOptionPane.showConfirmDialog(
                        null,
                        "Are you sure you want to delete this doctor?",
                        "Confirm Delete",
                        JOptionPane.YES_NO_OPTION
                );

                if (choice != JOptionPane.YES_OPTION) {
                    return;
                }

                // Step 2: Ask hospital password
                String password = JOptionPane.showInputDialog(
                        null,
                        "Enter Hospital Admin Password:",
                        "Security Check",
                        JOptionPane.WARNING_MESSAGE
                );

                if (password == null || password.isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Deletion cancelled");
                    return;
                }

                // Step 3: Verify hospital
                // You already know hospital username from login session
                String hospitalUsername = SessionManager.getHospitalUsername();

                boolean verified = HospitalService.loginHospital(hospitalUsername, password);

                if (!verified) {
                    JOptionPane.showMessageDialog(null, "Invalid password!");
                    return;
                }

                // Step 4: Delete from DB
                boolean deleted = DoctorService.deleteDoctorById(doctorId);

                if (deleted) {
                    model.removeRow(row);
                    JOptionPane.showMessageDialog(null, "Doctor deleted successfully");
                } else {
                    JOptionPane.showMessageDialog(null, "Failed to delete doctor");
                }
            }

        };

        doctorManagementTable.getColumnModel().getColumn(5).setCellRenderer(new TableActionCellRender());
        doctorManagementTable.getColumnModel().getColumn(5).setCellEditor(new TableActionCellEditor(event));

    }

    private void setActiveTopButton(javax.swing.JButton activeBtn) {

        javax.swing.JButton[] buttons = {searchDR, addDr};

        for (javax.swing.JButton btn : buttons) {
            btn.setBackground(BTN_DEFAULT_BG);
            btn.setForeground(BTN_DEFAULT_FG);
        }

        activeBtn.setBackground(BTN_ACTIVE_BG);
        activeBtn.setForeground(BTN_ACTIVE_FG);
    }
//Load data into table

    private void loadDoctorsIntoTable() {

        DefaultTableModel model
                = (DefaultTableModel) doctorManagementTable.getModel();

        model.setRowCount(0);

        String hospitalUsername
                = SessionManager.getHospitalUsername();

        List<Doctor> doctors
                = DoctorService.getDoctorsByHospital(hospitalUsername);

        for (Doctor d : doctors) {

            Object[] row = {
                d.getDoctorId(),
                d.getFullName(),
                d.getSpecialization(),
                d.getContact(),
                d.getEmail(),
                "Actions"
            };

            model.addRow(row);
        }
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jPanel1 = new javax.swing.JPanel();
        drName = new javax.swing.JTextField();
        addDr = new javax.swing.JButton();
        searchDR = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        doctorManagementTable = new javax.swing.JTable();

        setBackground(new java.awt.Color(249, 250, 251));
        setBorder(javax.swing.BorderFactory.createMatteBorder(0, 1, 0, 0, new java.awt.Color(204, 204, 204)));

        jLabel1.setFont(new java.awt.Font("Verdana", 1, 36)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(51, 51, 51));
        jLabel1.setText("Doctors Management");

        jLabel2.setFont(new java.awt.Font("Tahoma", 1, 24)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(102, 102, 102));
        jLabel2.setText("Manage and monitor all registered doctors");

        jPanel1.setBackground(new java.awt.Color(245, 245, 245));

        drName.setFont(new java.awt.Font("Verdana", 0, 18)); // NOI18N
        drName.setToolTipText("Search Doctor by Name or ID");
        drName.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(102, 102, 255), 2));

        addDr.setBackground(new java.awt.Color(243, 244, 246));
        addDr.setFont(new java.awt.Font("Verdana", 0, 18)); // NOI18N
        addDr.setForeground(new java.awt.Color(51, 51, 51));
        addDr.setText("Add New Doctor");
        addDr.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                addDrActionPerformed(evt);
            }
        });

        searchDR.setBackground(new java.awt.Color(51, 51, 255));
        searchDR.setFont(new java.awt.Font("Verdana", 0, 18)); // NOI18N
        searchDR.setForeground(new java.awt.Color(255, 255, 255));
        searchDR.setText("Search");
        searchDR.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                searchDRActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(27, 27, 27)
                .addComponent(drName, javax.swing.GroupLayout.DEFAULT_SIZE, 952, Short.MAX_VALUE)
                .addGap(18, 18, 18)
                .addComponent(searchDR, javax.swing.GroupLayout.PREFERRED_SIZE, 211, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(35, 35, 35)
                .addComponent(addDr, javax.swing.GroupLayout.PREFERRED_SIZE, 225, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(34, 34, 34))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addGap(25, 25, 25)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addComponent(addDr, javax.swing.GroupLayout.PREFERRED_SIZE, 56, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(drName)
                    .addComponent(searchDR, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(25, 25, 25))
        );

        doctorManagementTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null}
            },
            new String [] {
                "Doctor ID", "Name", "Specialization", "Contact", "Email", "Actions"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, true
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        doctorManagementTable.setRowHeight(50);
        doctorManagementTable.setSelectionBackground(new java.awt.Color(242, 242, 242));
        doctorManagementTable.getTableHeader().setReorderingAllowed(false);
        jScrollPane1.setViewportView(doctorManagementTable);
        if (doctorManagementTable.getColumnModel().getColumnCount() > 0) {
            doctorManagementTable.getColumnModel().getColumn(0).setResizable(false);
            doctorManagementTable.getColumnModel().getColumn(1).setResizable(false);
            doctorManagementTable.getColumnModel().getColumn(2).setResizable(false);
            doctorManagementTable.getColumnModel().getColumn(3).setResizable(false);
            doctorManagementTable.getColumnModel().getColumn(4).setResizable(false);
            doctorManagementTable.getColumnModel().getColumn(5).setResizable(false);
        }

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(25, 25, 25)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jLabel2)
                    .addComponent(jLabel1)
                    .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jScrollPane1))
                .addContainerGap(42, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel2)
                .addGap(48, 48, 48)
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(28, 28, 28)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 766, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(39, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void searchDRActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_searchDRActionPerformed
        // TODO add your handling code here:
        setActiveTopButton(searchDR);

        // Your search logic here
        // filterDoctorTable();
        setActiveTopButton(searchDR);

        String name = drName.getText().trim();

        if (name.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter Doctor Name");
            return;
        }

        String hospitalUsername = SessionManager.getHospitalUsername();

        Doctor doctor = DoctorService
                .getDoctorByNameAndHospital(name, hospitalUsername);

        if (doctor == null) {
            JOptionPane.showMessageDialog(this,
                    "Doctor not found under your hospital");
            return;
        }

        DR_Profile profile = new DR_Profile(doctor);
        profile.setSize(600, 550);
        profile.setLocationRelativeTo(null);
        profile.setVisible(true);
    }//GEN-LAST:event_searchDRActionPerformed

    private void addDrActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_addDrActionPerformed
        // TODO add your handling code here:
        setActiveTopButton(addDr);

        //dr registration frame
        DoctorRegistration drR = new DoctorRegistration();
        drR.setSize(1153, 1078);
        drR.setVisible(true);
        drR.setResizable(false);

        // after close, reload
        loadDoctorsIntoTable();

        // Open Add Doctor dialog / panel
        // new AddDoctorDialog().setVisible(true);
    }//GEN-LAST:event_addDrActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton addDr;
    private javax.swing.JTable doctorManagementTable;
    private javax.swing.JTextField drName;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JButton searchDR;
    // End of variables declaration//GEN-END:variables
}
