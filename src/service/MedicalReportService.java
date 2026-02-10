package service;

import com.mongodb.client.FindIterable;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import com.mongodb.client.model.Filters;
import db.MongoConnection;
import org.bson.Document;

import java.util.ArrayList;
import java.util.List;

public class MedicalReportService {

    private static MongoCollection<Document> getCollection() {
        MongoDatabase db = MongoConnection.getDatabase();
        return db.getCollection("medical_reports");
    }

    public static void addReport(Document reportDoc,
            String uploadedByRole,
            String uploadedByName) {

        reportDoc.put("uploadedByRole", uploadedByRole);
        reportDoc.put("uploadedByName", uploadedByName);

        // 🔥 ADD THIS
        reportDoc.put("hospitalUsername",
                util.SessionManager.getHospitalUsername());

        getCollection().insertOne(reportDoc);

        // 🔥 Log activity automatically
        service.ActivityService.logHospitalActivity(
                util.SessionManager.getHospitalUsername(),
                "Medical Record",
                "Report uploaded for patient Aadhaar: "
                + reportDoc.getString("patientAadhaar")
        );
    }

    public static List<Document> getReportsByAadhaar(String aadhaar) {
        MongoCollection<Document> col
                = MongoConnection.getDatabase().getCollection("medical_reports");

        List<Document> list = new ArrayList<>();

        FindIterable<Document> docs
                = col.find(Filters.eq("patientAadhaar", aadhaar));

        for (Document d : docs) {
            list.add(d);
        }

        return list;
    }

    public static List<Document> getAllReports() {
        MongoCollection<Document> col
                = MongoConnection.getDatabase().getCollection("medical_reports");

        List<Document> list = new ArrayList<>();
        for (Document d : col.find()) {
            list.add(d);
        }
        return list;
    }

    public static int getReportCountByHospital(String hospitalUsername) {

        MongoCollection<Document> reportCol
                = MongoConnection.getCollection("medical_reports");

        MongoCollection<Document> doctorCol
                = MongoConnection.getCollection("doctors");

        int count = 0;

        for (Document report : reportCol.find()) {

            String role = report.getString("uploadedByRole");
            String uploader = report.getString("uploadedByName");

            // If uploaded by Doctor
            if ("Doctor".equalsIgnoreCase(role)) {

                Document doctor = doctorCol.find(
                        new Document("fullName", uploader)
                ).first();

                if (doctor != null
                        && hospitalUsername.equals(
                                doctor.getString("hospitalUsername"))) {
                    count++;
                }
            }

            // If uploaded directly by Hospital
            if ("Hospital".equalsIgnoreCase(role)) {

                if (hospitalUsername.equals(uploader)) {
                    count++;
                }
            }
        }

        return count;
    }
}
