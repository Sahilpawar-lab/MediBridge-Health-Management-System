package util;

import java.util.HashMap;
import java.util.Map;
import java.util.Random;

public class OtpUtil {

    private static Map<String, String> otpStore = new HashMap<>();
    private static Map<String, Long> otpTime = new HashMap<>();

    // Generate OTP for specific user (doctorId / hospital / patient)
    public static String generateOtp(String key) {
        Random r = new Random();
        String otp = String.valueOf(100000 + r.nextInt(900000));
        otpStore.put(key, otp);
        otpTime.put(key, System.currentTimeMillis());
        return otp;
    }

    // Verify OTP with 5 min expiry
    public static boolean verifyOtp(String key, String userOtp) {
        if (!otpStore.containsKey(key)) return false;

        long currentTime = System.currentTimeMillis();
        long savedTime = otpTime.get(key);

        // 5 minutes expiry
        if (currentTime - savedTime > 5 * 60 * 1000) {
            otpStore.remove(key);
            otpTime.remove(key);
            return false;
        }

        return otpStore.get(key).equals(userOtp);
    }
}
