package com.jawher.filmmanagement.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;
import jakarta.mail.internet.MimeMessage;

@Service
public class EmailService {

    @Autowired
    private JavaMailSender mailSender;

    @Value("${spring.mail.from}")
    private String fromEmail;

    @Value("${spring.mail.from-name}")
    private String fromName;

    public void sendPasswordResetEmail(String toEmail, String username, String resetToken) {
        try {
            MimeMessage message = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(message, true, "UTF-8");
            
            helper.setFrom(fromName + " <" + fromEmail + ">");
            helper.setTo(toEmail);
            helper.setSubject("🎬 Film Rental - Password Reset Request");
            
            String resetUrl = "http://localhost:3001/reset-password?token=" + resetToken;
            
            String htmlContent = createPasswordResetEmailTemplate(username, resetUrl);
            helper.setText(htmlContent, true); // true = HTML content
            
            mailSender.send(message);
            
            System.out.println("Password reset email sent to: " + toEmail);
        } catch (Exception e) {
            System.err.println("Failed to send email: " + e.getMessage());
            e.printStackTrace();
            throw new RuntimeException("Failed to send password reset email", e);
        }
    }

    private String createPasswordResetEmailTemplate(String username, String resetUrl) {
        return """
            <!DOCTYPE html>
            <html lang="en">
            <head>
                <meta charset="UTF-8">
                <meta name="viewport" content="width=device-width, initial-scale=1.0">
                <title>Password Reset</title>
            </head>
            <body style="margin: 0; padding: 0; font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif; background-color: #f4f4f4;">
                <table width="100%%" cellpadding="0" cellspacing="0" style="background-color: #f4f4f4; padding: 20px;">
                    <tr>
                        <td align="center">
                            <table width="600" cellpadding="0" cellspacing="0" style="background-color: #ffffff; border-radius: 10px; overflow: hidden; box-shadow: 0 4px 6px rgba(0,0,0,0.1);">
                                <!-- Header -->
                                <tr>
                                    <td style="background: linear-gradient(135deg, #667eea 0%%, #764ba2 100%%); padding: 40px 30px; text-align: center;">
                                        <h1 style="color: #ffffff; margin: 0; font-size: 32px; font-weight: bold;">
                                            🎬 Film Rental
                                        </h1>
                                        <p style="color: #ffffff; margin: 10px 0 0 0; font-size: 16px; opacity: 0.9;">
                                            Your Favorite Movie Collection Platform
                                        </p>
                                    </td>
                                </tr>
                                
                                <!-- Content -->
                                <tr>
                                    <td style="padding: 40px 30px;">
                                        <h2 style="color: #333333; margin: 0 0 20px 0; font-size: 24px;">
                                            Password Reset Request
                                        </h2>
                                        
                                        <p style="color: #666666; font-size: 16px; line-height: 1.6; margin: 0 0 20px 0;">
                                            Hello <strong style="color: #667eea;">%s</strong>,
                                        </p>
                                        
                                        <p style="color: #666666; font-size: 16px; line-height: 1.6; margin: 0 0 20px 0;">
                                            We received a request to reset your password for your Film Rental account. 
                                            Click the button below to create a new password:
                                        </p>
                                        
                                        <!-- Button -->
                                        <table width="100%%" cellpadding="0" cellspacing="0" style="margin: 30px 0;">
                                            <tr>
                                                <td align="center">
                                                    <a href="%s" 
                                                       style="display: inline-block; padding: 16px 40px; background: linear-gradient(135deg, #667eea 0%%, #764ba2 100%%); color: #ffffff; text-decoration: none; border-radius: 8px; font-size: 16px; font-weight: bold; box-shadow: 0 4px 6px rgba(102, 126, 234, 0.3);">
                                                        🔐 Reset My Password
                                                    </a>
                                                </td>
                                            </tr>
                                        </table>
                                        
                                        <p style="color: #999999; font-size: 14px; line-height: 1.6; margin: 20px 0; padding: 15px; background-color: #f8f9fa; border-left: 4px solid #667eea; border-radius: 4px;">
                                            <strong>⏰ Important:</strong> This link will expire in <strong>1 hour</strong> for security reasons.
                                        </p>
                                        
                                        <p style="color: #666666; font-size: 14px; line-height: 1.6; margin: 20px 0 0 0;">
                                            If the button doesn't work, copy and paste this link into your browser:
                                        </p>
                                        <p style="color: #667eea; font-size: 13px; word-break: break-all; margin: 10px 0 20px 0; padding: 10px; background-color: #f8f9fa; border-radius: 4px;">
                                            %s
                                        </p>
                                        
                                        <hr style="border: none; border-top: 1px solid #eeeeee; margin: 30px 0;">
                                        
                                        <p style="color: #999999; font-size: 13px; line-height: 1.6; margin: 0;">
                                            <strong>🔒 Security Notice:</strong> If you didn't request this password reset, 
                                            please ignore this email. Your password will remain unchanged.
                                        </p>
                                    </td>
                                </tr>
                                
                                <!-- Footer -->
                                <tr>
                                    <td style="background-color: #f8f9fa; padding: 30px; text-align: center; border-top: 1px solid #eeeeee;">
                                        <p style="color: #999999; font-size: 14px; margin: 0 0 10px 0;">
                                            Best regards,<br>
                                            <strong style="color: #667eea;">Film Rental Team</strong>
                                        </p>
                                        <p style="color: #cccccc; font-size: 12px; margin: 10px 0 0 0;">
                                            © 2025 Film Rental. All rights reserved.
                                        </p>
                                        <p style="color: #cccccc; font-size: 12px; margin: 5px 0 0 0;">
                                            🎬 🍿 🎥 🎞️ 📽️
                                        </p>
                                    </td>
                                </tr>
                            </table>
                            
                            <!-- Footer Note -->
                            <table width="600" cellpadding="0" cellspacing="0" style="margin-top: 20px;">
                                <tr>
                                    <td align="center">
                                        <p style="color: #999999; font-size: 12px; line-height: 1.5;">
                                            You're receiving this because you requested a password reset for your Film Rental account.
                                        </p>
                                    </td>
                                </tr>
                            </table>
                        </td>
                    </tr>
                </table>
            </body>
            </html>
            """.formatted(username, resetUrl, resetUrl);
    }
}

