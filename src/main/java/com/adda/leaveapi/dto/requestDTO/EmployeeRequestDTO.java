package com.adda.leaveapi.dto.requestDTO;

import java.time.LocalDate;

import org.springframework.stereotype.Component;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
@Component
public class EmployeeRequestDTO {

	@NotBlank(message = "Employee name cannot be empty")
	@NotNull(message = "Employee name cannot be empty")
	private String empName;
	@Email(message = "Email valid email")
	@NotBlank(message = "Employee email cannot be empty")
	@NotNull(message = "Employee email cannot be empty")
	private String email;
	@NotBlank(message = "Department ")
	@NotNull(message = "Employee department cannot be empty")
	private String department;
	@NotNull(message = "Date cannot be empty")
	private LocalDate joiningDate;
}
