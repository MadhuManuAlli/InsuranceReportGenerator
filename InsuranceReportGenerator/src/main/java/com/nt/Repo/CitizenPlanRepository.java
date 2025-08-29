package com.nt.Repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.nt.Entity.CitizenPlan;

public interface CitizenPlanRepository extends JpaRepository<CitizenPlan, Integer>
{
	@Query("SELECT DISTINCT c.planName FROM CitizenPlan c")
	public List<String> getPlanName();

	@Query("SELECT DISTINCT c.planStatus FROM CitizenPlan c")
	public List<String> getPlanStatus();
	
}
