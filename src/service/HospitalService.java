package service;

import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import db.MongoConnection;
import model.Hospital;
import org.bson.Document;

public class HospitalService {
    
    // NEW METHOD (add this ABOVE or BELOW registerHospital, anywhere inside class)
    public static boolean isUsernameExists(String username) {
        MongoDatabase db = MongoConnection.getDatabase();
        MongoCollection<Document> col = db.getCollection("hospitals");

        Document query = new Document("username", username);
        Document result = col.find(query).first();

        return result != null;
    }

    //Hospital Login Method >>
    public static boolean loginHospital(String username, String password) {
    MongoDatabase db = MongoConnection.getDatabase();
    MongoCollection<Document> col = db.getCollection("hospitals");

    Document query = new Document("username", username)
            .append("password", password);

    Document result = col.find(query).first();
    return result != null;
}

    // check email exists
public static boolean isAdminEmailExists(String email) {
    MongoDatabase db = MongoConnection.getDatabase();
    MongoCollection<Document> col = db.getCollection("hospitals");
    return col.find(new Document("adminEmail", email)).first() != null;
}

// update password
public static void updatePassword(String email, String newPassword) {
    MongoDatabase db = MongoConnection.getDatabase();
    MongoCollection<Document> col = db.getCollection("hospitals");

    Document query = new Document("adminEmail", email);
    Document update = new Document("$set",
            new Document("password", newPassword));

    col.updateOne(query, update);
}


    public static void registerHospital(Hospital hospital) {

        MongoDatabase db = MongoConnection.getDatabase();
        MongoCollection<Document> col = db.getCollection("hospitals");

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

        col.insertOne(doc);
    }
}
