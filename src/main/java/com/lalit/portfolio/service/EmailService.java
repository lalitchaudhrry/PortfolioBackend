package com.lalit.portfolio.service;

import com.lalit.portfolio.entity.ContactMessage;
import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class EmailService {

    private final JavaMailSender mailSender;

    @Value("${app.contact.recipient-email}")
    private String recipientEmail;

    public void sendContactNotification(ContactMessage message) {
        try {
            MimeMessage mime = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(mime, true, "UTF-8");

            helper.setTo(recipientEmail);
            helper.setReplyTo(message.getEmail());
            helper.setSubject("Portfolio Contact: " + message.getSubject());
            helper.setText(buildHtmlEmail(message), true);

            mailSender.send(mime);
            log.info("Contact notification email sent for message id={}", message.getId());

        } catch (MessagingException ex) {
            log.error("Failed to send contact notification email for message id={}: {}",
                    message.getId(), ex.getMessage());
        }
    }

    private String buildHtmlEmail(ContactMessage message) {
        return """
            <!DOCTYPE html>
            <html lang="en">
            <head>
              <meta charset="UTF-8" />
              <meta name="viewport" content="width=device-width, initial-scale=1.0"/>
              <title>Portfolio Contact</title>
            </head>
            <body style="margin:0;padding:0;background:#05060a;font-family:-apple-system,BlinkMacSystemFont,'Segoe UI',sans-serif;">
              <table width="100%%" cellpadding="0" cellspacing="0" style="background:#05060a;padding:40px 20px;">
                <tr>
                  <td align="center">
                    <table width="600" cellpadding="0" cellspacing="0" style="max-width:600px;width:100%%;">

                      <!-- Header -->
                      <tr>
                        <td style="background:linear-gradient(135deg,#6366f1 0%%,#8b5cf6 35%%,#d946ef 70%%,#22d3ee 100%%);border-radius:16px 16px 0 0;padding:32px 40px;text-align:center;">
                          <h1 style="margin:0;color:#ffffff;font-size:24px;font-weight:700;letter-spacing:-0.5px;">
                            New Message Received
                          </h1>
                          <p style="margin:8px 0 0;color:rgba(255,255,255,0.8);font-size:14px;">
                            From your portfolio contact form
                          </p>
                        </td>
                      </tr>

                      <!-- Body -->
                      <tr>
                        <td style="background:#0d0e14;border:1px solid rgba(255,255,255,0.08);border-top:none;border-radius:0 0 16px 16px;padding:40px;">

                          <!-- Sender info -->
                          <table width="100%%" cellpadding="0" cellspacing="0" style="margin-bottom:28px;">
                            <tr>
                              <td style="background:rgba(255,255,255,0.04);border:1px solid rgba(255,255,255,0.08);border-radius:12px;padding:20px;">
                                <table cellpadding="0" cellspacing="0">
                                  <tr>
                                    <td style="padding-bottom:12px;">
                                      <span style="color:#71717a;font-size:11px;text-transform:uppercase;letter-spacing:1px;">From</span><br/>
                                      <span style="color:#f5f5f7;font-size:16px;font-weight:600;margin-top:4px;display:block;">%s</span>
                                    </td>
                                  </tr>
                                  <tr>
                                    <td>
                                      <span style="color:#71717a;font-size:11px;text-transform:uppercase;letter-spacing:1px;">Email</span><br/>
                                      <a href="mailto:%s" style="color:#8b5cf6;font-size:14px;text-decoration:none;margin-top:4px;display:block;">%s</a>
                                    </td>
                                  </tr>
                                </table>
                              </td>
                            </tr>
                          </table>

                          <!-- Subject -->
                          <p style="margin:0 0 6px;color:#71717a;font-size:11px;text-transform:uppercase;letter-spacing:1px;">Subject</p>
                          <p style="margin:0 0 28px;color:#f5f5f7;font-size:18px;font-weight:600;">%s</p>

                          <!-- Message -->
                          <p style="margin:0 0 6px;color:#71717a;font-size:11px;text-transform:uppercase;letter-spacing:1px;">Message</p>
                          <div style="background:rgba(255,255,255,0.03);border:1px solid rgba(255,255,255,0.08);border-left:3px solid #8b5cf6;border-radius:8px;padding:20px;">
                            <p style="margin:0;color:#a1a1aa;font-size:15px;line-height:1.7;white-space:pre-wrap;">%s</p>
                          </div>

                          <!-- Reply CTA -->
                          <table width="100%%" cellpadding="0" cellspacing="0" style="margin-top:32px;">
                            <tr>
                              <td align="center">
                                <a href="mailto:%s" style="display:inline-block;background:linear-gradient(135deg,#6366f1,#8b5cf6,#d946ef);color:#ffffff;font-size:14px;font-weight:600;text-decoration:none;padding:14px 32px;border-radius:999px;">
                                  Reply to %s
                                </a>
                              </td>
                            </tr>
                          </table>

                        </td>
                      </tr>

                      <!-- Footer -->
                      <tr>
                        <td style="padding:24px;text-align:center;">
                          <p style="margin:0;color:#3f3f46;font-size:12px;">
                            Lalit Chaudhary · Portfolio · This email was sent automatically from your contact form.
                          </p>
                        </td>
                      </tr>

                    </table>
                  </td>
                </tr>
              </table>
            </body>
            </html>
            """.formatted(
                message.getName(),
                message.getEmail(),
                message.getEmail(),
                message.getSubject(),
                message.getMessage(),
                message.getEmail(),
                message.getName()
        );
    }
}