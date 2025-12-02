package com.adda.leaveapi.dto.responseDTO;

import java.time.LocalDate;

import org.springframework.stereotype.Component;

import lombok.Data;

@Data
@Component
public class LeaveApplicationResponseDTO {

	private String applicationStatus;
	private Long applicationId;

	private EmployeeResponseDTO employee;

	private LeaveTypeResponseDTO leaveType;
	private LocalDate startDate;
	private LocalDate endDate;
	private String reason;

}
