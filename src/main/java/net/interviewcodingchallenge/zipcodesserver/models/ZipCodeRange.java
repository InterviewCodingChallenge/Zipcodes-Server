package net.interviewcodingchallenge.zipcodesserver.models;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Version;
import lombok.Getter;
import lombok.Setter;



@Getter
@Setter
@Entity
public class ZipCodeRange {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="ID")
	private Long id;
	@Version
	@Column(name="VERSION")
	private Long version;
	@Column(name="RESTRICTION_CODE")
	private String restrictionCode;
	@Column(name="LOW_ZIPCODE")
	private Integer lowZipCode;
	@Column(name="HIGH_ZIPCODE")
	private Integer highZipCode;
	
	public ZipCodeRange() {
		// Default constructor for JPA
	}

	/**
	 * Build this object with a range of valid zip codes. 
	 * 1) 5 digits - between lowestZip and highestZip inclusive
	 * 2) lowZip is less than or equal to highZip
	 * @param lowZip
	 * @param highZip
	 */
	public ZipCodeRange(String restrictionCode, Integer lowZip, Integer highZip) {
		this.restrictionCode = restrictionCode;
		this.lowZipCode = lowZip;
		this.highZipCode = highZip;
	}


}


