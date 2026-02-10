package service;

import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import com.mongodb.client.model.Filters;
import com.mongodb.client.result.UpdateResult;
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
// Check if Admin Email Exists
// ==========================
    public static boolean isAdminEmailExists(String email) {

        return getCollection()
                .find(new Document("adminEmail", email))
                .first() != null;
    }

    // ==========================
    // Username Exists Check
    // ==========================
    public static boolean isUsernameExists(String username) {

        return getCollection()
                .find(new Document("username", username))
                .first() != null;
    }

    // ==========================
    // Fetch Hospital by Username
    // ==========================
    public static Document getHospitalByUsername(String username) {

        return getCollection()
                .find(new Document("username", username))
                .first();
    }

    // ==========================
// Search Hospitals by Name
// ==========================
    public static List<Document> getHospitalsByName(String hospitalName) {

        return getCollection()
                .find(new Document("hospitalName", hospitalName))
                .into(new ArrayList<>());
    }

    // ==========================
    // Update Hospital Info (Settings Page)
    // ==========================
    public static boolean updateHospitalInfo(
            String username,
            String contact,
            String email) {

        UpdateResult result = getCollection().updateOne(
                Filters.eq("username", username),
                new Document("$set", new Document()
                        .append("contact", contact)
                        .append("email", email)
                )
        );

        return result.getModifiedCount() > 0;
    }

    // ==========================
    // Hospital Login
    // ==========================
    public static boolean loginHospital(String username, String password) {

        return getCollection()
                .find(new Document("username", username)
                        .append("password", password))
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
    // Doctor Count for Hospital
    // ==========================
    public static long getDoctorCount(String hospitalUsername) {

        MongoCollection<Document> doctorCollection
                = MongoConnection.getDatabase()
                        .getCollection("doctors");

        return doctorCollection.countDocuments(
                Filters.eq("hospitalUsername", hospitalUsername)
        );
    }

    // ==========================
    // Register Hospital
    // ==========================
    public static void registerHospital(Hospital hospital) {

        Document doc = new Document()
                .append("name", hospital.getHospitalName()) // <-- updated
                .append("registrationNumber", hospital.getRegistrationNumber())
                .append("hospitalType", hospital.getHospitalType())
                .append("hospitalCategory", hospital.getHospitalCategory())
                .append("establishmentDate", hospital.getEstablishmentDate())
                .append("email", hospital.getEmail())
                .append("contact", hospital.getContactNumber()) // <-- updated
                .append("alternateContactNumber", hospital.getAlternateContactNumber())
                .append("websiteUrl", hospital.getWebsiteUrl())
                .append("address", hospital.getAddressLine1()) // simplified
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
