package com.IES.PM.ServiceImpl;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.IES.PM.Dto.PlanDto;
import com.IES.PM.Entity.PlanMaster;
import com.IES.PM.Enums.ActiveStatus;
import com.IES.PM.Exception.PlanDoesNotExist;
import com.IES.PM.Repository.PlanRepo;
import com.IES.PM.Service.PlanService;

import io.swagger.v3.oas.annotations.info.Info;
import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class PlanServiceImpl implements PlanService {

	@Autowired
	private PlanRepo pr;

	@Override
	public boolean savePlan(PlanDto plandto) {

		ModelMapper model = new ModelMapper();

		log.info("PlanService DTO :: " + plandto);

		PlanMaster pm = new PlanMaster();

		PlanMaster planmaster = model.map(plandto, PlanMaster.class);

		log.info("Plans Master :: " + planmaster);

		PlanMaster planMaster2 = pr.save(planmaster);

		return planMaster2.getPlanId() != null;
	}

	@Override
	public List<PlanDto> getPlans() {

		List<PlanMaster> allPlans = pr.findAll();

//		List<PlanDto> listofDto = new ArrayList<PlanDto>();

		ModelMapper model = new ModelMapper();

		List<PlanDto> listofDto = allPlans.stream().map(plan -> model.map(plan, PlanDto.class))
				.collect(Collectors.toList());

		log.info("List of All Plans :: " + listofDto);

		return listofDto;
	}

	@Override
	public PlanDto getPlan(Integer planId) {

		PlanMaster pm = pr.findById(planId).orElseThrow(() -> new PlanDoesNotExist("Plan Does not Exist With This ID"));

		ModelMapper model = new ModelMapper();

		PlanDto planDto = model.map(pm, PlanDto.class);

		return planDto;
	}

	@Override
	public boolean updatePlan(Integer planId, String status) {
		PlanMaster pm = pr.findById(planId).orElseThrow(() -> new PlanDoesNotExist("Plan Does not Exist With This ID"));

		if (status.equalsIgnoreCase("y")) {

			pm.setActiveSw(ActiveStatus.Y);
			pr.save(pm);
			return true;
		} else {
			pm.setActiveSw(ActiveStatus.N);
			pr.save(pm);
			return true;
		}
	}

}
