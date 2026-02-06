import com.mongodb.client.MongoDatabase;
import com.mongodb.client.model.Filters;
import db.MongoConnection;

public class DoctorDashboardService {

    public static long getPatientsCount(String doctorId) {
        MongoDatabase db = MongoConnection.getDatabase();
        return db.getCollection("consultations")
                .countDocuments(Filters.eq("doctorId", doctorId));
    }

    public static long getPrescriptionCount(String doctorId) {
        MongoDatabase db = MongoConnection.getDatabase();
        return db.getCollection("prescriptions")
                .countDocuments(Filters.eq("doctorId", doctorId));
    }

    public static long getReportsCount(String doctorId) {
        MongoDatabase db = MongoConnection.getDatabase();
        return db.getCollection("report_logs")
                .countDocuments(Filters.eq("doctorId", doctorId));
    }
}
