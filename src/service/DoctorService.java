package service;

import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import db.MongoConnection;
import model.Doctor;
import org.bson.Document;
import java.util.ArrayList;
import java.util.List;
import com.mongodb.client.FindIterable;


import java.util.UUID;

public class DoctorService {

    private static MongoCollection<Document> getCollection() {
        MongoDatabase db = MongoConnection.getDatabase();
        return db.getCollection("doctors");
    }

    // Auto generate Doctor ID
    public static String generateDoctorId() {
        return "DR-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
    }

    // Temporary password
    public static String generateTempPassword() {
        return UUID.randomUUID().toString().substring(0, 6);
    }

    // Save doctor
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
    public static boolean deleteDoctorById(String doctorId) {
    try {
        getCollection().deleteOne(new Document("doctorId", doctorId));
        return true;
    } catch (Exception e) {
        e.printStackTrace();
        return false;
    }
    }

}
