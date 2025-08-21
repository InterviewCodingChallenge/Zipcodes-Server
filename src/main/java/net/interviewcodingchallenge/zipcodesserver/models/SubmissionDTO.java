package net.interviewcodingchallenge.zipcodesserver.models;

import org.springframework.stereotype.Component;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import lombok.ToString;
import lombok.extern.slf4j.Slf4j;
import net.interviewcodingchallenge.zipcodesserver.validation.RestrictionCode;
import net.interviewcodingchallenge.zipcodesserver.validation.ZipCode;


/**
 * @author Bill
 *
 */
@Slf4j
@Getter
@Setter
@RequiredArgsConstructor
@ToString
@Component
public class SubmissionDTO {


	@NotNull(message="{zipcode.restrictioncoderequired}")
    @RestrictionCode(message="{zipcode.restrictioncodeinvalid}")
	private String restrictionCode;

	@NotNull(message="{zipcode.lowziprequired}")
    @ZipCode(message="{zipcode.lowzipinvalid}")
	private Integer lowZipCode;
    
	@NotNull(message="{zipcode.highziprequired}")
    @ZipCode(message="{zipcode.highzipinvalid}")
	private Integer highZipCode;

	public SubmissionDTO(String restrictionCode, Integer lowZipCode, Integer highZipCode) {
		this.restrictionCode = restrictionCode;
		this.lowZipCode = lowZipCode;
		this.highZipCode = highZipCode;
	}

}
