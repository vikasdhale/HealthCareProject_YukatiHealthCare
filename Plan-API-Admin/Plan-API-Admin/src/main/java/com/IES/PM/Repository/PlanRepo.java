package com.IES.PM.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.IES.PM.Entity.PlanMaster;

@Repository
public interface PlanRepo extends JpaRepository<PlanMaster, Integer>{

}
