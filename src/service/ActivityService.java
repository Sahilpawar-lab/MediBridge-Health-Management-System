package service;

import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import db.MongoConnection;
import org.bson.Document;
import util.SessionManager;

import static com.mongodb.client.model.Filters.eq;
import static com.mongodb.client.model.Updates.*;

import java.util.ArrayList;
import java.util.List;

public class ActivityService {

    // ================= DOCTOR COLLECTION =================
    private static MongoCollection<Document> getDoctorCol() {
        MongoDatabase db = MongoConnection.getDatabase();
        return db.getCollection("doctor_activity");
    }

    // ================= HOSPITAL COLLECTION =================
    private static MongoCollection<Document> getHospitalCol() {
        MongoDatabase db = MongoConnection.getDatabase();
        return db.getCollection("hospital_activities");
    }

    // ======================================================
    // 🔵 DOCTOR FUNCTIONS
    // ======================================================
    public static void initDoctor(String doctorId, String doctorName) {
        Document doc = getDoctorCol().find(eq("doctorId", doctorId)).first();
        if (doc == null) {
            Document d = new Document("doctorId", doctorId)
                    .append("doctorName", doctorName)
                    .append("patientsVisited", 0)
                    .append("prescriptionsIssued", 0)
                    .append("reportsViewed", 0)
                    .append("recentActivities", new ArrayList<>());
            getDoctorCol().insertOne(d);
        }
    }

    public static void incrementPatientVisit(String doctorId,
            String patientName,
            String aadhaar) {

        Document activity = new Document()
                .append("type", "PATIENT_VISIT")
                .append("patientName", patientName)
                .append("aadhaar", aadhaar)
                .append("timestamp", System.currentTimeMillis());

        getDoctorCol().updateOne(
                eq("doctorId", doctorId),
                combine(
                        inc("patientsVisited", 1),
                        push("recentActivities", activity)
                )
        );
    }

    public static void incrementPrescription(String doctorId,
            String patientName,
            String aadhaar) {

        Document activity = new Document()
                .append("type", "PRESCRIPTION")
                .append("patientName", patientName)
                .append("aadhaar", aadhaar)
                .append("timestamp", System.currentTimeMillis());

        getDoctorCol().updateOne(
                eq("doctorId", doctorId),
                combine(
                        inc("prescriptionsIssued", 1),
                        push("recentActivities", activity)
                )
        );
    }

    public static void incrementReportView(String doctorId,
            String patientName,
            String aadhaar) {

        Document activity = new Document()
                .append("type", "REPORT_VIEW")
                .append("patientName", patientName)
                .append("aadhaar", aadhaar)
                .append("timestamp", System.currentTimeMillis());

        getDoctorCol().updateOne(
                eq("doctorId", doctorId),
                combine(
                        inc("reportsViewed", 1),
                        push("recentActivities", activity)
                )
        );
    }

    public static Document getStats(String doctorId) {
        return getDoctorCol().find(eq("doctorId", doctorId)).first();
    }

    // ======================================================
    // 🔴 HOSPITAL FUNCTIONS
    // ======================================================
    public static void logHospitalActivity(String hospitalUsername,
            String title,
            String description) {

        if (hospitalUsername == null) {
            System.out.println("⚠ Hospital username is NULL");
            return;
        }

        Document doc = new Document();
        doc.put("hospitalUsername", hospitalUsername);
        doc.put("title", title);
        doc.put("description", description);
        doc.put("timestamp",
                java.time.LocalDateTime.now().toString());

        getHospitalCol().insertOne(doc);
    }

    // 🔥 UNIVERSAL LOG METHOD (Use This Everywhere)
    public static void log(String title, String description) {

        logHospitalActivity(
                SessionManager.getHospitalUsername(),
                title,
                description
        );
    }

    public static List<Document> getHospitalActivities(String hospitalUsername) {

        return getHospitalCol()
                .find(new Document("hospitalUsername", hospitalUsername))
                .sort(new Document("_id", -1))
                .into(new ArrayList<>());
    }
}
