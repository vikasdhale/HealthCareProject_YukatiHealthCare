package com.IES.PM.Dto;

import java.time.LocalDate;

import javax.persistence.Column;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

import com.IES.PM.Enums.ActiveStatus;

import lombok.Data;
import lombok.extern.slf4j.Slf4j;

@Data
@Slf4j
public class PlanDto {

	@NotBlank(message = "Plan name is mandatory")
	@Size(min = 3, max = 100, message = "Plan name must be between 3 and 100 characters")
	@Column(name = "plan_name", nullable = false)
	private String planName;

	@NotNull(message = "Plan start date is required")
	@Column(name = "plan_start_date")
	private LocalDate planStartDate;

	@NotNull(message = "Plan end date is required")
	@Column(name = "plan_end_date")
	private LocalDate planEndDate;

	@NotNull(message = "Plan status is required (Y or N)")
	@Enumerated(EnumType.STRING)
	@Column(name = "active_sw")
	private ActiveStatus activeSw;

	@Size(max = 255, message = "Comments cannot be more than 255 characters")
	@Column(name = "comments")
	private String comments;

}
