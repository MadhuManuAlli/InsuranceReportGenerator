package com.nt.RestController;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.nt.SerachRequest.SearchRequest;
import com.nt.Service.CitizenServiceInterface;

import jakarta.servlet.http.HttpServletResponse;

@Controller
public class CitizenController {

	@Autowired
	private CitizenServiceInterface service;

	@PostMapping("/search")
	public String Search(@ModelAttribute("search") SearchRequest request, Model model) {
		model.addAttribute("items", service.search(request));
		init(model);
		return "index";

	}

	private void init(Model model) {
		model.addAttribute("planNames", service.getPlanNames());
		model.addAttribute("planstatus", service.getPlanStatus());
	}

	@GetMapping("/home")
	public String HomePage(Model model) {
		SearchRequest Search = new SearchRequest();
		model.addAttribute("search", Search);
		init(model);
		System.out.println(service.getPlanNames());
		System.out.println(service.getPlanStatus());
		return "index";
	}

	@GetMapping("/Excel")
	public void exportExcel(HttpServletResponse response, Model model) throws Exception {
		response.setContentType("Application/vnd.ms-excel");
		response.setHeader("Content-Disposition","attachment; filename=plans.xls");
		Boolean status = service.ExcelReport(response);
		if(status)
		{
			model.addAttribute("msg","Excel Report sended to Your Mail");
		}
	}

	@GetMapping("/pdf")
	public void exportPDF(HttpServletResponse response,Model model) throws Exception
	{
	     response.setContentType("application/pdf");
		 response.addHeader("Content-Disposition", "attachment; filename=plans.pdf");
		Boolean status = service.PdfReport(response);
	   if(status)
	   {
		   model.addAttribute("msg","Pdf Report sended To your Email");
	   }
	
	}
	

}
