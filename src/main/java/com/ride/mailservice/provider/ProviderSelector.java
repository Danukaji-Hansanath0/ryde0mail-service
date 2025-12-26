package com.ride.mailservice.provider;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@AllArgsConstructor
public class ProviderSelector {
    private final List<EmailProvider> providers;

    public EmailProvider select(){
        for(EmailProvider p: providers){
            if(p.isHealthy()) return p;
        }
        return providers.get(0);
    }
}
