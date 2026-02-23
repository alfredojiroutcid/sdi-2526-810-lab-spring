package com.uniovi.sdi.sdi2526810labspring.validators;

import com.uniovi.sdi.sdi2526810labspring.entities.Mark;
import com.uniovi.sdi.sdi2526810labspring.services.MarksService;
import org.springframework.stereotype.Component;
import org.springframework.validation.Errors;
import org.springframework.validation.Validator;

@Component
public class MarkValidator implements Validator {
    private final MarksService marksService;

    public MarkValidator(MarksService marksService) {
        this.marksService = marksService;
    }

    @Override
    public boolean supports(Class<?> clazz) {
        return Mark.class.equals(clazz);
    }

    @Override
    public void validate(Object target, Errors errors) {
        Mark mark = (Mark) target;

        if(mark.getDescription().isBlank()) {
            errors.rejectValue("description", "Error.empty");
        }
        if(mark.getScore().isNaN()) {
            errors.rejectValue("score", "Error.mark.score");
        }
        if(mark.getDescription().length()<20){
            errors.rejectValue("description", "Error.description.length");
        }
        if(mark.getScore() >10 || mark.getScore()<0) {
            errors.rejectValue("score", "Error.score");
        }
    }
}