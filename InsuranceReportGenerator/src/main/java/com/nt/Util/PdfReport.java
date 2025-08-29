package com.nt.Util;

import java.io.File;
import java.io.FileOutputStream;

import java.util.List;

import org.springframework.stereotype.Component;

import com.lowagie.text.Document;
import com.lowagie.text.Paragraph;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;
import com.nt.Entity.CitizenPlan;

import jakarta.servlet.http.HttpServletResponse;

@Component
public class PdfReport 
{

	public void pdfGenerator(HttpServletResponse response,List<CitizenPlan>plans, File f) throws Exception
	{
		
		Document doc= new Document();
		PdfWriter.getInstance(doc,response.getOutputStream());
		PdfWriter.getInstance(doc,new FileOutputStream(f));
		doc.open();
		
		Paragraph p= new Paragraph("Citizen-Info");
		doc.add(p);
		
		PdfPTable table= new PdfPTable(8);
		table.setWidthPercentage(100);
		table.addCell("Citizen_id");
		table.addCell("Citizen_Name");
		table.addCell("Email");
		table.addCell("Phone_No");
		table.addCell("Plan_Name");
		table.addCell("Plan_Status");
		table.addCell("Plan_Start_Date");
		table.addCell("Plan_End_Date");

		for(CitizenPlan plan:plans)
		{
			table.addCell(plan.getCitizenId().toString());
			table.addCell(plan.getCitizenName().toString());
			table.addCell(plan.getEmail());
			table.addCell(plan.getPhoneNo() != null ? plan.getPhoneNo().toString() : "N/A");
			table.addCell(plan.getPlanName()!=null? plan.getPlanName().toString():"N/A");
			table.addCell(plan.getPlanStatus()!=null? plan.getPlanStatus().toString():"N/A");
			table.addCell(plan.getStartDate()+"");
			table.addCell(plan.getEndDate()+"");
			
		}
		doc.add(table);
		doc.close();
	}
	
	
	
	
}
