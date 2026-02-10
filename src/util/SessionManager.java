package util;

import org.bson.Document;
import medibridge_clg_project69.D_DashboardPanel;
import medibridge_clg_project69.H_DashboardPanel;

public class SessionManager {

    // ================= Hospital =================
    private static String hospitalUsername;
    private static String searchedHospitalName;

    // 🔥 Hospital Dashboard reference
    private static H_DashboardPanel hospitalDashboard;

    // ================= Doctor =================
    private static String doctorId;
    private static String doctorName;
    private static String doctorSpecialization;
    private static Document loggedInDoctor;

    // 🔥 Doctor Dashboard reference
    private static D_DashboardPanel dashboardPanel;

    // ================= Patient =================
    private static String patientUsername;
    private static String patientAadhaar;
    private static String patientName;

    // ========== Hospital ==========
    public static void setHospitalUsername(String username) {
        hospitalUsername = username;
    }

    public static String getHospitalUsername() {
        return hospitalUsername;
    }

    public static void setSearchedHospitalName(String name) {
        searchedHospitalName = name;
    }

    public static String getSearchedHospitalName() {
        return searchedHospitalName;
    }

    // 🔥 Hospital Dashboard Setter / Getter
    public static void setHospitalDashboard(H_DashboardPanel panel) {
        hospitalDashboard = panel;
    }

    public static H_DashboardPanel getHospitalDashboard() {
        return hospitalDashboard;
    }

    // ========== Doctor ==========
    public static void setDoctorId(String id) {
        doctorId = id;
    }

    public static String getDoctorId() {
        return doctorId;
    }

    public static void setDoctorName(String name) {
        doctorName = name;
    }

    public static String getDoctorName() {
        return doctorName;
    }

    public static void setDoctorSpecialization(String spec) {
        doctorSpecialization = spec;
    }

    public static String getDoctorSpecialization() {
        return doctorSpecialization;
    }

    public static void setLoggedInDoctor(Document doc) {
        loggedInDoctor = doc;
    }

    public static Document getLoggedInDoctor() {
        return loggedInDoctor;
    }

    // 🔥 Doctor Dashboard Setter / Getter
    public static void setDashboardPanel(D_DashboardPanel panel) {
        dashboardPanel = panel;
    }

    public static D_DashboardPanel getDashboardPanel() {
        return dashboardPanel;
    }

    // ========== Patient ==========
    public static void setPatientUsername(String username) {
        patientUsername = username;
    }

    public static String getPatientUsername() {
        return patientUsername;
    }

    public static void setPatientAadhaar(String aadhaar) {
        patientAadhaar = aadhaar;
    }

    public static String getPatientAadhaar() {
        return patientAadhaar;
    }

    public static void setPatientName(String name) {
        patientName = name;
    }

    public static String getPatientName() {
        return patientName;
    }

    // ========== Clear Session ==========
    public static void clearSession() {
        hospitalUsername = null;
        searchedHospitalName = null;

        hospitalDashboard = null;

        doctorId = null;
        doctorName = null;
        doctorSpecialization = null;
        loggedInDoctor = null;
        dashboardPanel = null;

        patientUsername = null;
        patientAadhaar = null;
        patientName = null;
    }
}