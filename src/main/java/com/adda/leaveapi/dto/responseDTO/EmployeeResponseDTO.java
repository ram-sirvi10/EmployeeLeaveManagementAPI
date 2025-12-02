package com.adda.leaveapi.dto.responseDTO;

import java.time.LocalDate;

import org.springframework.stereotype.Component;

import lombok.Data;

@Data
@Component
public class EmployeeResponseDTO {

	private Long empId;
	private String empName;
	private String email;
	private String department;
	private LocalDate joiningDate;
}
