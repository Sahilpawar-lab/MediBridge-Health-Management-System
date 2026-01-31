package util;

public class SessionManager {
    private static String hospitalUsername;

    public static void setHospitalUsername(String username) {
        hospitalUsername = username;
    }

    public static String getHospitalUsername() {
        return hospitalUsername;
    }
}
