package service;

import com.mongodb.client.FindIterable;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.model.Filters;
import db.MongoConnection;
import java.util.ArrayList;
import java.util.List;
import org.bson.Document;

public class PrescriptionService {

    public static void savePrescription(Document doc) {
        MongoCollection<Document> col
                = MongoConnection.getDatabase().getCollection("prescriptions");

        col.insertOne(doc);
    }

    public static List<Document> getPrescriptionsByAadhaar(String aadhaar) {
        MongoCollection<Document> col
                = MongoConnection.getDatabase().getCollection("prescriptions");

        List<Document> list = new ArrayList<>();

        FindIterable<Document> docs
                = col.find(Filters.eq("patientAadhaar", aadhaar));

        for (Document d : docs) {
            list.add(d);
        }

        return list;
    }

    public static List<Document> getPrescriptionsByDoctor(String doctorName) {

    MongoCollection<Document> col =
        MongoConnection.getDatabase().getCollection("prescriptions");

    List<Document> list = new ArrayList<>();

    FindIterable<Document> docs =
        col.find(Filters.eq("doctorName", doctorName));

    for (Document d : docs) {
        list.add(d);
    }

    return list;
}


}
