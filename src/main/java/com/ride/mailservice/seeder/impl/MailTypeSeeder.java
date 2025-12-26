package com.ride.mailservice.seeder.impl;

import com.ride.mailservice.model.MailTypes;
import com.ride.mailservice.repository.MailSubjectRepository;
import com.ride.mailservice.repository.MailTypesRepository;
import com.ride.mailservice.seeder.Seeder;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.List;

@Component
@AllArgsConstructor
public class MailTypeSeeder implements Seeder {

    private final MailTypesRepository mailTypesRepository;

    @Override
    public void seed() {
        if(mailTypesRepository.count() == 0){
            List<MailTypes> mailTypes = Arrays.asList(
                    MailTypes.builder().typeName("PROMOTIONAL").description("Promotional emails").build(),
                    MailTypes.builder().typeName("TRANSACTIONAL").description("Transactional emails").build(),
                    MailTypes.builder().typeName("NOTIFICATION").description("Notification emails").build()
            );

            mailTypesRepository.saveAll(mailTypes);
        }
    }
}
