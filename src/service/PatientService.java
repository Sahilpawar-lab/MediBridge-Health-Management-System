package service;

import com.mongodb.client.FindIterable;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import com.mongodb.client.model.Filters;
import com.mongodb.client.model.Updates;
import com.mongodb.client.result.UpdateResult;
import db.MongoConnection;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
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

    public static Patient getPatientByAadhaar(String aadhaar) {

        Document doc = getCollection().find(
                Filters.eq("aadhaar", aadhaar)
        ).first();

        if (doc == null) {
            return null;
        }

        Patient p = new Patient();

        p.setPatientId(doc.getString("patientId"));
        p.setFullName(doc.getString("fullName"));
        p.setAadhaar(doc.getString("aadhaar"));
        p.setDob(doc.getString("dob"));
        p.setGender(doc.getString("gender"));
        p.setContact(doc.getString("contact"));
        p.setEmail(doc.getString("email"));
        p.setAddress(doc.getString("address"));
        p.setBloodGroup(doc.getString("bloodGroup"));

        return p;
    }

    public static int getHospitalVisitCount(String patientAadhaar) {

        Set<String> uniqueHospitals = new HashSet<>();

        MongoCollection<Document> prescriptionCol
                = MongoConnection.getCollection("prescriptions");

        MongoCollection<Document> doctorCol
                = MongoConnection.getCollection("doctors");

        // Get all prescriptions of patient
        FindIterable<Document> prescriptions
                = prescriptionCol.find(new Document("patientAadhaar", patientAadhaar));

        for (Document prescription : prescriptions) {

            String doctorName = prescription.getString("doctorName");

            if (doctorName != null) {

                // Find doctor document
                Document doctor = doctorCol.find(
                        new Document("fullName", doctorName)).first();

                if (doctor != null) {

                    String hospitalUsername = doctor.getString("hospitalUsername");

                    if (hospitalUsername != null) {
                        uniqueHospitals.add(hospitalUsername);
                    }
                }
            }
        }

        return uniqueHospitals.size();
    }

    //dr consultation count
    public static int getConsultedDoctorCount(String patientAadhaar) {

        Set<String> uniqueDoctors = new HashSet<>();

        MongoCollection<Document> prescriptionCol
                = MongoConnection.getCollection("prescriptions");

        FindIterable<Document> prescriptions
                = prescriptionCol.find(new Document("patientAadhaar", patientAadhaar));

        for (Document prescription : prescriptions) {

            String doctorName = prescription.getString("doctorName");

            if (doctorName != null) {
                uniqueDoctors.add(doctorName);
            }
        }

        return uniqueDoctors.size();
    }

    //medical records count
    public static int getTotalMedicalRecordCount(String patientAadhaar) {

        MongoCollection<Document> recordsCol
                = MongoConnection.getCollection("medical_reports");

        long count = recordsCol.countDocuments(
                new Document("patientAadhaar", patientAadhaar));

        return (int) count;
    }

    //fetch patients acivity :
    public static List<Object[]> getPatientRecentActivities(String patientAadhaar) {

        List<Activity> activities = new ArrayList<>();

        MongoCollection<Document> prescriptionCol
                = MongoConnection.getCollection("prescriptions");

        MongoCollection<Document> doctorCol
                = MongoConnection.getCollection("doctors");

        MongoCollection<Document> hospitalCol
                = MongoConnection.getCollection("hospitals");

        MongoCollection<Document> recordCol
                = MongoConnection.getCollection("medical_reports");

        // 🔹 Prescription Activities
        FindIterable<Document> prescriptions
                = prescriptionCol.find(new Document("patientAadhaar", patientAadhaar));

        for (Document prescription : prescriptions) {

            String doctorName = prescription.getString("doctorName");
            String dateStr = prescription.getString("date"); // yyyy-MM-dd

            Document doctor = doctorCol.find(
                    new Document("fullName", doctorName)).first();

            String hospitalName = "";

            if (doctor != null) {
                String hospitalUsername = doctor.getString("hospitalUsername");

                Document hospital = hospitalCol.find(
                        new Document("username", hospitalUsername)).first();

                if (hospital != null) {
                    hospitalName = hospital.getString("hospitalName");
                }
            }

            String activityText
                    = "Consultation with Dr. " + doctorName
                    + "\n" + hospitalName
                    + "\nUpdated by: Doctor (" + doctorName + ")";

            // convert to LocalDateTime
            java.time.LocalDateTime date
                    = java.time.LocalDate.parse(dateStr)
                            .atStartOfDay();

            activities.add(new Activity(activityText, date));
        }

        // 🔹 Medical Record Activities
        FindIterable<Document> records
                = recordCol.find(new Document("patientAadhaar", patientAadhaar));

        for (Document record : records) {

            String type = record.getString("reportType");
            String uploadDateStr = record.getString("uploadDate");
            // format: 01 Feb 2026, 12:38 PM

            String role = record.getString("uploadedByRole");
            String name = record.getString("uploadedByName");

            if (role == null) {
                role = "Unknown";
            }
            if (name == null) {
                name = "Unknown";
            }

            String activityText
                    = "Medical Record Uploaded: " + type
                    + "\nUpdated by: " + role + " (" + name + ")";

            java.time.format.DateTimeFormatter formatter
                    = java.time.format.DateTimeFormatter
                            .ofPattern("dd MMM yyyy, hh:mm a");

            java.time.LocalDateTime date
                    = java.time.LocalDateTime.parse(uploadDateStr, formatter);

            activities.add(new Activity(activityText, date));
        }

        // 🔥 SORT PROPERLY
        activities.sort((a, b) -> b.date.compareTo(a.date));

        List<Object[]> finalList = new ArrayList<>();

        java.time.format.DateTimeFormatter outputFormatter
                = java.time.format.DateTimeFormatter.ofPattern("MMM dd, yyyy");

        for (Activity act : activities) {

            String formattedDate = act.date.format(outputFormatter);

            finalList.add(new Object[]{act.text, formattedDate});
        }

        return finalList;
    }

    private static class Activity {

        String text;
        java.time.LocalDateTime date;

        Activity(String text, java.time.LocalDateTime date) {
            this.text = text;
            this.date = date;
        }
    }

    public static Patient getPatientByIdModel(String patientId) {

        Document doc = getCollection().find(
                Filters.eq("patientId", patientId)
        ).first();

        if (doc == null) {
            return null;
        }

        Patient p = new Patient();

        p.setPatientId(doc.getString("patientId"));
        p.setFullName(doc.getString("fullName"));
        p.setAadhaar(doc.getString("aadhaar"));
        p.setDob(doc.getString("dob"));
        p.setGender(doc.getString("gender"));
        p.setContact(doc.getString("contact"));
        p.setEmail(doc.getString("email"));
        p.setAddress(doc.getString("address"));
        p.setBloodGroup(doc.getString("bloodGroup"));

        return p;
    }

    public static List<Document> getPrescriptionsByPatientId(String patientId) {

        Document patient = getCollection().find(
                Filters.eq("patientId", patientId)
        ).first();

        if (patient == null) {
            return new ArrayList<>();
        }

        String aadhaar = patient.getString("aadhaar");

        MongoCollection<Document> prescriptionCol
                = MongoConnection.getCollection("prescriptions");

        return prescriptionCol.find(
                Filters.eq("patientAadhaar", aadhaar)
        ).into(new ArrayList<>());
    }

    public static List<Document> getReportsByPatientId(String patientId) {

        Document patient = getCollection().find(
                Filters.eq("patientId", patientId)
        ).first();

        if (patient == null) {
            return new ArrayList<>();
        }

        String aadhaar = patient.getString("aadhaar");

        MongoCollection<Document> reportCol
                = MongoConnection.getCollection("medical_reports");

        return reportCol.find(
                Filters.eq("patientAadhaar", aadhaar)
        ).into(new ArrayList<>());
    }

    // For Doctor Panel (returns raw document)
    public static Document getPatientDocumentByAadhaar(String aadhaar) {
        return getCollection().find(
                Filters.eq("aadhaar", aadhaar)
        ).first();
    }
}
