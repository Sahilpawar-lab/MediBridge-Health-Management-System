package service;

import com.mongodb.client.FindIterable;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import com.mongodb.client.model.Filters;
import com.mongodb.client.model.Updates;
import com.mongodb.client.result.UpdateResult;
import db.MongoConnection;
import java.util.ArrayList;
import java.util.List;
import model.Patient;
import org.bson.Document;

import java.util.UUID;

public class PatientService {

    private static MongoCollection<Document> getCollection() {
        MongoDatabase db = MongoConnection.getDatabase();
        return db.getCollection("patients");
    }

    public static String generatePatientId() {
        return "PT-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
    }

    public static String generateTempPassword() {
        return UUID.randomUUID().toString().substring(0, 6);
    }

    public static String generateUsername(String fullName) {
        return fullName.replaceAll(" ", "").toLowerCase()
                + (int) (Math.random() * 1000);
    }

    public static boolean registerPatient(Patient p) {
        try {
            Document doc = new Document();
            doc.put("patientId", p.getPatientId());
            doc.put("fullName", p.getFullName());
            doc.put("aadhaar", p.getAadhaar());
            doc.put("dob", p.getDob());
            doc.put("contact", p.getContact());
            doc.put("emergencyContact", p.getEmergencyContact());
            doc.put("email", p.getEmail());
            doc.put("gender", p.getGender());
            doc.put("bloodGroup", p.getBloodGroup());
            doc.put("address", p.getAddress());
            doc.put("username", p.getUsername());
            doc.put("tempPassword", p.getTempPassword());

            getCollection().insertOne(doc);
            return true;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    // Fetch all patients
    public static List<Patient> getAllPatients() {

        List<Patient> list = new ArrayList<>();

        try {
            FindIterable<Document> docs = getCollection().find();

            for (Document doc : docs) {
                Patient p = new Patient();
                p.setPatientId(doc.getString("patientId"));
                p.setFullName(doc.getString("fullName"));
                p.setAadhaar(doc.getString("aadhaar"));
                p.setDob(doc.getString("dob"));
                p.setContact(doc.getString("contact"));
                p.setGender(doc.getString("gender"));
                list.add(p);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    public static boolean deletePatientById(String patientId) {
        try {
            getCollection().deleteOne(new Document("patientId", patientId));
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    //patient login
    public static Document loginPatient(String username, String password) {

        MongoCollection<Document> collection = MongoConnection
                .getDatabase()
                .getCollection("patients");

        return collection.find(
                Filters.and(
                        Filters.eq("username", username),
                        Filters.eq("tempPassword", password)
                )
        ).first();
    }

    //PAtient Forget PAss with OTP >>
    public static boolean isPatientExists(String username) {
        MongoCollection<Document> collection = MongoConnection
                .getDatabase()
                .getCollection("patients");

        return collection.find(Filters.eq("username", username)).first() != null;
    }

    public static String getPatientEmail(String username) {
        MongoCollection<Document> collection = MongoConnection
                .getDatabase()
                .getCollection("patients");

        Document doc = collection.find(Filters.eq("username", username)).first();
        return doc.getString("email");
    }

    public static boolean updatePatientPassword(String username, String newPass) {
        MongoCollection<Document> collection = MongoConnection
                .getDatabase()
                .getCollection("patients");

        UpdateResult result = collection.updateOne(
                Filters.eq("username", username),
                Updates.set("tempPassword", newPass)
        );

        return result.getModifiedCount() > 0;
    }

    // in service.PatientService
    public static org.bson.Document getPatientByUsername(String username) {
        MongoCollection<Document> col
                = MongoConnection.getDatabase().getCollection("patients");

        return col.find(Filters.eq("username", username)).first();
    }

    public static Document getPatientByAadhaar(String aadhaar) {
        MongoCollection<Document> collection
                = MongoConnection.getDatabase().getCollection("patients");

        return collection.find(
                Filters.eq("aadhaar", aadhaar)
        ).first();
    }

}
