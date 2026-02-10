package service;

import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import com.mongodb.client.FindIterable;
import com.mongodb.client.model.Filters;
import com.mongodb.client.model.Updates;
import com.mongodb.client.result.UpdateResult;
import db.MongoConnection;
import model.Doctor;
import org.bson.Document;
import util.SessionManager;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class DoctorService {

    private static MongoCollection<Document> getCollection() {
        MongoDatabase db = MongoConnection.getDatabase();
        return db.getCollection("doctors");
    }

    // Auto generate Doctor ID
    public static String generateDoctorId() {
        return "DR-" + UUID.randomUUID().toString()
                .substring(0, 8).toUpperCase();
    }

    // Temporary password
    public static String generateTempPassword() {
        return UUID.randomUUID().toString().substring(0, 6);
    }

    // Register doctor
    public static boolean registerDoctor(Doctor d) {
        try {
            Document doc = new Document();
            doc.put("doctorId", d.getDoctorId());
            doc.put("fullName", d.getFullName());
            doc.put("specialization", d.getSpecialization());
            doc.put("qualification", d.getQualification());
            doc.put("licenseNumber", d.getLicenseNumber());
            doc.put("contact", d.getContact());
            doc.put("email", d.getEmail());
            doc.put("visitingHours", d.getVisitingHours());
            doc.put("department", d.getDepartment());
            doc.put("tempPassword", d.getTempPassword());
            doc.put("hospitalUsername", SessionManager.getHospitalUsername());
            

            getCollection().insertOne(doc);
            return true;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    // Fetch all doctors
    public static List<Doctor> getAllDoctors() {

        List<Doctor> list = new ArrayList<>();

        try {
            FindIterable<Document> docs = getCollection().find();

            for (Document doc : docs) {
                Doctor d = new Doctor();
                d.setDoctorId(doc.getString("doctorId"));
                d.setFullName(doc.getString("fullName"));
                d.setSpecialization(doc.getString("specialization"));
                d.setContact(doc.getString("contact"));
                d.setEmail(doc.getString("email"));
                list.add(d);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    // Delete doctor
    public static boolean deleteDoctorById(String doctorId) {
        try {
            getCollection().deleteOne(
                    Filters.eq("doctorId", doctorId)
            );
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    // Doctor Login
    public static Document loginDoctor(String id, String password) {


        MongoCollection<Document> collection =
                MongoConnection.getDatabase().getCollection("doctors");

        MongoCollection<Document> collection
                = MongoConnection.getDatabase().getCollection("doctors");

        return collection.find(
                Filters.and(
                        Filters.eq("doctorId", id),
                        Filters.eq("tempPassword", password)
                )
        ).first();
    }

    // Check if doctor exists
    public static boolean isDoctorExists(String doctorId) {
        MongoCollection<Document> collection =
                MongoConnection.getDatabase().getCollection("doctors");
        MongoCollection<Document> collection
                = MongoConnection.getDatabase().getCollection("doctors");

        return collection.find(
                Filters.eq("doctorId", doctorId)
        ).first() != null;
    }

    // Get doctor email
    public static String getDoctorEmail(String doctorId) {
        MongoCollection<Document> collection =
                MongoConnection.getDatabase().getCollection("doctors");
        MongoCollection<Document> collection
                = MongoConnection.getDatabase().getCollection("doctors");

        Document doc = collection.find(
                Filters.eq("doctorId", doctorId)
        ).first();

        return doc != null ? doc.getString("email") : null;
    }

    // Update doctor password (SINGLE SOURCE OF TRUTH)
    public static boolean updateDoctorPassword(String doctorId, String newPass) {

        MongoCollection<Document> collection =
                MongoConnection.getDatabase().getCollection("doctors");
        MongoCollection<Document> collection
                = MongoConnection.getDatabase().getCollection("doctors");

        UpdateResult result = collection.updateOne(
                Filters.eq("doctorId", doctorId),
                Updates.set("tempPassword", newPass)
        );

        return result.getModifiedCount() > 0;
    }

    // Get doctor by ID (for session loading)
    public static Document getDoctorById(String doctorId) {
        MongoCollection<Document> collection =
                MongoConnection.getDatabase().getCollection("doctors");
        MongoCollection<Document> collection
                = MongoConnection.getDatabase().getCollection("doctors");

        return collection.find(
                Filters.eq("doctorId", doctorId)
        ).first();
    }

    // Get doctors by hospital username (for Patient search flow)
    public static List<Document> getDoctorsByHospitalUsername(String hospitalUsername) {

        MongoCollection<Document> collection
                = MongoConnection.getDatabase().getCollection("doctors");

        return collection.find(
                Filters.eq("hospitalUsername", hospitalUsername)
        ).into(new ArrayList<>());
    }

    // ==========================
    //  Get Doctors by Hospital
    // ==========================
    public static List<Doctor> getDoctorsByHospital(String hospitalUsername) {

        MongoCollection<Document> collection
                = MongoConnection.getDatabase()
                        .getCollection("doctors");

        List<Doctor> doctorList = new ArrayList<>();

        List<Document> docs = collection
                .find(Filters.eq("hospitalUsername", hospitalUsername))
                .into(new ArrayList<>());

        for (Document doc : docs) {

            Doctor d = new Doctor();

            d.setDoctorId(doc.getString("doctorId"));
            d.setFullName(doc.getString("fullName"));
            d.setSpecialization(doc.getString("specialization"));
            d.setContact(doc.getString("contact"));
            d.setEmail(doc.getString("email"));

            doctorList.add(d);
        }

        return doctorList;
    }
}
