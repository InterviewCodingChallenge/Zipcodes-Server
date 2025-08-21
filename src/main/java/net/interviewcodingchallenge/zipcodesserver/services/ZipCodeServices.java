package net.interviewcodingchallenge.zipcodesserver.services;


import java.util.List;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import net.interviewcodingchallenge.zipcodesserver.models.SubmissionDTO;
import net.interviewcodingchallenge.zipcodesserver.models.ZipCodeRange;
import net.interviewcodingchallenge.zipcodesserver.repositories.ZipCodesRepository;

@Slf4j
@RequiredArgsConstructor
@Service
public class ZipCodeServices {

    private final ZipCodesRepository repository;

    @Value("${zip.notfound}")
	String notFoundMessage;
	
	@Value("${zip.rangenotvalid}")
	String notValidMessage;
	

	public List<ZipCodeRange> getZipCodeRanges() {
		log.debug(Thread.currentThread().getStackTrace()[1].getMethodName() );

        //return repository.findAll();
		return repository.findAll(Sort.by(Sort.Direction.ASC, "restrictionCode", "lowZipCode"));

	}
	
	public List<ZipCodeRange> getZipCodeRange(SubmissionDTO submission) {
		log.debug(Thread.currentThread().getStackTrace()[1].getMethodName()  + submission);
		
		try {
			return repository.findByRestrictionCodeZipCode(submission.getRestrictionCode(), submission.getLowZipCode());
		} catch (Exception e) {
			throw new ResponseStatusException(HttpStatus.NOT_FOUND, notFoundMessage);
		}

	}
	
	@Transactional
	public ZipCodeRange addZipCodeRange(SubmissionDTO submission) {
		log.debug(Thread.currentThread().getStackTrace()[1].getMethodName()  + " : " + submission);
		
		Integer lowZipCode = submission.getLowZipCode();
		Integer highZipCode = submission.getHighZipCode();
		
		if (lowZipCode > highZipCode) {
			throw new ResponseStatusException(HttpStatus.UNPROCESSABLE_ENTITY, notValidMessage);
		}

		for (ZipCodeRange range : repository.findByRange(submission.getRestrictionCode(), lowZipCode, highZipCode)) {
			log.debug("add range: " + range.toString());
			
			if (range.getLowZipCode() < lowZipCode) {
				lowZipCode = range.getLowZipCode();
			}
			if (range.getHighZipCode() > highZipCode) {
				highZipCode = range.getHighZipCode();
			}
			repository.deleteById(range.getId());
		};
		
		ZipCodeRange range = new ZipCodeRange(submission.getRestrictionCode(), lowZipCode, highZipCode);
		return repository.save(range);
		
	}

	@Transactional
	public ZipCodeRange deleteZipCodeRange(SubmissionDTO submission) {

		log.debug(Thread.currentThread().getStackTrace()[1].getMethodName()  + " : " + submission);

		Integer lowZipCode = submission.getLowZipCode();
		Integer highZipCode = submission.getHighZipCode();
		
		if (lowZipCode > highZipCode) {
			throw new ResponseStatusException(HttpStatus.UNPROCESSABLE_ENTITY, notValidMessage);
		}

		for (ZipCodeRange range : repository.findByRange(submission.getRestrictionCode(), lowZipCode, highZipCode)) {

			log.debug("delete range: " + range.toString());

			if (range.getLowZipCode() < lowZipCode) {
				lowZipCode = range.getLowZipCode();
			}
			if (range.getHighZipCode() > highZipCode) {
				highZipCode = range.getHighZipCode();
			}
			
			repository.deleteById(range.getId());
		};

		/*
		 * If there is a lower low, create a new range from the lower low and the submission low-1.
		 */
		
		if (lowZipCode < submission.getLowZipCode()) {
			repository.save(new ZipCodeRange(submission.getRestrictionCode(), lowZipCode, submission.getLowZipCode() - 1));
		}

		/*
		 * If there is a higher high, then create a new range from the submission high + 1 and the higher high.
		 */
		if (highZipCode > submission.getHighZipCode()) {
			repository.save(new ZipCodeRange(submission.getRestrictionCode(), submission.getHighZipCode() + 1, highZipCode));
		}

		return new ZipCodeRange(submission.getRestrictionCode(), lowZipCode, highZipCode);

	}

	public void deleteById(String id) {
		log.debug(Thread.currentThread().getStackTrace()[1].getMethodName()  + " : " + id);

		repository.deleteById(Long.valueOf(id));
	}
	
}
