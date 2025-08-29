package com.nt.Service;

import java.util.List;

import com.nt.Entity.CitizenPlan;
import com.nt.SerachRequest.SearchRequest;

import jakarta.servlet.http.HttpServletResponse;

public interface CitizenServiceInterface
{

	public List<String>getPlanNames();
	public List<String>getPlanStatus();
	public List<CitizenPlan>search(SearchRequest request);
	public Boolean ExcelReport(HttpServletResponse response)throws Exception;
	public Boolean PdfReport(HttpServletResponse response) throws Exception;
	
	
	
	
	
}
