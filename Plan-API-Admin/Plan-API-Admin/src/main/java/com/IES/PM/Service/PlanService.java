package com.IES.PM.Service;

import java.util.List;

import com.IES.PM.Dto.PlanDto;

public interface PlanService {

	public boolean savePlan(PlanDto plandto);

	public List<PlanDto> getPlans();

	public PlanDto getPlan(Integer planId);

	public boolean updatePlan(Integer planId, String status);
}
