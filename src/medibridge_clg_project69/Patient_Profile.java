/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package medibridge_clg_project69;

import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import model.Patient;
import org.bson.Document;
import service.PatientService;

/**
 *
 * @author SAHIL PAWAR
 */
public class Patient_Profile extends javax.swing.JFrame {

    private Patient currentPatient;
    private List<Document> reportList;
    private List<Document> prescriptionList;
    private String currentPatientId;

    /**
     * Creates new form Patient_Profile
     */
    public Patient_Profile() {
        initComponents();
        //Constructor >>
    }

    public Patient_Profile(Patient patient) {
        initComponents();
        this.currentPatient=patient;
        if (patient != null) {
            currentPatientId = patient.getPatientId(); // STORE ID
            loadPatientData(patient);
            loadPrescriptionTable(currentPatientId);
            loadReportTable(currentPatientId);
        }

        setupTableActions();
    }

    private void setupTableActions() {

        // =========================
        // Prescription View
        // =========================
        Patient_TableActionEvent prescriptionEvent
                = new Patient_TableActionEvent() {

            @Override
            public void onviewRP(int row) {

                try {

                    if (prescriptionList == null
                            || row >= prescriptionList.size()) {
                        return;
                    }

                    Document selectedPrescription
                            = prescriptionList.get(row);

                    new P_PrescriptionPreview(selectedPrescription)
                            .setVisible(true);

                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        };

        // =========================
        // Report View (PDF/JPG)
        // =========================
        Patient_TableActionEvent reportEvent
                = new Patient_TableActionEvent() {

            @Override
            public void onviewRP(int row) {

                try {

                    if (reportList == null
                            || row >= reportList.size()) {
                        JOptionPane.showMessageDialog(
                                null,
                                "Report not found.");
                        return;
                    }

                    Document selectedReport
                            = reportList.get(row);

                    String filePath
                            = selectedReport.getString("filePath");

                    if (filePath == null || filePath.isEmpty()) {
                        JOptionPane.showMessageDialog(
                                null,
                                "File path not available.");
                        return;
                    }

                    java.io.File file
                            = new java.io.File(filePath);

                    if (!file.exists()) {
                        JOptionPane.showMessageDialog(
                                null,
                                "File not found:\n"
                                + file.getAbsolutePath());
                        return;
                    }

                    java.awt.Desktop.getDesktop().open(file);

                } catch (Exception e) {
                    e.printStackTrace();
                    JOptionPane.showMessageDialog(
                            null,
                            "Error opening file.");
                }
            }
        };

        // Apply to Prescription Table
        HospitalPatientProfile_PTable
                .getColumnModel()
                .getColumn(4)
                .setCellRenderer(new Patient_TableActionCellRender());

        HospitalPatientProfile_PTable
                .getColumnModel()
                .getColumn(4)
                .setCellEditor(new Patient_TableActionCellEditor(prescriptionEvent));

        // Apply to Report Table
        HospitalPatientProfile_RTable
                .getColumnModel()
                .getColumn(3)
                .setCellRenderer(new Patient_TableActionCellRender());

        HospitalPatientProfile_RTable
                .getColumnModel()
                .getColumn(3)
                .setCellEditor(new Patient_TableActionCellEditor(reportEvent));
    }

    private void loadPatientData(Patient p) {

        if (p == null) {
            return;
        }

        jLabel1.setText(p.getFullName());
        jLabel2.setText(p.getContact());
        jLabel3.setText(p.getDob());
        jLabel5.setText(p.getEmail());

        jLabel4.setText("Age: " + calculateAge(p.getDob()));
    }

    private int calculateAge(String dob) {

        try {

            if (dob == null || dob.isEmpty()) {
                return 0;
            }

            java.time.format.DateTimeFormatter formatter
                    = java.time.format.DateTimeFormatter.ofPattern("dd/MM/yyyy");

            java.time.LocalDate birthDate
                    = java.time.LocalDate.parse(dob, formatter);

            java.time.LocalDate today
                    = java.time.LocalDate.now();

            return java.time.Period
                    .between(birthDate, today)
                    .getYears();

        } catch (Exception e) {
            return 0;
        }
    }

    private void loadPrescriptionTable(String patientId) {

        DefaultTableModel model
                = (DefaultTableModel) HospitalPatientProfile_PTable.getModel();

        model.setRowCount(0);

        prescriptionList
                = PatientService.getPrescriptionsByPatientId(patientId);

        for (Document doc : prescriptionList) {

            List<Document> medicines
                    = (List<Document>) doc.get("medicines");

            String medicineText = "";

            if (medicines != null) {
                for (Document med : medicines) {
                    medicineText += med.getString("name") + " - "
                            + med.getString("dosage") + " ("
                            + med.getString("duration") + "), ";
                }
            }

            model.addRow(new Object[]{
                doc.getString("doctorName"),
                medicineText,
                "-",
                doc.getString("date"),
                "View"
            });
        }
    }

    private void loadReportTable(String patientId) {

        DefaultTableModel model
                = (DefaultTableModel) HospitalPatientProfile_RTable.getModel();

        model.setRowCount(0);

        reportList
                = PatientService.getReportsByPatientId(patientId);

        for (Document doc : reportList) {

            model.addRow(new Object[]{
                doc.getString("reportType"),
                doc.getString("fileName"),
                doc.getString("uploadDate"),
                "View"
            });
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

        jPanel1 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jButton3 = new javax.swing.JButton();
        jLabel6 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        HospitalPatientProfile_PTable = new javax.swing.JTable();
        jLabel7 = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        HospitalPatientProfile_RTable = new javax.swing.JTable();
        addMedicalReportHospital = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Patient Profile -by MediBridge");

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));

        jPanel2.setBackground(new java.awt.Color(0, 0, 255));
        jPanel2.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(255, 255, 255), 2, true));

        jLabel1.setFont(new java.awt.Font("Verdana", 0, 24)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("Sahil Pawar");

        jLabel2.setFont(new java.awt.Font("Verdana", 0, 18)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Hospital_Dashboard_Icons/icons8-phone-24 (1).png"))); // NOI18N
        jLabel2.setText("+91 98765 43210");

        jLabel3.setFont(new java.awt.Font("Verdana", 0, 18)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(255, 255, 255));
        jLabel3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Hospital_Dashboard_Icons/icons8-calendar-24 (1).png"))); // NOI18N
        jLabel3.setText("March 15, 1990 ");

        jLabel4.setFont(new java.awt.Font("Verdana", 0, 18)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(255, 255, 255));
        jLabel4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Hospital_Dashboard_Icons/icons8-calendar-24 (1).png"))); // NOI18N
        jLabel4.setText("Age: 34 ");

        jLabel5.setFont(new java.awt.Font("Verdana", 0, 18)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(255, 255, 255));
        jLabel5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Hospital_Dashboard_Icons/icons8-email-24.png"))); // NOI18N
        jLabel5.setText("sahil.pawar@email.com");

        jButton3.setBackground(new java.awt.Color(255, 255, 255));
        jButton3.setFont(new java.awt.Font("Verdana", 0, 14)); // NOI18N
        jButton3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Hospital_Dashboard_Icons/icons8-eye-25.png"))); // NOI18N
        jButton3.setText("Add Surgical History");
        jButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton3ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(31, 31, 31)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(jLabel5)
                        .addGap(32, 32, 32)
                        .addComponent(jLabel2)
                        .addContainerGap(801, Short.MAX_VALUE))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addComponent(jLabel4)
                                .addGap(33, 33, 33)
                                .addComponent(jLabel3))
                            .addComponent(jLabel1))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jButton3, javax.swing.GroupLayout.PREFERRED_SIZE, 218, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(35, 35, 35))))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(40, 40, 40)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(jLabel1)
                        .addGap(18, 18, 18)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel3)
                            .addComponent(jLabel4)))
                    .addComponent(jButton3, javax.swing.GroupLayout.PREFERRED_SIZE, 44, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel5)
                    .addComponent(jLabel2))
                .addContainerGap(42, Short.MAX_VALUE))
        );

        jLabel6.setFont(new java.awt.Font("Verdana", 0, 18)); // NOI18N
        jLabel6.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Hospital_Dashboard_Icons/icons8-document-26.png"))); // NOI18N
        jLabel6.setText("Prescription History");

        HospitalPatientProfile_PTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null}
            },
            new String [] {
                "Doctor Name", "Medication", "Dosage", "DATE", "Report"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, true
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        HospitalPatientProfile_PTable.setRowHeight(50);
        HospitalPatientProfile_PTable.setShowVerticalLines(false);
        HospitalPatientProfile_PTable.getTableHeader().setReorderingAllowed(false);
        jScrollPane1.setViewportView(HospitalPatientProfile_PTable);
        if (HospitalPatientProfile_PTable.getColumnModel().getColumnCount() > 0) {
            HospitalPatientProfile_PTable.getColumnModel().getColumn(0).setResizable(false);
            HospitalPatientProfile_PTable.getColumnModel().getColumn(1).setResizable(false);
            HospitalPatientProfile_PTable.getColumnModel().getColumn(2).setResizable(false);
            HospitalPatientProfile_PTable.getColumnModel().getColumn(3).setResizable(false);
            HospitalPatientProfile_PTable.getColumnModel().getColumn(4).setResizable(false);
        }

        jLabel7.setFont(new java.awt.Font("Verdana", 0, 18)); // NOI18N
        jLabel7.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Hospital_Dashboard_Icons/icons8-health-graph-28.png"))); // NOI18N
        jLabel7.setText("Medical Report History");

        HospitalPatientProfile_RTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Report Type", "Description", "DATE", "View Report"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, true
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        HospitalPatientProfile_RTable.setRowHeight(50);
        HospitalPatientProfile_RTable.setShowVerticalLines(false);
        HospitalPatientProfile_RTable.getTableHeader().setReorderingAllowed(false);
        jScrollPane2.setViewportView(HospitalPatientProfile_RTable);
        if (HospitalPatientProfile_RTable.getColumnModel().getColumnCount() > 0) {
            HospitalPatientProfile_RTable.getColumnModel().getColumn(0).setResizable(false);
            HospitalPatientProfile_RTable.getColumnModel().getColumn(1).setResizable(false);
            HospitalPatientProfile_RTable.getColumnModel().getColumn(2).setResizable(false);
            HospitalPatientProfile_RTable.getColumnModel().getColumn(3).setResizable(false);
        }

        addMedicalReportHospital.setBackground(new java.awt.Color(51, 204, 0));
        addMedicalReportHospital.setFont(new java.awt.Font("Verdana", 0, 14)); // NOI18N
        addMedicalReportHospital.setForeground(new java.awt.Color(255, 255, 255));
        addMedicalReportHospital.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Hospital_Dashboard_Icons/icons8-plus-24.png"))); // NOI18N
        addMedicalReportHospital.setText("Add New Report");
        addMedicalReportHospital.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                addMedicalReportHospitalActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(33, 33, 33)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jLabel7)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(addMedicalReportHospital, javax.swing.GroupLayout.PREFERRED_SIZE, 191, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 1235, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel6)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 1235, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(32, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jLabel6)
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 361, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(28, 28, 28)
                        .addComponent(jLabel7))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(18, 18, 18)
                        .addComponent(addMedicalReportHospital, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 366, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(23, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
        // TODO add your handling code here:
        addSurgery asu = new addSurgery(currentPatient);
        asu.setSize(980, 940);
        asu.setVisible(true);
    }//GEN-LAST:event_jButton3ActionPerformed

    private void addMedicalReportHospitalActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_addMedicalReportHospitalActionPerformed
        // TODO add your handling code here:
        P_UploadReportpan pup = new P_UploadReportpan(
                currentPatient,
                () -> loadReportTable(currentPatient.getPatientId())
        );

        pup.setVisible(true);
        pup.setSize(1107, 793);
        pup.setResizable(false);
    }//GEN-LAST:event_addMedicalReportHospitalActionPerformed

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
            java.util.logging.Logger.getLogger(Patient_Profile.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Patient_Profile.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Patient_Profile.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Patient_Profile.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Patient_Profile().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTable HospitalPatientProfile_PTable;
    private javax.swing.JTable HospitalPatientProfile_RTable;
    private javax.swing.JButton addMedicalReportHospital;
    private javax.swing.JButton jButton3;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    // End of variables declaration//GEN-END:variables
}
