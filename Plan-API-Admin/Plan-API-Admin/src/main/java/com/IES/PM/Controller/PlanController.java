package com.IES.PM.Controller;

import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.IES.PM.Dto.PlanDto;
import com.IES.PM.Repository.PlanRepo;
import com.IES.PM.Service.PlanService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;

@RestController
@Slf4j
@RequestMapping("/ies/plan/admin")
@Tag(name = "Plans-API")
public class PlanController {

	@Autowired
	private PlanService ps;

	@PostMapping("/createPlan")
	@PreAuthorize("hasAnyRole('Admin')")
	@Operation(description = "Plan Creation only Admin", summary = "Plan Creation")
	public ResponseEntity<?> savePlan(@Valid @RequestBody PlanDto plandto) {

		log.info("PlanController :: " + plandto);

		boolean savePlanResult = ps.savePlan(plandto);

		if (savePlanResult) {
			return new ResponseEntity("Plan created successfully!!", HttpStatus.CREATED);
		} else {
			return new ResponseEntity("Plan Not created", HttpStatus.BAD_REQUEST);
		}

	}

	@GetMapping("/getAllPlans")
	@PreAuthorize("hasAnyRole('Admin')")
	@Operation(description = "Get All plans only Admin", summary = "Get All Plans")
	public ResponseEntity<?> getAllPlans() {
		log.info("PlanController");

		return new ResponseEntity(ps.getPlans(), HttpStatus.OK);

	}

	@GetMapping("/getPlan/{PlanId}")
	@PreAuthorize("hasAnyRole('Admin')")
	@Operation(description = "Get Single plan only Admin", summary = "Get Single Plan")
	public ResponseEntity<?> getPlan(@PathVariable Integer PlanId) {

		log.info("PlanController :: " + PlanId);

		PlanDto plan = ps.getPlan(PlanId);

		return new ResponseEntity(plan, HttpStatus.OK);

	}

	@PutMapping("/updatePlan/{PlanId}/{status}")
	@PreAuthorize("hasAnyRole('Admin')")
	@Operation(description = "Update Plan By Plan ID ", summary = "Update Plan ")
	public ResponseEntity<?> updatePlan(@PathVariable Integer PlanId, @PathVariable String status) {

		log.info("PlanController :: " + PlanId);

		boolean updatePlanResult = ps.updatePlan(PlanId, status);

		if (updatePlanResult) {
			return new ResponseEntity("Plan Updated Sucessfully", HttpStatus.OK);
		} else {
			return new ResponseEntity("Plan Not Updated ", HttpStatus.BAD_REQUEST);
		}

	}

}
