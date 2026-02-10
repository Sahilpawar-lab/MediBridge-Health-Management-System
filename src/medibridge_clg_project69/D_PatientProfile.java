/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package medibridge_clg_project69;

import java.awt.Desktop;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import org.bson.Document;
import service.MedicalReportService;
import javax.swing.table.DefaultTableModel;
import java.util.List;
import service.ActivityService;
import service.PrescriptionService;
import util.SessionManager;

/**
 *
 * @author SAHIL PAWAR
 */
public class D_PatientProfile extends javax.swing.JFrame {

    private String patientAadhaar;
    private List<Document> reportList;
    private List<Document> prescriptionList;
    private List<Document> flatMedicineList = new ArrayList<>();

    /**
     * Creates new form D_PatientProfile
     */
    public D_PatientProfile(Document patientDoc) {
        initComponents();
        loadPatientInfo(patientDoc);

        patientAadhaar = patientDoc.getString("aadhaar");
        loadPrescriptions();
        loadMedicalReports();
        // Event for Prescription Table
        Patient_TableActionEvent DprescriptionEvent = new Patient_TableActionEvent() {
            @Override
            public void onviewRP(int row) {
                openPrescription(row);
            }
        };

        Patient_TableActionEvent DreportEvent = new Patient_TableActionEvent() {
            @Override
            public void onviewRP(int row) {
                try {
                    Document doc = reportList.get(row);
                    String path = doc.getString("filePath");

                    File file = new File(path);

                    if (!file.exists()) {
                        JOptionPane.showMessageDialog(D_PatientProfile.this,
                                "File not found on disk");
                        return;
                    }

                    Desktop.getDesktop().open(file);

                } catch (Exception e) {
                    e.printStackTrace();
                    JOptionPane.showMessageDialog(D_PatientProfile.this,
                            "Unable to open report");
                }
            }

        };

        // Apply to Prescription Table (column 4)
        DoctorPatientProfile_PTable.getColumnModel().getColumn(4)
                .setCellRenderer(new Patient_TableActionCellRender());
        DoctorPatientProfile_PTable.getColumnModel().getColumn(4)
                .setCellEditor(new Patient_TableActionCellEditor(DprescriptionEvent));

        // Apply to Report Table (column 3)
        DoctorPatientProfile_RTable.getColumnModel().getColumn(3)
                .setCellRenderer(new Patient_TableActionCellRender());
        DoctorPatientProfile_RTable.getColumnModel().getColumn(3)
                .setCellEditor(new Patient_TableActionCellEditor(DreportEvent));
    }

    private void openPrescription(int row) {
// SAFETY CHECK (must be first)
        if (row >= flatMedicineList.size()) {
            JOptionPane.showMessageDialog(this,
                    "Prescription data not loaded properly");
            return;
        }

        ActivityService.incrementReportView(
                SessionManager.getDoctorId(),
                jLabel1.getText(), // patient name
                patientAadhaar
        );
        Document rowDoc = flatMedicineList.get(row);

        Document p = (Document) rowDoc.get("prescription");
        Document m = (Document) rowDoc.get("medicine");

        String message
                = "Doctor: " + p.getString("doctorName") + "\n"
                + "Date: " + p.getString("date") + "\n\n"
                + "Symptoms:\n" + p.getString("symptoms") + "\n\n"
                + "Diagnosis:\n" + p.getString("diagnosis") + "\n\n"
                + "Medicine: " + m.getString("name") + "\n"
                + "Dosage: " + m.getString("dosage") + "\n"
                + "Duration: " + m.getString("duration") + "\n\n"
                + "Advice:\n" + p.getString("advice");

        JOptionPane.showMessageDialog(
                D_PatientProfile.this,
                message,
                "Prescription Details",
                JOptionPane.INFORMATION_MESSAGE
        );
    }

    private void loadMedicalReports() {

        reportList
                = MedicalReportService.getReportsByAadhaar(patientAadhaar);

        DefaultTableModel model
                = (DefaultTableModel) DoctorPatientProfile_RTable.getModel();

        model.setRowCount(0);

        for (Document d : reportList) {
            model.addRow(new Object[]{
                d.getString("reportType"),
                d.getString("fileName"),
                d.getString("uploadDate"),
                "View"
            });
        }
    }

    //load precsription to table:
    private void loadPrescriptions() {

        prescriptionList
                = PrescriptionService.getPrescriptionsByAadhaar(patientAadhaar);

        DefaultTableModel model
                = (DefaultTableModel) DoctorPatientProfile_PTable.getModel();

        model.setRowCount(0);
        flatMedicineList.clear();   // CRITICAL

        for (Document p : prescriptionList) {

            String doctorName = p.getString("doctorName");
            String date = p.getString("date");

            List<Document> meds
                    = (List<Document>) p.get("medicines");

            for (Document m : meds) {

                // UI row
                model.addRow(new Object[]{
                    doctorName,
                    m.getString("name"),
                    m.getString("dosage"),
                    date,
                    "View"
                });

                // LOGIC row (THIS WAS MISSING)
                Document rowMap = new Document();
                rowMap.put("prescription", p);
                rowMap.put("medicine", m);
                flatMedicineList.add(rowMap);
            }
        }

        System.out.println("Flat list size = " + flatMedicineList.size());
    }

    private D_PatientProfile() {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    private void loadPatientInfo(Document doc) {
        jLabel1.setText(doc.getString("fullName"));
        jLabel2.setText(doc.getString("contact"));
        jLabel3.setText(doc.getString("dob"));
        jLabel5.setText(doc.getString("email"));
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
        ViewSurgicalHistory = new javax.swing.JButton();
        jLabel6 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        DoctorPatientProfile_PTable = new javax.swing.JTable();
        jLabel7 = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        DoctorPatientProfile_RTable = new javax.swing.JTable();
        jButton1 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Patient Profile for Dr -by MediBridge");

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

        ViewSurgicalHistory.setBackground(new java.awt.Color(255, 255, 255));
        ViewSurgicalHistory.setFont(new java.awt.Font("Verdana", 0, 14)); // NOI18N
        ViewSurgicalHistory.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Hospital_Dashboard_Icons/icons8-eye-25.png"))); // NOI18N
        ViewSurgicalHistory.setText("View Surgical History");
        ViewSurgicalHistory.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ViewSurgicalHistoryActionPerformed(evt);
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
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addComponent(jLabel5)
                                .addGap(32, 32, 32)
                                .addComponent(jLabel2))
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addComponent(jLabel4)
                                .addGap(33, 33, 33)
                                .addComponent(jLabel3)))
                        .addContainerGap(807, Short.MAX_VALUE))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(jLabel1)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(ViewSurgicalHistory, javax.swing.GroupLayout.PREFERRED_SIZE, 218, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(39, 39, 39))))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(40, 40, 40)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, 43, Short.MAX_VALUE)
                    .addComponent(ViewSurgicalHistory, javax.swing.GroupLayout.DEFAULT_SIZE, 43, Short.MAX_VALUE))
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

        DoctorPatientProfile_PTable.setModel(new javax.swing.table.DefaultTableModel(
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
        DoctorPatientProfile_PTable.setRowHeight(50);
        DoctorPatientProfile_PTable.getTableHeader().setReorderingAllowed(false);
        jScrollPane1.setViewportView(DoctorPatientProfile_PTable);
        if (DoctorPatientProfile_PTable.getColumnModel().getColumnCount() > 0) {
            DoctorPatientProfile_PTable.getColumnModel().getColumn(0).setResizable(false);
            DoctorPatientProfile_PTable.getColumnModel().getColumn(1).setResizable(false);
            DoctorPatientProfile_PTable.getColumnModel().getColumn(2).setResizable(false);
            DoctorPatientProfile_PTable.getColumnModel().getColumn(3).setResizable(false);
            DoctorPatientProfile_PTable.getColumnModel().getColumn(4).setResizable(false);
        }

        jLabel7.setFont(new java.awt.Font("Verdana", 0, 18)); // NOI18N
        jLabel7.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Hospital_Dashboard_Icons/icons8-health-graph-28.png"))); // NOI18N
        jLabel7.setText("Medical Report History");

        DoctorPatientProfile_RTable.setModel(new javax.swing.table.DefaultTableModel(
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
        DoctorPatientProfile_RTable.setRowHeight(50);
        DoctorPatientProfile_RTable.getTableHeader().setReorderingAllowed(false);
        jScrollPane2.setViewportView(DoctorPatientProfile_RTable);
        if (DoctorPatientProfile_RTable.getColumnModel().getColumnCount() > 0) {
            DoctorPatientProfile_RTable.getColumnModel().getColumn(0).setResizable(false);
            DoctorPatientProfile_RTable.getColumnModel().getColumn(1).setResizable(false);
            DoctorPatientProfile_RTable.getColumnModel().getColumn(2).setResizable(false);
            DoctorPatientProfile_RTable.getColumnModel().getColumn(3).setResizable(false);
        }

        jButton1.setBackground(new java.awt.Color(51, 204, 0));
        jButton1.setFont(new java.awt.Font("Verdana", 0, 14)); // NOI18N
        jButton1.setForeground(new java.awt.Color(255, 255, 255));
        jButton1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Hospital_Dashboard_Icons/icons8-plus-24.png"))); // NOI18N
        jButton1.setText("Prescribe New Medicine");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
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
                    .addComponent(jLabel7)
                    .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 1235, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jLabel6)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jButton1))
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 1235, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(38, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel6)
                    .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE))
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

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        // TODO add your handling code here:
        PrescriptionGenerator pg = new PrescriptionGenerator(patientAadhaar, jLabel1.getText());
        pg.setVisible(true);
        pg.setSize(1100, 950);
        pg.setResizable(false);
    }//GEN-LAST:event_jButton1ActionPerformed

    private void ViewSurgicalHistoryActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ViewSurgicalHistoryActionPerformed
        // TODO add your handling code here:
        viewSurgery vsur = new viewSurgery();
        vsur.setSize(980, 950);
        vsur.setVisible(true);
    }//GEN-LAST:event_ViewSurgicalHistoryActionPerformed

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
            java.util.logging.Logger.getLogger(D_PatientProfile.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(D_PatientProfile.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(D_PatientProfile.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(D_PatientProfile.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new D_PatientProfile().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTable DoctorPatientProfile_PTable;
    private javax.swing.JTable DoctorPatientProfile_RTable;
    private javax.swing.JButton ViewSurgicalHistory;
    private javax.swing.JButton jButton1;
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
