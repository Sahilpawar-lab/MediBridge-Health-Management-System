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

    // ==========================
    // Centralized Collection Access
    // ==========================
    private static MongoCollection<Document> getCollection() {
        MongoDatabase db = MongoConnection.getDatabase();
        return db.getCollection("doctors");
    }

    // ==========================
    // ID & Password Generation
    // ==========================
    public static String generateDoctorId() {
        return "DR-" + UUID.randomUUID()
                .toString()
                .substring(0, 8)
                .toUpperCase();
    }

    public static String generateTempPassword() {
        return UUID.randomUUID()
                .toString()
                .substring(0, 6);
    }

    // ==========================
    // Register Doctor
    // ==========================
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

            // VERY IMPORTANT → Hospital Ownership Mapping
            doc.put("hospitalUsername",
                    SessionManager.getHospitalUsername());

            getCollection().insertOne(doc);

            return true;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    // ==========================
    // Fetch All Doctors (No Filter)
    // ==========================
    public static List<Doctor> getAllDoctors() {

        List<Doctor> list = new ArrayList<>();

        try {

            FindIterable<Document> docs
                    = getCollection().find();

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

    // ==========================
    // Delete Doctor
    // ==========================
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

    // ==========================
    // Doctor Login
    // ==========================
    public static Document loginDoctor(String id, String password) {

        return getCollection().find(
                Filters.and(
                        Filters.eq("doctorId", id),
                        Filters.eq("tempPassword", password)
                )
        ).first();
    }

    // ==========================
    // Check Doctor Exists
    // ==========================
    public static boolean isDoctorExists(String doctorId) {

        return getCollection().find(
                Filters.eq("doctorId", doctorId)
        ).first() != null;
    }

    // ==========================
    // Get Doctor Email
    // ==========================
    public static String getDoctorEmail(String doctorId) {

        Document doc = getCollection().find(
                Filters.eq("doctorId", doctorId)
        ).first();

        return doc != null
                ? doc.getString("email")
                : null;
    }

    // ==========================
    // Update Doctor Password
    // ==========================
    public static boolean updateDoctorPassword(String doctorId,
            String newPass) {

        UpdateResult result
                = getCollection().updateOne(
                        Filters.eq("doctorId", doctorId),
                        Updates.set("tempPassword", newPass)
                );

        return result.getModifiedCount() > 0;
    }

    // ==========================
    // Get Doctor By ID
    // ==========================
    public static Document getDoctorById(String doctorId) {

        return getCollection().find(
                Filters.eq("doctorId", doctorId)
        ).first();
    }

    public static Doctor getDoctorByIdModel(String doctorId) {

        Document doc = getCollection().find(
                Filters.eq("doctorId", doctorId)
        ).first();

        if (doc == null) {
            return null;
        }

        Doctor d = new Doctor();

        d.setDoctorId(doc.getString("doctorId"));
        d.setFullName(doc.getString("fullName"));
        d.setSpecialization(doc.getString("specialization"));
        d.setQualification(doc.getString("qualification"));
        d.setLicenseNumber(doc.getString("licenseNumber"));
        d.setContact(doc.getString("contact"));
        d.setEmail(doc.getString("email"));
        d.setVisitingHours(doc.getString("visitingHours"));
        d.setDepartment(doc.getString("department"));

        return d;
    }

    // ==========================
    // Get Doctors By Hospital (Document List)
    // ==========================
    public static List<Document> getDoctorsByHospitalUsername(
            String hospitalUsername) {

        return getCollection()
                .find(Filters.eq("hospitalUsername", hospitalUsername))
                .into(new ArrayList<>());
    }

    // ==========================
    // Get Doctors By Hospital (Doctor Model List)
    // ==========================
    public static List<Doctor> getDoctorsByHospital(
            String hospitalUsername) {

        List<Doctor> doctorList = new ArrayList<>();

        List<Document> docs
                = getCollection()
                        .find(Filters.eq("hospitalUsername",
                                hospitalUsername))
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

    // ==========================
    // Search Doctor By Name (Hospital Isolated)
    // ==========================
    public static Doctor getDoctorByNameAndHospital(
            String name,
            String hospitalUsername) {

        Document doc = getCollection().find(
                Filters.and(
                        Filters.regex("fullName", name, "i"),
                        Filters.eq("hospitalUsername", hospitalUsername)
                )
        ).first();

        if (doc == null) {
            return null;
        }

        Doctor d = new Doctor();

        d.setDoctorId(doc.getString("doctorId"));
        d.setFullName(doc.getString("fullName"));
        d.setSpecialization(doc.getString("specialization"));
        d.setQualification(doc.getString("qualification"));
        d.setLicenseNumber(doc.getString("licenseNumber"));
        d.setContact(doc.getString("contact"));
        d.setEmail(doc.getString("email"));
        d.setVisitingHours(doc.getString("visitingHours"));
        d.setDepartment(doc.getString("department"));

        return d;
    }

    //==========================================
    //Update Dr Profile
    //==========================================
    public static boolean updateDoctorProfile(
            String doctorId,
            String contact,
            String email,
            String visitingHours,
            String department) {

        UpdateResult result = getCollection().updateOne(
                Filters.eq("doctorId", doctorId),
                Updates.combine(
                        Updates.set("contact", contact),
                        Updates.set("email", email),
                        Updates.set("visitingHours", visitingHours),
                        Updates.set("department", department)
                )
        );

        return result.getModifiedCount() > 0;
    }

    public static int getDoctorCountByHospital(String hospitalUsername) {
        MongoCollection<Document> col
                = MongoConnection.getCollection("doctors");

        long count = col.countDocuments(
                new Document("hospitalUsername", hospitalUsername)
        );

        return (int) count;
    }
}
