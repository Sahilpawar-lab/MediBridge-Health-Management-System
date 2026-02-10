/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package medibridge_clg_project69;

import java.awt.Desktop;
import java.io.File;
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
public class Patient_ViewProfile extends javax.swing.JFrame {

    private String currentPatientId;
    private List<Document> prescriptionList;
    private List<Document> reportList;
    

    /**
     * Creates new form Patient_ViewProfile
     */
    public Patient_ViewProfile() {
        initComponents();

        // Event for Prescription Table
        Patient_TableActionEvent PprescriptionEvent
                = new Patient_TableActionEvent() {

            @Override
            public void onviewRP(int row) {

                if (prescriptionList == null
                        || row >= prescriptionList.size()) {
                    return;
                }

                Document selectedPrescription
                        = prescriptionList.get(row);

                new P_PrescriptionPreview(selectedPrescription)
                        .setVisible(true);
            }
        };

        Patient_TableActionEvent PreportEvent
                = new Patient_TableActionEvent() {

            @Override
            public void onviewRP(int row) {

                if (reportList == null || row >= reportList.size()) {
                    return;
                }

                String filePath = reportList
                        .get(row)
                        .getString("filePath");

                if (filePath == null || filePath.isEmpty()) {
                    JOptionPane.showMessageDialog(
                            null,
                            "Report file not found!",
                            "Error",
                            JOptionPane.ERROR_MESSAGE
                    );
                    return;
                }

                try {

                    File file = new File(filePath);

                    if (!file.exists()) {
                        JOptionPane.showMessageDialog(
                                null,
                                "PDF file does not exist at location:\n" + filePath,
                                "File Missing",
                                JOptionPane.ERROR_MESSAGE
                        );
                        return;
                    }

                    Desktop.getDesktop().open(file);

                } catch (Exception e) {
                    e.printStackTrace();
                    JOptionPane.showMessageDialog(
                            null,
                            "Unable to open PDF",
                            "Error",
                            JOptionPane.ERROR_MESSAGE
                    );
                }
            }
        };

        // Apply to Prescription Table (column 4)
        PatientProfile_PTable.getColumnModel().getColumn(4)
                .setCellRenderer(new Patient_TableActionCellRender());
        PatientProfile_PTable.getColumnModel().getColumn(4)
                .setCellEditor(new Patient_TableActionCellEditor(PprescriptionEvent));

        // Apply to Report Table (column 3)
        PatientProfile_RTable.getColumnModel().getColumn(3)
                .setCellRenderer(new Patient_TableActionCellRender());
        PatientProfile_RTable.getColumnModel().getColumn(3)
                .setCellEditor(new Patient_TableActionCellEditor(PreportEvent));
    }

    public Patient_ViewProfile(Patient patient) {
        initComponents();

        if (patient != null) {
            currentPatientId = patient.getPatientId();
            loadPatientData(patient);
            loadPrescriptionTable(currentPatientId);
            loadReportTable(currentPatientId);
        }

        setupTableActions(); // move event setup here
    }

    private void loadPatientData(Patient p) {

        if (p == null) {
            return;
        }

        // Top blue header section
        jLabel1.setText(p.getFullName());      // Name
        jLabel3.setText(p.getDob());           // DOB
        jLabel2.setText(p.getContact());       // Phone
        jLabel5.setText(p.getEmail());         // Email

        //If you calculate age separately, set here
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
            e.printStackTrace();
            return 0;
        }
    }

    private void loadPrescriptionTable(String patientId) {

        DefaultTableModel model
                = (DefaultTableModel) PatientProfile_PTable.getModel();

        model.setRowCount(0);

        prescriptionList
                = PatientService.getPrescriptionsByPatientId(patientId);

        for (Document doc : prescriptionList) {

            List<Document> medicines
                    = (List<Document>) doc.get("medicines");

            if (medicines != null) {
                for (Document med : medicines) {

                    model.addRow(new Object[]{
                        doc.getString("doctorName"),
                        med.getString("name"),
                        med.getString("dosage") + " ("
                        + med.getString("duration") + ")",
                        doc.getString("date"),
                        "View"
                    });
                }
            }
        }
    }

    private void loadReportTable(String patientId) {

        DefaultTableModel model
                = (DefaultTableModel) PatientProfile_RTable.getModel();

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

    private void setupTableActions() {

        Patient_TableActionEvent PprescriptionEvent
                = new Patient_TableActionEvent() {

            @Override
            public void onviewRP(int row) {

                DefaultTableModel model
                        = (DefaultTableModel) PatientProfile_PTable.getModel();

                String doctorName = model.getValueAt(row, 0).toString();
                String medication = model.getValueAt(row, 1).toString();
                String dosage = model.getValueAt(row, 2).toString();
                String date = model.getValueAt(row, 3).toString();

                JOptionPane.showMessageDialog(
                        null,
                        "Doctor: " + doctorName
                        + "\nMedication: " + medication
                        + "\nDosage: " + dosage
                        + "\nDate: " + date,
                        "Prescription Details",
                        JOptionPane.INFORMATION_MESSAGE
                );
            }
        };

        Patient_TableActionEvent PreportEvent = new Patient_TableActionEvent() {
    @Override
    public void onviewRP(int row) {

        try {

            if (reportList == null || reportList.isEmpty()) {
                JOptionPane.showMessageDialog(null, "No reports found.");
                return;
            }

            Document selectedReport = reportList.get(row);

            String filePath = selectedReport.getString("filePath");

            if (filePath == null || filePath.isEmpty()) {
                JOptionPane.showMessageDialog(null, "File path not found.");
                return;
            }

            // Fix Windows path issue
            filePath = filePath.replace("\\", "/");

            java.io.File file = new java.io.File(filePath);

            if (!file.exists()) {
                JOptionPane.showMessageDialog(
                        null,
                        "File not found:\n" + file.getAbsolutePath()
                );
                return;
            }

            // Open file (PDF / JPG / any format)
            java.awt.Desktop.getDesktop().open(file);

        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(
                    null,
                    "Error opening file."
            );
        }
    }
};

        PatientProfile_PTable.getColumnModel().getColumn(4)
                .setCellRenderer(new Patient_TableActionCellRender());
        PatientProfile_PTable.getColumnModel().getColumn(4)
                .setCellEditor(new Patient_TableActionCellEditor(PprescriptionEvent));

        PatientProfile_RTable.getColumnModel().getColumn(3)
                .setCellRenderer(new Patient_TableActionCellRender());
        PatientProfile_RTable.getColumnModel().getColumn(3)
                .setCellEditor(new Patient_TableActionCellEditor(PreportEvent));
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
        jLabel6 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        PatientProfile_PTable = new javax.swing.JTable();
        jLabel7 = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        PatientProfile_RTable = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Patient's View Only Profile - by MediBridge");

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
                        .addComponent(jLabel2))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(jLabel4)
                        .addGap(33, 33, 33)
                        .addComponent(jLabel3))
                    .addComponent(jLabel1))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(40, 40, 40)
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(jLabel4))
                .addGap(18, 18, 18)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel5)
                    .addComponent(jLabel2))
                .addContainerGap(42, Short.MAX_VALUE))
        );

        jLabel6.setFont(new java.awt.Font("Verdana", 0, 18)); // NOI18N
        jLabel6.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Hospital_Dashboard_Icons/icons8-document-26.png"))); // NOI18N
        jLabel6.setText("Prescription History");

        PatientProfile_PTable.setModel(new javax.swing.table.DefaultTableModel(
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
        PatientProfile_PTable.setRowHeight(50);
        PatientProfile_PTable.setShowVerticalLines(false);
        PatientProfile_PTable.getTableHeader().setReorderingAllowed(false);
        jScrollPane1.setViewportView(PatientProfile_PTable);

        jLabel7.setFont(new java.awt.Font("Verdana", 0, 18)); // NOI18N
        jLabel7.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Hospital_Dashboard_Icons/icons8-health-graph-28.png"))); // NOI18N
        jLabel7.setText("Medical Report History");

        PatientProfile_RTable.setModel(new javax.swing.table.DefaultTableModel(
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
        PatientProfile_RTable.setRowHeight(50);
        PatientProfile_RTable.setShowVerticalLines(false);
        PatientProfile_RTable.getTableHeader().setReorderingAllowed(false);
        jScrollPane2.setViewportView(PatientProfile_RTable);

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(33, 33, 33)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel7)
                    .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 1235, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel6)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 1235, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jLabel6)
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 361, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(28, 28, 28)
                .addComponent(jLabel7)
                .addGap(18, 18, 18)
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
            java.util.logging.Logger.getLogger(Patient_ViewProfile.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Patient_ViewProfile.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Patient_ViewProfile.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Patient_ViewProfile.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Patient_ViewProfile().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTable PatientProfile_PTable;
    private javax.swing.JTable PatientProfile_RTable;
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
