package service;

import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import db.MongoConnection;
import model.Hospital;
import org.bson.Document;

import java.util.ArrayList;
import java.util.List;

public class HospitalService {

    private static MongoCollection<Document> getCollection() {
        MongoDatabase db = MongoConnection.getDatabase();
        return db.getCollection("hospitals");
    }

    // ==========================
    // Username Exists Check
    // ==========================
    public static boolean isUsernameExists(String username) {

        Document result = getCollection()
                .find(new Document("username", username))
                .first();

        return result != null;
    }

    // ==========================
    // Hospital Login
    // ==========================
    public static boolean loginHospital(String username, String password) {

        Document result = getCollection()
                .find(new Document("username", username)
                        .append("password", password))
                .first();

        return result != null;
    }

    // ==========================
    // Admin Email Exists
    // ==========================
    public static boolean isAdminEmailExists(String email) {

        return getCollection()
                .find(new Document("adminEmail", email))
                .first() != null;
    }

    // ==========================
    // Update Password
    // ==========================
    public static void updatePassword(String email, String newPassword) {

        getCollection().updateOne(
                new Document("adminEmail", email),
                new Document("$set",
                        new Document("password", newPassword))
        );
    }

    // ==========================
    // Fetch ALL hospitals by name (multi-result search)
    // ==========================
    public static List<Document> getHospitalsByName(String hospitalName) {

        return getCollection()
                .find(new Document("hospitalName", hospitalName))
                .into(new ArrayList<>());
    }

    // ==========================
    // Fetch hospital by UNIQUE username
    // (Used for precise profile loading)
    // ==========================
    public static Document getHospitalByUsername(String username) {

        return getCollection()
                .find(new Document("username", username))
                .first();
    }

    // ==========================
    // Register Hospital
    // ==========================
    public static void registerHospital(Hospital hospital) {

        Document doc = new Document()
                .append("hospitalName", hospital.getHospitalName())
                .append("registrationNumber", hospital.getRegistrationNumber())
                .append("hospitalType", hospital.getHospitalType())
                .append("hospitalCategory", hospital.getHospitalCategory())
                .append("establishmentDate", hospital.getEstablishmentDate())
                .append("email", hospital.getEmail())
                .append("contactNumber", hospital.getContactNumber())
                .append("alternateContactNumber", hospital.getAlternateContactNumber())
                .append("websiteUrl", hospital.getWebsiteUrl())
                .append("addressLine1", hospital.getAddressLine1())
                .append("addressLine2", hospital.getAddressLine2())
                .append("city", hospital.getCity())
                .append("state", hospital.getState())
                .append("pinCode", hospital.getPinCode())
                .append("country", hospital.getCountry())
                .append("adminName", hospital.getAdminName())
                .append("designation", hospital.getDesignation())
                .append("adminContactNumber", hospital.getAdminContactNumber())
                .append("adminEmail", hospital.getAdminEmail())
                .append("aadhaarNumber", hospital.getAadhaarNumber())
                .append("username", hospital.getUsername())
                .append("password", hospital.getPassword());

        getCollection().insertOne(doc);
    }
}