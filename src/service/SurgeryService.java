/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package service;

/**
 *
 * @author SAHIL PAWAR
 */
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import com.mongodb.client.model.Filters;
import db.MongoConnection;
import org.bson.Document;

import java.util.ArrayList;
import java.util.List;

public class SurgeryService {

    private static MongoCollection<Document> getCollection() {
        MongoDatabase db = MongoConnection.getDatabase();
        return db.getCollection("surgeries");
    }

    public static void addSurgery(Document doc) {
        getCollection().insertOne(doc);
    }

    public static List<Document> getSurgeriesByPatientId(String patientId) {

        List<Document> list = new ArrayList<>();

        for (Document d : getCollection()
                .find(Filters.eq("patientId", patientId))) {
            list.add(d);
        }

        return list;
    }
}
