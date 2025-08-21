package net.interviewcodingchallenge.zipcodesserver.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import net.interviewcodingchallenge.zipcodesserver.models.ZipCodeRange;

public interface ZipCodesRepository extends JpaRepository<ZipCodeRange, Long> {

	
	/**
	 * Find a ZipCodeRange by Restriction Code and Zip Code.
	 * The zip code is found if it exists within a range.
	 * 
	 * @param restrictionCode
	 * @param zipCode
	 * @return ZipCodeRange
	 */
	@Query("SELECT z FROM ZipCodeRange z WHERE z.restrictionCode = :restrictionCode AND z.lowZipCode <= :zipCode AND z.highZipCode >= :zipCode")
	public List<ZipCodeRange> findByRestrictionCodeZipCode(@Param("restrictionCode") String restrictionCode, @Param("zipCode") Integer zipCode);


	/**
	 * Find a ZipCodeRange by Zip Code high and low values in a range.
	 * 
	 * 
	 * The zip code is found if it exists within a range.
	 * 
	 * @param restrictionCode
	 * @param zipCodeLow
	 * @param zipCodeHigh
	 * @return List<ZipCodeRange>
	 */
	@Query("SELECT z FROM ZipCodeRange z WHERE z.restrictionCode = :restrictionCode AND ((z.lowZipCode <= :lowZipCode AND z.highZipCode >= :lowZipCode) OR (z.lowZipCode <= :highZipCode AND z.highZipCode >= :highZipCode))")
	public List<ZipCodeRange> findByRange(@Param("restrictionCode") String restrictionCode, @Param("lowZipCode") Integer lowZipCode, @Param("highZipCode") Integer highZipCode);



	/**
	 * Find a ZipCodeRange by Zip Code.
	 * The zip code is found if it exists within a range.
	 * 
	 * @param zipCode
	 * @return ZipCodeRange
	 */
	@Query("SELECT z FROM ZipCodeRange z WHERE z.lowZipCode <= :zipCode AND z.highZipCode >= :zipCode")
	public List<ZipCodeRange> findByZipCode(@Param("zipCode") Integer zipCode);

}
