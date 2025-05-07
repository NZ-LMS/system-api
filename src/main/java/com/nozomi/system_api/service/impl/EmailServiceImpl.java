package com.nozomi.system_api.service.impl;

import com.nozomi.system_api.config.SendGridConfig;
import com.nozomi.system_api.exception.EmailServiceException;
import com.nozomi.system_api.service.EmailService;
import com.nozomi.system_api.util.EmailTemplateHelper;
import com.sendgrid.Method;
import com.sendgrid.Request;
import com.sendgrid.Response;
import com.sendgrid.SendGrid;
import com.sendgrid.helpers.mail.Mail;
import com.sendgrid.helpers.mail.objects.Content;
import com.sendgrid.helpers.mail.objects.Email;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.time.Year;

@Service
@RequiredArgsConstructor
public class EmailServiceImpl implements EmailService {

    private final SendGridConfig sendGridConfig;

    private final EmailTemplateHelper emailTemplateHelper;

    private static final Logger logger = LoggerFactory.getLogger(EmailServiceImpl.class);

    @Override
    public boolean sendPasswordResetVerificationCode(String toEmail, String subject, String otp) {
        logger.info("Sending password reset email to {}", toEmail);

        String htmlBody = emailTemplateHelper.loadHtmlTemplate("templates/nozomi-send-reset-password-verification-email-template.html")
                .orElseThrow(() ->  new EmailServiceException("Failed to load email template"));

        htmlBody = replaceTemplatePlaceholders(htmlBody, otp);

        Email from = new Email(sendGridConfig.getFromEmail());
        Email to = new Email(toEmail);
        Content content = new Content("text/html", htmlBody);
        Mail mail = new Mail(from, subject, to, content);

        SendGrid sg = new SendGrid(sendGridConfig.getEmailKey());
        Request request = new Request();

        try {
            request.setMethod(Method.POST);
            request.setEndpoint("mail/send");
            request.setBody(mail.build());

            Response response = sg.api(request);
            logger.info("Email sent to {} with status code: {}", toEmail, response.getStatusCode());

            return response.getStatusCode() >= 200 && response.getStatusCode() < 300;
        } catch (IOException ex) {
            logger.error("Email sending failed: {}", ex.getMessage());
            throw new EmailServiceException("Email sending failed.");
        }
    }

    @Override
    public boolean sendCourseEnrollmentSuccessEmail(String toEmail,String subject, String courseName, String startDate, String duration) {
        logger.info("Sending course enrollment success email to {}", toEmail);

        String htmlBody = emailTemplateHelper.loadHtmlTemplate("templates/nozomi-course-enrollment-success-email-template.html")
                .orElseThrow(() -> new EmailServiceException("Failed to load course enrollment email template"));

        htmlBody = replaceCourseEnrollmentPlaceholders(htmlBody,courseName,startDate,duration);

        Email from = new Email(sendGridConfig.getFromEmail());
        Email to = new Email(toEmail);
        Content content = new Content("text/html", htmlBody);
        Mail mail = new Mail(from, subject, to, content);

        SendGrid sg = new SendGrid(sendGridConfig.getEmailKey());
        Request request = new Request();

        try {
            request.setMethod(Method.POST);
            request.setEndpoint("mail/send");
            request.setBody(mail.build());

            Response response = sg.api(request);
            logger.info("Course enrollment email sent to {} with status code: {}", toEmail, response.getStatusCode());

            return response.getStatusCode() >= 200 && response.getStatusCode() < 300;
        } catch (IOException ex) {
            logger.error("Course enrollment email sending failed: {}", ex.getMessage());
            throw new EmailServiceException("Course enrollment email sending failed.");
        }
    }



    private String replaceTemplatePlaceholders(String htmlBody, String otp) {
        return htmlBody
                .replace("${otp}", otp)
                .replace("${year}", String.valueOf(Year.now().getValue()));
    }

    private String replaceCourseEnrollmentPlaceholders(String htmlBody, String courseName, String startDate, String duration) {
        return htmlBody
                .replace("${courseName}", courseName)
                .replace("${startDate}", startDate)
                .replace("${duration}", duration + " months")
                .replace("${year}", String.valueOf(Year.now().getValue()));
    }

}
