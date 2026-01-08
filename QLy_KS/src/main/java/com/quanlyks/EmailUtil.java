package com.quanlyks;

import jakarta.mail.*;
import jakarta.mail.internet.*;

import java.util.Properties;

public class EmailUtil {

    // Thay bằng Gmail thật của bạn và app password đã tạo
    private static final String USERNAME = "tranvantu13072006@gmail.com";
    private static final String APP_PASSWORD = "lrjkknxbfwybvdve"; // Không có dấu cách!

    public static boolean sendEmail(String to, String subject, String content) {
        Properties props = new Properties();
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");
        props.put("mail.smtp.host", "smtp.gmail.com");
        props.put("mail.smtp.port", "587");
        props.put("mail.smtp.ssl.trust", "smtp.gmail.com");

        try {
            Session session = Session.getInstance(props, new Authenticator() {
                protected PasswordAuthentication getPasswordAuthentication() {
                    return new PasswordAuthentication(USERNAME, APP_PASSWORD);
                }
            });
            session.setDebug(true); // Bật debug

            Message message = new MimeMessage(session);
            message.setFrom(new InternetAddress(USERNAME));
            message.setRecipients(Message.RecipientType.TO, InternetAddress.parse(to));
            message.setSubject(subject);
            message.setText(content);

            Transport.send(message);
            System.out.println("✅ Email đã được gửi thành công.");
            return true;

        } catch (MessagingException e) {
            System.err.println("❌ Gửi email thất bại: " + e);
            return false;
        }
    }
}
