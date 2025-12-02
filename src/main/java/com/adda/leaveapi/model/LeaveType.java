package com.adda.leaveapi.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
@Data
public class LeaveType {

	@Id
	@GeneratedValue
	private Long leaveTypeId;
	private String leaveName;
	private Integer maxDays;

}
