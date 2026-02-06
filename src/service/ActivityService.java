package service;

import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import db.MongoConnection;
import org.bson.Document;

import static com.mongodb.client.model.Filters.eq;
import static com.mongodb.client.model.Updates.*;

import java.util.ArrayList;

public class ActivityService {

    private static MongoCollection<Document> getCol() {
        MongoDatabase db = MongoConnection.getDatabase();
        return db.getCollection("doctor_activity");
    }

    // Call once on login
    public static void initDoctor(String doctorId, String doctorName) {
        Document doc = getCol().find(eq("doctorId", doctorId)).first();
        if (doc == null) {
            Document d = new Document("doctorId", doctorId)
                    .append("doctorName", doctorName)
                    .append("patientsVisited", 0)
                    .append("prescriptionsIssued", 0)
                    .append("reportsViewed", 0)
                    .append("recentActivities", new ArrayList<>());
            getCol().insertOne(d);
        }
    }

    // 1. Patient searched
    public static void incrementPatientVisit(String doctorId,
                                              String patientName,
                                              String aadhaar) {

        Document activity = new Document()
                .append("type", "PATIENT_VISIT")
                .append("patientName", patientName)
                .append("aadhaar", aadhaar)
                .append("timestamp", System.currentTimeMillis());

        getCol().updateOne(
                eq("doctorId", doctorId),
                combine(
                        inc("patientsVisited", 1),
                        push("recentActivities", activity)
                )
        );
    }

    // 2. Prescription issued
    public static void incrementPrescription(String doctorId,
                                             String patientName,
                                             String aadhaar) {

        Document activity = new Document()
                .append("type", "PRESCRIPTION")
                .append("patientName", patientName)
                .append("aadhaar", aadhaar)
                .append("timestamp", System.currentTimeMillis());

        getCol().updateOne(
                eq("doctorId", doctorId),
                combine(
                        inc("prescriptionsIssued", 1),
                        push("recentActivities", activity)
                )
        );
    }

    // 3. Report viewed
    public static void incrementReportView(String doctorId,
                                           String patientName,
                                           String aadhaar) {

        Document activity = new Document()
                .append("type", "REPORT_VIEW")
                .append("patientName", patientName)
                .append("aadhaar", aadhaar)
                .append("timestamp", System.currentTimeMillis());

        getCol().updateOne(
                eq("doctorId", doctorId),
                combine(
                        inc("reportsViewed", 1),
                        push("recentActivities", activity)
                )
        );
    }

    // Dashboard fetch
    public static Document getStats(String doctorId) {
        return getCol().find(eq("doctorId", doctorId)).first();
    }
}
