package com.nt.Util;

import java.io.File;
import java.io.FileOutputStream;
import java.util.List;

import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.nt.Entity.CitizenPlan;
import com.nt.Repo.CitizenPlanRepository;

import jakarta.servlet.ServletOutputStream;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class ExcelReport 
{
	@Autowired
	private CitizenPlanRepository repo;

	public void xlReportGenerate(HttpServletResponse response,List<CitizenPlan>plans, File f) throws Exception
	{
		Workbook book = new HSSFWorkbook();
		Sheet sheet = book.createSheet();
		Row HeaderRow = sheet.createRow(0);
	
		 HeaderRow.createCell(0).setCellValue("Citizen_Id");
		    HeaderRow.createCell(1).setCellValue("Citizen_Name");
		    HeaderRow.createCell(2).setCellValue("Email");
		    HeaderRow.createCell(3).setCellValue("Phone_No");
		    HeaderRow.createCell(4).setCellValue("Plan_Name");
		    HeaderRow.createCell(5).setCellValue("Plan_Status");
		    HeaderRow.createCell(6).setCellValue("Plan_Start_Date");
		    HeaderRow.createCell(7).setCellValue("Plan_End_Date");
		    HeaderRow.createCell(8).setCellValue("Benifit_Amount");
		    HeaderRow.createCell(9).setCellValue("Terminated_Date");
		    HeaderRow.createCell(10).setCellValue("Termination_Reason");

		    int rowIndexNumber=1;
		    for(CitizenPlan plan:plans)
		    {
		    	Row row = sheet.createRow(rowIndexNumber);
		    	row.createCell(0).setCellValue(plan.getCitizenId());
		    	row.createCell(1).setCellValue(plan.getCitizenName());
		    	row.createCell(2).setCellValue(plan.getEmail());
		    	row.createCell(3).setCellValue(
		            plan.getPhoneNo() != null ? plan.getPhoneNo().toString() : "N/A");
		    	row.createCell(4).setCellValue(plan.getPlanName());
		    	row.createCell(5).setCellValue(plan.getPlanStatus());
		    	row.createCell(6).setCellValue(plan.getStartDate() != null ? plan.getStartDate().toString() : "N/A");
		    	row.createCell(7).setCellValue(plan.getEndDate() != null ? plan.getEndDate().toString() : "N/A");
		        if(plan.getBenifitAmount() != null )
		        {
		        	row.createCell(8).setCellValue(plan.getBenifitAmount());
				             
		        }
		        	
		        row.createCell(9).setCellValue(plan.getTerminatedDate() != null ? plan.getTerminatedDate().toString() : "N/A");
		        if(plan.getTerminatedDate()!=null && !"".equals(plan.getTerminatedDate()+""))
		        {
		        	row.createCell(10).setCellValue(plan.getTerminationReason()); 
		        }
		        else
		        {
		        	row.createCell(10).setCellValue("N/A"); 
		        }
                rowIndexNumber++;
                
		        
		    }
		    
		FileOutputStream fos= new FileOutputStream(f);
		book.write(fos);
		book.close();
		
		    ServletOutputStream outputStream = response.getOutputStream();
		    book.write(outputStream);
		    book.close();
		
		
	}
	
	
	
	
	
	
}
