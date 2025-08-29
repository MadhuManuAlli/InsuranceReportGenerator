package com.nt.Service;



import java.io.File;
import java.util.List;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Example;
import org.springframework.stereotype.Service;

import com.nt.Entity.CitizenPlan;
import com.nt.Repo.CitizenPlanRepository;
import com.nt.SerachRequest.SearchRequest;
import jakarta.servlet.http.HttpServletResponse;

import com.nt.Util.EmailMsg;
import com.nt.Util.ExcelReport;
import com.nt.Util.PdfReport;

@Service
public class CitizenServiceImpl implements CitizenServiceInterface
{
    @Autowired
	private CitizenPlanRepository repo; 
    @Autowired
    private ExcelReport Excel;
    @Autowired
    private PdfReport pdf;
    @Autowired
    private EmailMsg email;
    
	
	@Override
	public List<String> getPlanNames()
	{	
		return repo.getPlanName();
	}

	@Override
	public List<String> getPlanStatus() {
		
		return repo.getPlanStatus();
	}

	@Override
	public List<CitizenPlan> search(SearchRequest request)
	{
		CitizenPlan citizen= new CitizenPlan();
		
		if(request.getPlanName()!=null && !"".equals(request.getPlanName()))
		{
			citizen.setPlanName(request.getPlanName());
		}
		
		if(request.getPlanStatus()!=null && !"".equals(request.getPlanStatus()))
		{
			citizen.setPlanStatus(request.getPlanStatus());
		}
		
		if(request.getGender()!=null && !"".equals(request.getGender()))
		{
			citizen.setGender(request.getGender());
		}
		if(request.getStartDate()!=null && !"".equals(request.getStartDate()+""))
		{
			
			citizen.setStartDate(request.getStartDate());
		}
		if(request.getEndDate()!=null && !"".equals(request.getEndDate()+""))
		{
			citizen.setEndDate(request.getEndDate());
		}
		 Example<CitizenPlan> ex=Example.of(citizen);
		
		return repo.findAll(ex);
	}

	@Override
	public Boolean ExcelReport(HttpServletResponse response) throws Exception 
	{
		List<CitizenPlan> plans = repo.findAll();
		File f= new File("plans.xls");
		Excel.xlReportGenerate(response,plans ,f);
		
		String subjet="This is  From your Life Partner 💕";
		String Body="<h3>I Love You 💖 Potty !!! 😍Tinnava Nanna💞</h3>";
		String to="madhualli78@gmail.com";
		
		email.EmailGeneration(subjet,Body,to,f);
	    return true;
	}

	@Override
	public Boolean PdfReport(HttpServletResponse response) throws Exception 
	{
		List<CitizenPlan> plans = repo.findAll();
		File f= new File("plans.pdf");
		pdf.pdfGenerator(response,plans ,f);
		
		String subjet=" This is citizen-info";
		String Body="<h5>consisting citizen data in the form of pdf</h5>";
		String to="madhualli78@gmail.com";
		
		email.EmailGeneration(subjet,Body,to,f);
	return true;
		
	}

	
	
	
	
	
}
