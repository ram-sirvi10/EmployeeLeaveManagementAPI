package com.adda.leaveapi.dto.requestDTO;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class LeaveTypeRequestDTO {
	@NotBlank(message = "Leave name is required")
	@Size(min = 3 ,max = 30, message = "Leave name must be between 3 to 30 characters")
	private String leaveName;

	@NotNull(message = "Maximum days for leave cannot be null")
	@Min(value = 1, message = "Maximum leave days must be at least 1")
	private Integer maxDays;
}
