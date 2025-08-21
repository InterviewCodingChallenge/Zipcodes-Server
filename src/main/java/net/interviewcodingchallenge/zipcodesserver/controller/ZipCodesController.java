package net.interviewcodingchallenge.zipcodesserver.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import net.interviewcodingchallenge.zipcodesserver.models.SubmissionDTO;
import net.interviewcodingchallenge.zipcodesserver.models.ZipCodeRange;
import net.interviewcodingchallenge.zipcodesserver.services.ZipCodeServices;


@Slf4j
@RequiredArgsConstructor()
@RestController
@RequestMapping("/zipcodes")
public class ZipCodesController {

    private final ZipCodeServices zipCodeService;

    @Value("${zip.restrictionCodes}")
	public String[] restrictionCodes;


    /**
     * Get zip code range by zip code.
     * 
     * @param zipCode the zip code to search for
     * @return List of ZipCodeRange
     */
    
	@ResponseStatus(HttpStatus.OK)
    @GetMapping()
    public List<ZipCodeRange> getZipCodeRange(@RequestParam(value = "restrictionCode", required = false) String restrictionCode,
                                              @RequestParam(value = "zipCode", required = false) String zipCode) {
    	log.debug(Thread.currentThread().getStackTrace()[1].getMethodName() + " : " + restrictionCode + " ; " + zipCode);

        if (restrictionCode == null && zipCode == null) {
            return zipCodeService.getZipCodeRanges();
        }

        if (restrictionCode != null && zipCode != null) {
            return zipCodeService.getZipCodeRange(new SubmissionDTO(restrictionCode, Integer.parseInt(zipCode), Integer.parseInt(zipCode)));
        }

    	throw new ResponseStatusException(HttpStatus.UNPROCESSABLE_ENTITY);
    	
    }
    
    /**
     * Add a new zip code range.
     * 
     * @param submission the submission containing the zip code range to add
     * @return the added ZipCodeRange
     */
    
    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping ()
    public ZipCodeRange postZipCodeRange(@Valid @RequestBody SubmissionDTO submission, BindingResult bindingResult) {

    	log.debug(Thread.currentThread().getStackTrace()[1].getMethodName() + " ; " +  submission.toString());
    	
        if (bindingResult.hasErrors()) {
        	StringBuilder errorMessages = new StringBuilder();
        	bindingResult.getAllErrors().forEach(error -> {
                log.debug("Validation error: " + error.getDefaultMessage());
        		errorMessages.append(error.getDefaultMessage()  + "; ");
        	});
            throw new ResponseStatusException(HttpStatus.UNPROCESSABLE_ENTITY, errorMessages.toString());
        }
    	
    	return zipCodeService.addZipCodeRange(submission);

    }

    /**
     * Delete a zip code range.
     * 
     * @param submission the submission containing the zip code range to delete
     * @return the deleted ZipCodeRange
     */
    
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @DeleteMapping ()
    public ZipCodeRange deleteZipCodeRange(@RequestParam(value = "restrictionCode", required = true) String restrictionCode,
                                           @RequestParam(value = "lowzipcode", required = true) String lowzipCode,
                                           @RequestParam(value = "highzipcode", required = true) String highzipCode) {

        log.debug(Thread.currentThread().getStackTrace()[1].getMethodName() + " : " + restrictionCode + " ; " + lowzipCode + " ; " + highzipCode);
    	
        SubmissionDTO submission = new SubmissionDTO(restrictionCode, 
                                       Integer.parseInt(lowzipCode), 
                                       Integer.parseInt(highzipCode));

        return zipCodeService.deleteZipCodeRange(submission);
    }

    @DeleteMapping("/{id}")
    public void deleteZipCodeRangeById(@PathVariable String id) {
        log.debug(Thread.currentThread().getStackTrace()[1].getMethodName() + " ; " +  id);

        zipCodeService.deleteById(id);

    }

    /**
     * Get the list of restriction codes.
     * 
     * @return List of restriction codes
     */

    @ResponseStatus(HttpStatus.OK)
    @GetMapping("/restrictionCodes")
    public List<String> getRestrictionCodes() {
        log.debug(Thread.currentThread().getStackTrace()[1].getMethodName());
        return List.of(restrictionCodes);
    }

}
