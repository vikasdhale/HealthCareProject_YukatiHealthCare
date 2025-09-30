package com.IES.CM.ServiceImpl;

import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.IES.CM.Dto.CitizenDto;
import com.IES.CM.Dto.SsnWebRequestDto;
import com.IES.CM.Dto.SsnWebResponseDto;
import com.IES.CM.Entity.CitizenApplication;
import com.IES.CM.Entity.PlanMaster;
import com.IES.CM.Entity.User;
import com.IES.CM.Exception.ApplicationNotFoundWithThisId;
import com.IES.CM.Exception.PlanNotFoundWithName;
import com.IES.CM.Exception.UserNoFoungThisID;
import com.IES.CM.Repository.AuthenticationRepo;
import com.IES.CM.Repository.CitizenArRepo;
import com.IES.CM.Repository.PlanRepo;
import com.IES.CM.Service.CitizenArService;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class CitizenArServiceImpl implements CitizenArService {

	@Autowired
	private CitizenArRepo citizenArRepo;

	@Autowired
	private PlanRepo pr;

	@Autowired
	private AuthenticationRepo authrep;

	@Override
	@PreAuthorize("hasAnyRole('Citizne')")
	public boolean createApplication(CitizenDto citizenDto) {

		log.info("Citizen Service :: " + citizenDto);

		String url = "http://localhost:7777/checkSsn";

		Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
		User authenticatedUser = (User) authentication.getPrincipal();
		log.info("AUth User : " + authenticatedUser);

		SsnWebRequestDto ssnWebRequestDto = new SsnWebRequestDto();
		ssnWebRequestDto.setCitizenName(citizenDto.getFullname());
		ssnWebRequestDto.setCitizenDob(citizenDto.getDob() + "");
		String ssn = String.valueOf(citizenDto.getSsn());
		ssnWebRequestDto.setCitizenSsnNo(ssn);

		RestTemplate rt = new RestTemplate();
		ResponseEntity<SsnWebResponseDto> response = rt.postForEntity(url, ssnWebRequestDto, SsnWebResponseDto.class);

		if (response.getBody().getStateName().equalsIgnoreCase("Rhode Island")) {
			if (authenticatedUser != null) {
				ModelMapper model = new ModelMapper();
				CitizenApplication cap = model.map(citizenDto, CitizenApplication.class);

				cap.setUser(authenticatedUser);

				PlanMaster plan = pr.findByPlanName(citizenDto.getPlanName())
						.orElseThrow(() -> new PlanNotFoundWithName("Plan Doesnot Exist with this name"));
				cap.setPlan(plan);

				citizenArRepo.save(cap);

				return true;

			}
		}

		return false;
	}

	@Override
	@PreAuthorize("hasAnyRole('Admin','Citizne')")
	public CitizenApplication getApp(Integer appNum) {

		return citizenArRepo.findById(appNum)
				.orElseThrow(() -> new ApplicationNotFoundWithThisId("Application Number invalid!!"));
	}

	@Override
	@PreAuthorize("hasAnyRole('Admin','Citizne')")
	public List<CitizenApplication> getApps() {

		return citizenArRepo.findAll();
	}

	@Override
	@PreAuthorize("hasAnyRole('Citizne')")
	public CitizenApplication getAppWithCitizenId(Integer citizenId) {

		User user = authrep.findById(citizenId).orElseThrow(() -> new UserNoFoungThisID("Citizen ID Invalid!! "));

		CitizenApplication Application = citizenArRepo.findByUser(user)
				.orElseThrow(() -> new UserNoFoungThisID("Citizen ID Invalid!! "));

		return Application;

	}

}
