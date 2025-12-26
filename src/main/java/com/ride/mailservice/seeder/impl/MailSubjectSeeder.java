package com.ride.mailservice.seeder.impl;

import com.ride.mailservice.repository.MailSubjectRepository;
import com.ride.mailservice.seeder.Seeder;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@AllArgsConstructor
public class MailSubjectSeeder implements Seeder {

    private final MailSubjectRepository mailSubjectRepository;

    @Override
    public void seed() {
        List<String> mailSubjects = List.of(
                "welcome",
                "booking-confirmation",
                "booking-cancellation",
                "payment-receipt",
                "rental-agreement",
                "vehicle-pickup-reminder",
                "vehicle-return-reminder",
                "late-return-notification",
                "damage-report-notification",
                "refund-processed",
                "loyalty-program-update",
                "franchise-announcement",
                "promotional-offer",
                "account-registration-confirmation",
                "password-reset",
                "feedback-request",
                "newsletter-subscription-confirmation",
                "service-outage-notification",
                "new-feature-announcement",
                "survey-invitation",
                "holiday-greetings",
                "account-deactivation-notice",
                "terms-of-service-update",
                "privacy-policy-update",
                "special-event-invitation",
                "referral-program-invitation",
                "thank-you-for-your-business",
                "important-account-alert",
                "subscription-renewal-reminder",
                "exclusive-member-offer",
                "seasonal-promotion",
                "customer-satisfaction-survey"
        );

        mailSubjects.forEach(
                subject->{
                    if (!mailSubjectRepository.existsBySubject(subject)) {
                        mailSubjectRepository.save(
                                com.ride.mailservice.model.MailSubject.builder()
                                        .subject(subject)
                                        .build()
                        );
                    }
                }
        );
    }
}
