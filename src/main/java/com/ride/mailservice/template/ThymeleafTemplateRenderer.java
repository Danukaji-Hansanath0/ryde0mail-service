package com.ride.mailservice.template;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;
import org.thymeleaf.TemplateEngine;
import org.thymeleaf.context.Context;

import java.util.Map;

@Component
@AllArgsConstructor
public class ThymeleafTemplateRenderer implements TemplateRenderer{

    private final TemplateEngine templateEngine;

    @Override
    public String render(String templateName, Map<String, Object> model) {
        Context ctx = new Context();
        if(model!= null){
            model.forEach(ctx::setVariable);
        }
        return templateEngine.process(templateName, ctx);
    }
}
