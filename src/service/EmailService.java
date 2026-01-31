package service;

import java.util.Properties;
import javax.mail.*;
import javax.mail.internet.*;

public class EmailService {

    private static final String fromEmail = "noreply.medibridge@gmail.com";
    private static final String password = "ayqjacbxvidinnnb";

    // Existing OTP mail (keep as it is)
    public static void sendOtpMail(String toEmail, String otp) {

        Properties props = new Properties();
        props.put("mail.smtp.host", "smtp.gmail.com");
        props.put("mail.smtp.port", "587");
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");

        Session session = Session.getInstance(props, new Authenticator() {
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(fromEmail, password);
            }
        });

        try {
            Message message = new MimeMessage(session);
            message.setFrom(new InternetAddress(fromEmail));
            message.setRecipients(Message.RecipientType.TO, InternetAddress.parse(toEmail));
            message.setSubject("MediBridge - Password Reset OTP");
            message.setText("Your OTP for password reset is: " + otp);

            Transport.send(message);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // NEW METHOD for Doctor Credentials
    public static boolean sendDoctorCredentials(String toEmail, String doctorId, String tempPassword) {
        try {
            Properties props = new Properties();
            props.put("mail.smtp.host", "smtp.gmail.com");
            props.put("mail.smtp.port", "587");
            props.put("mail.smtp.auth", "true");
            props.put("mail.smtp.starttls.enable", "true");

            Session session = Session.getInstance(props, new Authenticator() {
                protected PasswordAuthentication getPasswordAuthentication() {
                    return new PasswordAuthentication(fromEmail, password);
                }
            });

            Message message = new MimeMessage(session);
            message.setFrom(new InternetAddress(fromEmail));
            message.setRecipients(Message.RecipientType.TO, InternetAddress.parse(toEmail));
            message.setSubject("MediBridge - Doctor Account Credentials");

            String body =
                "Dear Doctor,\n\n" +
                "Your account has been created in MediBridge Hospital System.\n\n" +
                "Login Credentials:\n" +
                "Doctor ID: " + doctorId + "\n" +
                "Temporary Password: " + tempPassword + "\n\n" +
                "Please change your password on first login.\n\n" +
                "Regards,\n" +
                "MediBridge Team";

            message.setText(body);

            Transport.send(message);
            return true;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
    
    //For Patients Registration Details >>
    public static boolean sendPatientCredentials(String toEmail, String username, String tempPassword) {
    try {
        Properties props = new Properties();
        props.put("mail.smtp.host", "smtp.gmail.com");
        props.put("mail.smtp.port", "587");
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");

        Session session = Session.getInstance(props, new Authenticator() {
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(fromEmail, password);
            }
        });

        Message message = new MimeMessage(session);
        message.setFrom(new InternetAddress(fromEmail));
        message.setRecipients(Message.RecipientType.TO, InternetAddress.parse(toEmail));
        message.setSubject("MediBridge - Patient Account Credentials");

        String body =
            "Dear Patient,\n\n" +
            "Your account has been created in MediBridge Hospital System.\n\n" +
            "Login Credentials:\n" +
            "Username: " + username + "\n" +
            "Temporary Password: " + tempPassword + "\n\n" +
            "Please change your password on first login.\n\n" +
            "Regards,\n" +
            "MediBridge Team";

        message.setText(body);
        Transport.send(message);
        return true;

    } catch (Exception e) {
        e.printStackTrace();
        return false;
    }
}

}
