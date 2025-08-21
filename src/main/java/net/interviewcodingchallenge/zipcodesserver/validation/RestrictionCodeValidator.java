package net.interviewcodingchallenge.zipcodesserver.validation;


import jakarta.annotation.PostConstruct;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import lombok.extern.slf4j.Slf4j;

import java.util.List;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class RestrictionCodeValidator implements ConstraintValidator<RestrictionCode, String> {

    @Value("${zip.restrictionCodes}")
	public String[] restrictionCodes;

    private List<String> restrictionCodeList;
	
	@PostConstruct
	public void convertValues() {
		log.debug("Restriction Code Validator post construct: " + String.join(", ", restrictionCodes));
		
        this.restrictionCodeList = List.of(restrictionCodes);
	}

	@Override
	public boolean isValid(String value, ConstraintValidatorContext context) {
		log.debug("Validator for restriction code: " + value);
		
		//leave this case to the @NotNull validator
		if (value == null) return true;

		
		if (restrictionCodeList.contains(value)) return true;
		
		return false;
	}

}
