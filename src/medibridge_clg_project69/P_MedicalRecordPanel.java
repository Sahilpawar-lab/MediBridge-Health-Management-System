/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package medibridge_clg_project69;

import java.awt.Desktop;
import java.io.File;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import javax.swing.JOptionPane;
import org.bson.Document;
import service.PatientService;
import util.SessionManager;
import service.MedicalReportService;
import util.SessionManager;
import org.bson.Document;
import javax.swing.table.DefaultTableModel;
import java.util.List;


import service.PrescriptionService;


/**
 *
 * @author SAHIL PAWAR
 */
public class P_MedicalRecordPanel extends javax.swing.JPanel {

    /**
     * Creates new form P_MedicalRecordPanel
     */
    public P_MedicalRecordPanel() {
        initComponents();
        //Constructor :>>
        loadPatientSessionData();
        loadMedicalReports();
<<<<<<< HEAD
=======
        loadPrescriptions();
>>>>>>> 826f6d9 (Initial commit - MediBridge project setup)

        // Event for Prescription Table
        Patient_TableActionEvent prescriptionEvent = new Patient_TableActionEvent() {
            @Override
            public void onviewRP(int row) {
<<<<<<< HEAD
                JOptionPane.showMessageDialog(
                        null,
                        "Prescription row clicked: " + row,
                        "Prescription",
                        JOptionPane.INFORMATION_MESSAGE
                );
            }
        };

        Patient_TableActionEvent reportEvent = new Patient_TableActionEvent() {
            @Override
            public void onviewRP(int row) {
                String fileName
                        = p_ReportHistoryTable.getValueAt(row, 1).toString();

                String aadhaar = SessionManager.getPatientAadhaar();
                List<Document> reports
                        = MedicalReportService.getReportsByAadhaar(aadhaar);

=======

                String aadhaar = SessionManager.getPatientAadhaar();

                List<Document> prescriptions
                        = PrescriptionService.getPrescriptionsByAadhaar(aadhaar);

                // Because multiple rows per prescription,
                // we calculate index
                int prescriptionIndex = row; // simple version

                Document selectedPrescription
                        = prescriptions.get(prescriptionIndex);

                new P_PrescriptionPreview(selectedPrescription)
                        .setVisible(true);
            }
        };

        Patient_TableActionEvent reportEvent = new Patient_TableActionEvent() {
            @Override
            public void onviewRP(int row) {
                String fileName
                        = p_ReportHistoryTable.getValueAt(row, 1).toString();

                String aadhaar = SessionManager.getPatientAadhaar();
                List<Document> reports
                        = MedicalReportService.getReportsByAadhaar(aadhaar);

>>>>>>> 826f6d9 (Initial commit - MediBridge project setup)
                String path = reports.get(row).getString("filePath");

                try {
                    Desktop.getDesktop().open(new File(path));
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }

        };

        // Apply to Prescription Table (column 4)
        p_PrescriptionHistoryTable.getColumnModel().getColumn(4)
                .setCellRenderer(new Patient_TableActionCellRender());
        p_PrescriptionHistoryTable.getColumnModel().getColumn(4)
                .setCellEditor(new Patient_TableActionCellEditor(prescriptionEvent));

        // Apply to Report Table (column 3)
        p_ReportHistoryTable.getColumnModel().getColumn(3)
                .setCellRenderer(new Patient_TableActionCellRender());
        p_ReportHistoryTable.getColumnModel().getColumn(3)
                .setCellEditor(new Patient_TableActionCellEditor(reportEvent));
    }

    private void loadPatientSessionData() {
        try {
            String username = SessionManager.getPatientUsername();
            Document patientDoc = PatientService.getPatientByUsername(username);

            if (patientDoc != null) {
                String fullName = patientDoc.getString("fullName");
                String aadhaar = patientDoc.getString("aadhaar");

                // Mask Aadhaar: XXXX-XXXX-1234
                String maskedAadhaar = "XXXX-XXXX-" + aadhaar.substring(aadhaar.length() - 4);

                patientName.setText("Welcome, " + fullName);
                patientsAadharNumber.setText(maskedAadhaar);
            }

            // Current date time
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd MMM yyyy, hh:mm a");
            String now = LocalDateTime.now().format(formatter);
            datetimeTxt.setText(now);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    //Medical records>>
    private void loadMedicalReports() {
        String aadhaar = SessionManager.getPatientAadhaar();
        List<Document> reports = MedicalReportService.getReportsByAadhaar(aadhaar);

        DefaultTableModel model
                = (DefaultTableModel) p_ReportHistoryTable.getModel();
        model.setRowCount(0);

        for (Document doc : reports) {
            model.addRow(new Object[]{
                doc.getString("reportType"),
                doc.getString("fileName"),
                doc.getString("uploadDate"),
                "View"
            });
        }
    }
<<<<<<< HEAD
=======

    private void loadPrescriptions() {

        String aadhaar = SessionManager.getPatientAadhaar();

        List<Document> prescriptions
                = PrescriptionService.getPrescriptionsByAadhaar(aadhaar);

        DefaultTableModel model
                = (DefaultTableModel) p_PrescriptionHistoryTable.getModel();

        model.setRowCount(0);

        for (Document doc : prescriptions) {

            List<Document> medicines
                    = (List<Document>) doc.get("medicines");

            for (Document med : medicines) {

                model.addRow(new Object[]{
                    doc.getString("doctorName"),
                    med.getString("name"),
                    med.getString("dosage") + " (" + med.getString("duration") + ")",
                    doc.getString("date"),
                    "View"
                });
            }
        }
    }
>>>>>>> 826f6d9 (Initial commit - MediBridge project setup)

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel2 = new javax.swing.JLabel();
        datetimeTxt = new javax.swing.JLabel();
        patientName = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        p_ReportHistoryTable = new javax.swing.JTable();
        jScrollPane1 = new javax.swing.JScrollPane();
        p_PrescriptionHistoryTable = new javax.swing.JTable();
        AddreportDoc = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        patientsAadharNumber = new javax.swing.JLabel();

        setBackground(new java.awt.Color(249, 250, 251));

        jLabel2.setFont(new java.awt.Font("Verdana", 0, 14)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(102, 102, 102));
        jLabel2.setText("Last Login");

        datetimeTxt.setFont(new java.awt.Font("Verdana", 0, 18)); // NOI18N
        datetimeTxt.setForeground(new java.awt.Color(102, 102, 102));
        datetimeTxt.setText("Dec 29, 2024 10:30 AM");

        patientName.setFont(new java.awt.Font("Verdana", 1, 24)); // NOI18N
        patientName.setText("Welcome, Sahil Pawar");

        jLabel3.setForeground(new java.awt.Color(204, 204, 204));
        jLabel3.setText("_______________________________________________________________________________________________________________________________________________________________________________________________________________________________");

        jLabel5.setFont(new java.awt.Font("Verdana", 0, 18)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(102, 102, 102));
        jLabel5.setText("View and download your medical history  ");

        jLabel4.setFont(new java.awt.Font("Verdana", 1, 24)); // NOI18N
        jLabel4.setText("My Medical Records ");

        jLabel6.setFont(new java.awt.Font("Verdana", 0, 18)); // NOI18N
        jLabel6.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Hospital_Dashboard_Icons/icons8-document-26.png"))); // NOI18N
        jLabel6.setText("Prescription History");

        jLabel7.setFont(new java.awt.Font("Verdana", 0, 18)); // NOI18N
        jLabel7.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Hospital_Dashboard_Icons/icons8-health-graph-28.png"))); // NOI18N
        jLabel7.setText("Medical Report History");

        p_ReportHistoryTable.setFont(new java.awt.Font("Verdana", 1, 14)); // NOI18N
        p_ReportHistoryTable.setModel(new javax.swing.table.DefaultTableModel(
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
        p_ReportHistoryTable.setRowHeight(50);
        p_ReportHistoryTable.getTableHeader().setReorderingAllowed(false);
        jScrollPane2.setViewportView(p_ReportHistoryTable);
        if (p_ReportHistoryTable.getColumnModel().getColumnCount() > 0) {
            p_ReportHistoryTable.getColumnModel().getColumn(0).setResizable(false);
            p_ReportHistoryTable.getColumnModel().getColumn(1).setResizable(false);
            p_ReportHistoryTable.getColumnModel().getColumn(2).setResizable(false);
            p_ReportHistoryTable.getColumnModel().getColumn(3).setResizable(false);
        }

        p_PrescriptionHistoryTable.setModel(new javax.swing.table.DefaultTableModel(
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
                false, true, false, false, true
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        p_PrescriptionHistoryTable.setRowHeight(50);
        p_PrescriptionHistoryTable.getTableHeader().setReorderingAllowed(false);
        jScrollPane1.setViewportView(p_PrescriptionHistoryTable);
        if (p_PrescriptionHistoryTable.getColumnModel().getColumnCount() > 0) {
            p_PrescriptionHistoryTable.getColumnModel().getColumn(0).setResizable(false);
            p_PrescriptionHistoryTable.getColumnModel().getColumn(1).setResizable(false);
            p_PrescriptionHistoryTable.getColumnModel().getColumn(2).setResizable(false);
            p_PrescriptionHistoryTable.getColumnModel().getColumn(3).setResizable(false);
            p_PrescriptionHistoryTable.getColumnModel().getColumn(4).setResizable(false);
        }

        AddreportDoc.setBackground(new java.awt.Color(51, 204, 0));
        AddreportDoc.setFont(new java.awt.Font("Verdana", 0, 14)); // NOI18N
        AddreportDoc.setForeground(new java.awt.Color(255, 255, 255));
        AddreportDoc.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Hospital_Dashboard_Icons/icons8-plus-24.png"))); // NOI18N
        AddreportDoc.setText("Add New Report");
        AddreportDoc.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                AddreportDocActionPerformed(evt);
            }
        });

        jLabel1.setFont(new java.awt.Font("Verdana", 0, 18)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(102, 102, 102));
        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Patient_Dashboard_Icons/icons8-shield-25 (1).png"))); // NOI18N
        jLabel1.setText("Patient ID: ");

        patientsAadharNumber.setFont(new java.awt.Font("Verdana", 0, 18)); // NOI18N
        patientsAadharNumber.setForeground(new java.awt.Color(102, 102, 102));
        patientsAadharNumber.setText("XXXX-XXXX-8765");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jLabel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(layout.createSequentialGroup()
                .addGap(48, 48, 48)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(patientName)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel1)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(patientsAadharNumber, javax.swing.GroupLayout.PREFERRED_SIZE, 217, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel2, javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(datetimeTxt, javax.swing.GroupLayout.Alignment.TRAILING))
                .addGap(36, 36, 36))
            .addGroup(layout.createSequentialGroup()
                .addGap(49, 49, 49)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel7)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(AddreportDoc, javax.swing.GroupLayout.PREFERRED_SIZE, 191, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jLabel6)
                    .addComponent(jLabel5)
                    .addComponent(jLabel4)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 1445, Short.MAX_VALUE)
                    .addComponent(jScrollPane2))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(patientName)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(patientsAadharNumber, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 29, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(datetimeTxt, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(12, 12, 12)
                .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(33, 33, 33)
                .addComponent(jLabel4)
                .addGap(0, 0, 0)
                .addComponent(jLabel5)
                .addGap(18, 18, 18)
                .addComponent(jLabel6)
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 361, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(38, 38, 38)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel7)
                    .addComponent(AddreportDoc, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(13, 13, 13)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 331, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(474, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void AddreportDocActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_AddreportDocActionPerformed
        // TODO add your handling code here:
        P_UploadReportpan pup = new P_UploadReportpan();
        pup.setVisible(true);
        pup.setSize(1107, 793);
        pup.setResizable(false);
    }//GEN-LAST:event_AddreportDocActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton AddreportDoc;
    private javax.swing.JLabel datetimeTxt;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTable p_PrescriptionHistoryTable;
    private javax.swing.JTable p_ReportHistoryTable;
    private javax.swing.JLabel patientName;
    private javax.swing.JLabel patientsAadharNumber;
    // End of variables declaration//GEN-END:variables
}
