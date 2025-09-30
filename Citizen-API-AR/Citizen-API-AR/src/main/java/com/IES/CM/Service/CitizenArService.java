package com.IES.CM.Service;

import java.util.List;

import com.IES.CM.Dto.CitizenDto;
import com.IES.CM.Entity.CitizenApplication;

public interface CitizenArService {

	public boolean createApplication(CitizenDto citizenDto);

	public CitizenApplication getApp(Integer appNum);

	public List<CitizenApplication> getApps();

	public CitizenApplication getAppWithCitizenId(Integer citizenId);

}
