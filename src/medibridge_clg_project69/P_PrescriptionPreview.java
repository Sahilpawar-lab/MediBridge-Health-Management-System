package medibridge_clg_project69;

import org.bson.Document;
import javax.swing.*;
import java.awt.*;
import java.util.List;
import service.PrescriptionPDFGenerator;

public class P_PrescriptionPreview extends JFrame {

    private Document prescription;

    public P_PrescriptionPreview(Document prescription) {

        this.prescription = prescription;

        setTitle("Prescription Details");
        setSize(600, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        // ---------- TEXT AREA ----------
        JTextArea area = new JTextArea();
        area.setEditable(false);
        area.setFont(new Font("Verdana", Font.PLAIN, 14));
        area.setLineWrap(true);
        area.setWrapStyleWord(true);
        area.setBackground(Color.WHITE);

        StringBuilder content = new StringBuilder();

        content.append("Patient: ")
                .append(prescription.getString("patientName"))
                .append("\n");

        content.append("Doctor: ")
                .append(prescription.getString("doctorName"))
                .append("\n");

        content.append("Date: ")
                .append(prescription.getString("date"))
                .append("\n\n");

        content.append("Diagnosis:\n")
                .append(prescription.getString("diagnosis"))
                .append("\n\n");

        content.append("Medicines:\n");

        List<Document> medicines =
                (List<Document>) prescription.get("medicines");

        if (medicines != null) {
            for (Document med : medicines) {
                content.append("- ")
                        .append(med.getString("name"))
                        .append(" | ")
                        .append(med.getString("dosage"))
                        .append(" | ")
                        .append(med.getString("duration"))
                        .append("\n");
            }
        }

        content.append("\nAdvice:\n")
                .append(prescription.getString("advice"));

        area.setText(content.toString());

        JScrollPane scrollPane = new JScrollPane(area);

        // ---------- DOWNLOAD BUTTON ----------
        JButton downloadBtn = new JButton("Download as PDF");

        // Font
        downloadBtn.setFont(new Font("Verdana", Font.PLAIN, 14));

        // Colors
        Color normalColor = new Color(34, 177, 76);
        Color hoverColor = new Color(28, 150, 60);

        downloadBtn.setBackground(normalColor);
        downloadBtn.setForeground(Color.WHITE);

        downloadBtn.setFocusPainted(false);
        downloadBtn.setBorderPainted(false);

        downloadBtn.setContentAreaFilled(false);
        downloadBtn.setOpaque(true);

        // Proper size
        downloadBtn.setPreferredSize(new Dimension(180, 35));

        // Hover effect
        downloadBtn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                downloadBtn.setBackground(hoverColor);
            }

            public void mouseExited(java.awt.event.MouseEvent evt) {
                downloadBtn.setBackground(normalColor);
            }
        });

        // Click action
        downloadBtn.addActionListener(e -> {
            PrescriptionPDFGenerator.generatePDF(prescription);
        });

        // ---------- BOTTOM PANEL ----------
        JPanel bottomPanel = new JPanel();
        bottomPanel.setBackground(Color.WHITE);
        bottomPanel.add(downloadBtn);

        // ---------- FRAME LAYOUT ----------
        setLayout(new BorderLayout());
        add(scrollPane, BorderLayout.CENTER);
        add(bottomPanel, BorderLayout.SOUTH);
    }
}