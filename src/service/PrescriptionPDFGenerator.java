package service;

import com.itextpdf.text.Element;
import com.itextpdf.text.Font;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.BaseColor;
import com.itextpdf.text.pdf.PdfWriter;

import org.bson.Document;

import java.io.File;
import java.io.FileOutputStream;
import java.util.List;

public class PrescriptionPDFGenerator {

    public static void generatePDF(Document prescription) {

        try {

            // Create directory if not exists
            String folderPath = "C:/medibridge/prescriptions/";
            File folder = new File(folderPath);
            if (!folder.exists()) {
                folder.mkdirs();
            }

            String filePath = folderPath
                    + prescription.getString("prescriptionId")
                    + ".pdf";

            // Use FULLY QUALIFIED name to avoid conflict
            com.itextpdf.text.Document pdfDocument =
                    new com.itextpdf.text.Document();

            PdfWriter.getInstance(pdfDocument,
                    new FileOutputStream(filePath));

            pdfDocument.open();

            // ---------- Fonts ----------
            Font titleFont =
                    new Font(Font.FontFamily.HELVETICA, 20, Font.BOLD);

            Font sectionFont =
                    new Font(Font.FontFamily.HELVETICA, 14, Font.BOLD);

            Font normalFont =
                    new Font(Font.FontFamily.HELVETICA, 12);

            // ---------- Title ----------
            Paragraph title =
                    new Paragraph("MediBridge Digital Prescription",
                            titleFont);

            title.setAlignment(Element.ALIGN_CENTER);
            pdfDocument.add(title);
            pdfDocument.add(new Paragraph(" "));

            // ---------- Patient Info ----------
            pdfDocument.add(new Paragraph(
                    "Patient: "
                            + prescription.getString("patientName"),
                    normalFont));

            pdfDocument.add(new Paragraph(
                    "Doctor: "
                            + prescription.getString("doctorName"),
                    normalFont));

            pdfDocument.add(new Paragraph(
                    "Date: "
                            + prescription.getString("date"),
                    normalFont));

            pdfDocument.add(new Paragraph(" "));

            // ---------- Diagnosis ----------
            pdfDocument.add(new Paragraph("Diagnosis:", sectionFont));
            pdfDocument.add(new Paragraph(
                    safe(prescription.getString("diagnosis")),
                    normalFont));

            pdfDocument.add(new Paragraph(" "));

            // ---------- Medicines ----------
            pdfDocument.add(new Paragraph("Medicines:", sectionFont));

            List<Document> medicines =
                    (List<Document>) prescription.get("medicines");

            if (medicines != null) {
                for (Document med : medicines) {

                    pdfDocument.add(new Paragraph(
                            "- "
                                    + safe(med.getString("name"))
                                    + " | "
                                    + safe(med.getString("dosage"))
                                    + " | "
                                    + safe(med.getString("duration")),
                            normalFont
                    ));
                }
            }

            pdfDocument.add(new Paragraph(" "));

            // ---------- Advice ----------
            pdfDocument.add(new Paragraph("Advice:", sectionFont));
            pdfDocument.add(new Paragraph(
                    safe(prescription.getString("advice")),
                    normalFont));

            pdfDocument.add(new Paragraph(" "));
            pdfDocument.add(new Paragraph(
                    "Signature: _________________________",
                    normalFont));

            pdfDocument.close();

            javax.swing.JOptionPane.showMessageDialog(
                    null,
                    "PDF Downloaded Successfully!\nLocation:\n" + filePath
            );

        } catch (Exception e) {
            e.printStackTrace();
            javax.swing.JOptionPane.showMessageDialog(
                    null,
                    "Error generating PDF: " + e.getMessage()
            );
        }
    }

    // Utility to avoid NullPointerException
    private static String safe(String value) {
        return value == null ? "" : value;
    }
}