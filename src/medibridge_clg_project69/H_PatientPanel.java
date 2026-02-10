/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package medibridge_clg_project69;

import javax.swing.table.DefaultTableModel;
import model.Patient;
import service.PatientService;
import java.util.List;
import service.EmailService;
import service.HospitalService;
import util.SessionManager;
import javax.swing.JOptionPane;

/**
 *
 * @author SAHIL PAWAR
 */
public class H_PatientPanel extends javax.swing.JPanel {

    /**
     * Creates new form H_PatientPanel
     */
    //COlour component:
    private final java.awt.Color BTN_DEFAULT_BG = new java.awt.Color(243, 244, 246);
    private final java.awt.Color BTN_DEFAULT_FG = java.awt.Color.BLACK;

    private final java.awt.Color BTN_ACTIVE_BG = new java.awt.Color(21, 93, 252);
    private final java.awt.Color BTN_ACTIVE_FG = java.awt.Color.WHITE;

    public H_PatientPanel() {
        initComponents();
        //load table data>>
        loadPatientsIntoTable();

        //Constructor :
        TableActionEvent event = new TableActionEvent() {
            @Override
            public void ViewDPR(int row) {

                if (patientManagementTable.isEditing()) {
                    patientManagementTable.getCellEditor().stopCellEditing();
                }

                DefaultTableModel model
                        = (DefaultTableModel) patientManagementTable.getModel();

                String patientId = model.getValueAt(row, 0).toString();

                Patient patient = PatientService.getPatientByIdModel(patientId);

                if (patient == null) {
                    JOptionPane.showMessageDialog(null,
                            "Patient data not found!");
                    return;
                }

                Patient_ViewProfile pvp
                        = new Patient_ViewProfile(patient);

                pvp.setSize(1320, 1125);
                pvp.setLocationRelativeTo(null);
                pvp.setVisible(true);
            }

            @Override
            public void EditDPR(int row) {

                if (patientManagementTable.isEditing()) {
                    patientManagementTable.getCellEditor().stopCellEditing();
                }

                DefaultTableModel model
                        = (DefaultTableModel) patientManagementTable.getModel();

                String patientId = model.getValueAt(row, 0).toString();

                Patient patient = PatientService.getPatientByIdModel(patientId);

                if (patient == null) {
                    JOptionPane.showMessageDialog(null,
                            "Patient data not found!");
                    return;
                }

                Patient_Profile pp = new Patient_Profile(patient);
                pp.setSize(1320, 1125);
                pp.setLocationRelativeTo(null);
                pp.setVisible(true);
            }

            @Override
            public void DeleteDPR(int row) {

                if (patientManagementTable.isEditing()) {
                    patientManagementTable.getCellEditor().stopCellEditing();
                }

                DefaultTableModel model = (DefaultTableModel) patientManagementTable.getModel();
                String patientId = model.getValueAt(row, 0).toString();

                // Step 1: Confirm
                int choice = JOptionPane.showConfirmDialog(
                        null,
                        "Are you sure you want to delete this patient?",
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
                String hospitalUsername = SessionManager.getHospitalUsername();
                boolean verified = HospitalService.loginHospital(hospitalUsername, password);

                if (!verified) {
                    JOptionPane.showMessageDialog(null, "Invalid password!");
                    return;
                }

                // Step 4: Delete from DB
                boolean deleted = PatientService.deletePatientById(patientId);

                if (deleted) {
                    model.removeRow(row);
                    JOptionPane.showMessageDialog(null, "Patient deleted successfully");
                } else {
                    JOptionPane.showMessageDialog(null, "Failed to delete patient");
                }
            }

        };

        patientManagementTable.getColumnModel().getColumn(7).setCellRenderer(new TableActionCellRender());
        patientManagementTable.getColumnModel().getColumn(7).setCellEditor(new TableActionCellEditor(event));

    }

    private void setActiveTopButton(javax.swing.JButton activeBtn) {

        javax.swing.JButton[] buttons = {searchPt, addPt};

        for (javax.swing.JButton btn : buttons) {
            btn.setBackground(BTN_DEFAULT_BG);
            btn.setForeground(BTN_DEFAULT_FG);
        }

        activeBtn.setBackground(BTN_ACTIVE_BG);
        activeBtn.setForeground(BTN_ACTIVE_FG);
    }

    //Load users data in table >>
    private void loadPatientsIntoTable() {

        DefaultTableModel model = (DefaultTableModel) patientManagementTable.getModel();
        model.setRowCount(0); // clear table

        List<Patient> patients = PatientService.getAllPatients();

        for (Patient p : patients) {
            Object[] row = {
                p.getPatientId(),
                p.getFullName(),
                p.getAadhaar(),
                p.getDob(),
                p.getGender(),
                p.getContact(),
                "Yes",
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
        patentAadharNumber = new javax.swing.JTextField();
        addPt = new javax.swing.JButton();
        searchPt = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        patientManagementTable = new javax.swing.JTable();

        setBackground(new java.awt.Color(249, 250, 251));
        setBorder(javax.swing.BorderFactory.createMatteBorder(0, 1, 0, 0, new java.awt.Color(204, 204, 204)));

        jLabel1.setFont(new java.awt.Font("Verdana", 1, 36)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(51, 51, 51));
        jLabel1.setText("Patients Management");

        jLabel2.setFont(new java.awt.Font("Tahoma", 1, 24)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(102, 102, 102));
        jLabel2.setText("Manage patient records and information");

        jPanel1.setBackground(new java.awt.Color(245, 245, 245));

        patentAadharNumber.setFont(new java.awt.Font("Verdana", 0, 18)); // NOI18N
        patentAadharNumber.setToolTipText("Search by name, Aadhaar number, contact or ID\n");
        patentAadharNumber.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(102, 102, 255), 2));

        addPt.setBackground(new java.awt.Color(243, 244, 246));
        addPt.setFont(new java.awt.Font("Verdana", 0, 18)); // NOI18N
        addPt.setForeground(new java.awt.Color(51, 51, 51));
        addPt.setText("Register New Patient");
        addPt.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                addPtActionPerformed(evt);
            }
        });

        searchPt.setBackground(new java.awt.Color(51, 51, 255));
        searchPt.setFont(new java.awt.Font("Verdana", 0, 18)); // NOI18N
        searchPt.setForeground(new java.awt.Color(255, 255, 255));
        searchPt.setText("Search");
        searchPt.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                searchPtActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(27, 27, 27)
                .addComponent(patentAadharNumber, javax.swing.GroupLayout.DEFAULT_SIZE, 952, Short.MAX_VALUE)
                .addGap(18, 18, 18)
                .addComponent(searchPt, javax.swing.GroupLayout.PREFERRED_SIZE, 211, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(35, 35, 35)
                .addComponent(addPt, javax.swing.GroupLayout.PREFERRED_SIZE, 225, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(34, 34, 34))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addGap(25, 25, 25)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addComponent(addPt, javax.swing.GroupLayout.PREFERRED_SIZE, 56, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(patentAadharNumber)
                    .addComponent(searchPt, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(25, 25, 25))
        );

        jScrollPane1.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);

        patientManagementTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null}
            },
            new String [] {
                "Patient ID", "Name", "Aadhaar Number", "Age", "Gender", "Contact", "Registered", "Actions"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false, true
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        patientManagementTable.setRowHeight(50);
        patientManagementTable.setSelectionBackground(new java.awt.Color(242, 242, 242));
        patientManagementTable.getTableHeader().setReorderingAllowed(false);
        jScrollPane1.setViewportView(patientManagementTable);
        if (patientManagementTable.getColumnModel().getColumnCount() > 0) {
            patientManagementTable.getColumnModel().getColumn(0).setResizable(false);
            patientManagementTable.getColumnModel().getColumn(1).setResizable(false);
            patientManagementTable.getColumnModel().getColumn(2).setResizable(false);
            patientManagementTable.getColumnModel().getColumn(3).setResizable(false);
            patientManagementTable.getColumnModel().getColumn(4).setResizable(false);
            patientManagementTable.getColumnModel().getColumn(5).setResizable(false);
            patientManagementTable.getColumnModel().getColumn(6).setResizable(false);
            patientManagementTable.getColumnModel().getColumn(7).setResizable(false);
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
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 770, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(44, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void searchPtActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_searchPtActionPerformed
        // TODO add your handling code here:
        setActiveTopButton(searchPt);
        setActiveTopButton(searchPt);

        String aadhaar = patentAadharNumber.getText().trim();

        if (aadhaar.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Please enter Aadhaar number.");
            return;
        }

        Patient patient = PatientService.getPatientByAadhaar(aadhaar);

        if (patient == null) {
            JOptionPane.showMessageDialog(this,
                    "Patient not found.");
            return;
        }

        Patient_Profile pp = new Patient_Profile(patient);
        pp.setSize(1320, 1125);
        pp.setLocationRelativeTo(null);
        pp.setVisible(true);
        patentAadharNumber.setText("");

        // Your search logic here
        // filterDoctorTable();
    }//GEN-LAST:event_searchPtActionPerformed

    private void addPtActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_addPtActionPerformed
        // TODO add your handling code here:
        setActiveTopButton(addPt);

    PatientRegistration ptR =
            new PatientRegistration(() -> {

                // Refresh patient table in this panel
                loadPatientsIntoTable();

                // Refresh dashboard
                if (SessionManager.getHospitalDashboard() != null) {
                    SessionManager.getHospitalDashboard().refreshDashboard();
                }
            });

    ptR.setSize(1153, 1102);
    ptR.setResizable(false);
    ptR.setVisible(true);
    }//GEN-LAST:event_addPtActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton addPt;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTextField patentAadharNumber;
    private javax.swing.JTable patientManagementTable;
    private javax.swing.JButton searchPt;
    // End of variables declaration//GEN-END:variables
}
