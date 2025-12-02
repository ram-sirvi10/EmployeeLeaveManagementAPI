package com.adda.leaveapi.dto.requestDTO;

import java.time.LocalDate;

import org.springframework.stereotype.Component;

import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
@Component
public class LeaveApplicationRequestDTO {


	@NotNull(message = "Employee id is required")
	private Long empId;

	@NotNull(message = "Leave type id is required")
	private Long leaveTypeId;

	@NotNull(message = "Start date is required")
	@FutureOrPresent(message = "Start date must be today or in the future")
	private LocalDate startDate;

	@NotNull(message = "End date is required")
	@FutureOrPresent(message = "End date must be today or in the future")
	private LocalDate endDate;

	@NotBlank(message = "Reason for leave is required")
	@Size(min = 20, max = 255, message = "Reason must be between 20 to 255 characters")
	private String reason;

	@Min(value = 0, message = "Total approved leave days cannot be negative")
	private Integer totalApproveLeaveDays;

}
