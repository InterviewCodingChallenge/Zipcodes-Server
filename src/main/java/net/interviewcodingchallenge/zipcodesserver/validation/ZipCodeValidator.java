package net.interviewcodingchallenge.zipcodesserver.validation;

import jakarta.annotation.PostConstruct;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import lombok.extern.slf4j.Slf4j;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class ZipCodeValidator implements ConstraintValidator<ZipCode, Integer> {

	
	@Value("${zip.lowest}")
	public String lowestZipCodeString;
	
	private Integer lowestZipCode;
	
	@Value("${zip.highest}")
	public String highestZipCodeString;
	
	public Integer highestZipCode;
	
	@PostConstruct
	public void convertValues() {
		log.debug("Validator post construct: " + lowestZipCodeString + " : " + highestZipCodeString); 
		
		try {
			this.lowestZipCode = Integer.parseInt(lowestZipCodeString.trim());
		} catch (NumberFormatException e) {
			log.debug("Invalid lowest zip code value: " + lowestZipCodeString, e);
			this.lowestZipCode = 0; // Bad value if parsing fails

		} 

		try {
			this.highestZipCode = Integer.parseInt(highestZipCodeString.trim());
		} catch (NumberFormatException e) {
			log.debug("Invalid highest zip code value: " + highestZipCodeString, e);
			this.highestZipCode = 0; // Bad value if parsing fails

		}
		
	}

	@Override
	public boolean isValid(Integer value, ConstraintValidatorContext context) {
		log.debug("Validator for zip code: " + value);
		
		//leave this case to the @NotNull validator
		if (value == null) return true;
		
		if (value < this.lowestZipCode || value > this.highestZipCode) return false;
		
		return true;
	}

}
