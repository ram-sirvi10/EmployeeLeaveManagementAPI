package com.adda.leaveapi.model;

import java.time.LocalDate;

import com.adda.leaveapi.enums.ApplicationStatus;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.Data;

@Entity
@Data
public class LeaveApplication {
	@Id
	@GeneratedValue
	private Long applicationId;
	@ManyToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "empId")
	private Employee employee;
	@ManyToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "leaveTypeId")
	private LeaveType leaveType;
	private LocalDate startDate;
	private LocalDate endDate;
	private String reason;
	 @Enumerated(EnumType.STRING)
	private ApplicationStatus applicationStatus;

}
