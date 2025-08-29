package com.nt.Runner;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

import com.nt.Entity.CitizenPlan;
import com.nt.Repo.CitizenPlanRepository;
@Component
public class CitizenRunner implements ApplicationRunner
{
    @Autowired
	private CitizenPlanRepository repo;
    
	@Override
	public void run(ApplicationArguments args) throws Exception 
	{
		
	  repo.deleteAll();
	  //Cash Data
	  CitizenPlan c1= new CitizenPlan();
	  c1.setCitizenName("MadhuSudhan");
	  c1.setGender("Male");
	  c1.setPhoneNo(8794798764L);
	  c1.setEmail("madhualli061@gmail.com");
	  c1.setPlanName("Cash");
	  c1.setPlanStatus("Approved");
	  c1.setStartDate(LocalDate.now());
	  c1.setEndDate(LocalDate.now().plusMonths(6));
	  c1.setBenifitAmount(3000.00);
	  
	  CitizenPlan c2= new CitizenPlan();
	  c2.setCitizenName("Kiran");
	  c2.setGender("Male");
	  c2.setPhoneNo(9867098764L);
	  c2.setEmail("Kiran4321@gmail.com");
	  c2.setPlanName("Cash");
	  c2.setPlanStatus("Denied");
	  c2.setDenailReason("Rental income");
	  
	  CitizenPlan c3= new CitizenPlan();
	  c3.setCitizenName("Shiva");
	  c3.setGender("Male");
	  c3.setPhoneNo(6307098764L);
	  c3.setEmail("Shiva765@gmail.com");
	  c3.setPlanName("Cash");
	  c3.setPlanStatus("Terminated");
	  c3.setStartDate(LocalDate.now().minusMonths(4));
	  c3.setEndDate(LocalDate.now().plusMonths(6));
	  c3.setTerminatedDate(LocalDate.now());
	  c3.setTerminationReason("Employeed");
	  
	  
	  CitizenPlan c4= new CitizenPlan();
	  c4.setCitizenName("Raja");
	  c4.setGender("Male");
	  c4.setPhoneNo(7643095933L);
	  c4.setEmail("Raja4595@gmail.com");
	  c4.setPlanName("Food");
	  c4.setPlanStatus("Approved");
	  c4.setStartDate(LocalDate.now());
	  c4.setEndDate(LocalDate.now().plusMonths(6));
	  c1.setBenifitAmount(70443.00);
	  
	  CitizenPlan c5= new CitizenPlan();
	  c5.setCitizenName("Lalitha");
	  c5.setGender("Female");
	  c5.setPhoneNo(6403287264L);
	  c5.setEmail("Lalitha1@gmail.com");
	  c5.setPlanName("Food");
	  c5.setPlanStatus("Denied");
	  c5.setDenailReason("Property income");
	  
	  CitizenPlan c6= new CitizenPlan();
	  c6.setCitizenName("Bharath");
	  c6.setGender("Male");
	  c6.setPhoneNo(9865748329L);
	  c6.setEmail("Bharath433@gmail.com");
	  c6.setPlanName("Food");
	  c6.setPlanStatus("Terminated");
	  c6.setStartDate(LocalDate.now().minusMonths(4));
	  c6.setEndDate(LocalDate.now().plusMonths(6));
	  c6.setTerminatedDate(LocalDate.now());
	  c6.setTerminationReason("Govt Job");
	  
	  CitizenPlan c7= new CitizenPlan();
	  c7.setCitizenName("Ramya");
	  c7.setGender("Fe-Male");
	  c7.setPhoneNo(9823135933L);
	  c7.setEmail("Ramya95@gmail.com");
	  c7.setPlanName("Medical");
	  c7.setPlanStatus("Approved");
	  c7.setStartDate(LocalDate.now());
	  c7.setEndDate(LocalDate.now().plusMonths(6));
	  c7.setBenifitAmount(59343.00);
	  
	  CitizenPlan c8= new CitizenPlan();
	  c8.setCitizenName("Kalyan");
	  c8.setGender("male");
	  c8.setPhoneNo(8886812419L);
	  c8.setEmail("KalyanKumar32@gmail.com");
	  c8.setPlanName("Medical");
	  c8.setPlanStatus("Denied");
	  c8.setDenailReason("Not Meeting Eligibility Criteria");
	  
	  CitizenPlan c9= new CitizenPlan();
	  c9.setCitizenName("Manohara");
	  c9.setGender("Male");
	  c9.setPhoneNo(6303098030L);
	  c9.setEmail("ManoharAlli@gmail.com");
	  c9.setPlanName("Medical");
	  c9.setPlanStatus("Terminated");
	  c9.setStartDate(LocalDate.now().minusMonths(4));
	  c9.setEndDate(LocalDate.now().plusMonths(6));
	  c9.setTerminatedDate(LocalDate.now());
	  c9.setTerminationReason("Miss Leading info");
	  
	  
	  CitizenPlan c10= new CitizenPlan();
	  c10.setCitizenName("Pavani");
	  c10.setGender("Fe-Male");
	  c10.setPhoneNo(9704221038L);
	  c10.setEmail("Pavani321@gmail.com");
	  c10.setPlanName("Employment");
	  c10.setPlanStatus("Approved");
	  c10.setStartDate(LocalDate.now());
	  c10.setEndDate(LocalDate.now().plusMonths(6));
	  c10.setBenifitAmount(95843.00);
	  

	  CitizenPlan c11= new CitizenPlan();
	  c11.setCitizenName("Mokshith");
	  c11.setGender("male");
	  c11.setPhoneNo(7569789658L);
	  c11.setEmail("Mokshith84@gmail.com");
	  c11.setPlanName("Employment");
	  c11.setPlanStatus("Denied");
	  c11.setDenailReason("Exceed Employement");
	  
	  CitizenPlan c12= new CitizenPlan();
	  c12.setCitizenName("Praneeth");
	  c12.setGender("Male");
	  c12.setPhoneNo(7675002113L);
	  c12.setEmail("PraneethAlli76@gmail.com");
	  c12.setPlanName("Employment");
	  c12.setPlanStatus("Terminated");
	  c12.setStartDate(LocalDate.now().minusMonths(4));
	  c12.setEndDate(LocalDate.now().plusMonths(6));
	  c12.setTerminatedDate(LocalDate.now());
	  c12.setTerminationReason("Consistently Poor Performance");
	  
	  CitizenPlan p1 = new CitizenPlan();
	  p1.setCitizenName("Raghavendra");
	  p1.setGender("Male");
	  p1.setPhoneNo(9876543201L);
	  p1.setEmail("raghav@gmail.com");
	  p1.setPlanName("Cash");
	  p1.setPlanStatus("Approved");
	  p1.setStartDate(LocalDate.now());
	  p1.setEndDate(LocalDate.now().plusMonths(8));
	  p1.setBenifitAmount(4500.00);
	  
	  CitizenPlan p2 = new CitizenPlan();
	  p2.setCitizenName("Sindhu");
	  p2.setGender("Female");
	  p2.setPhoneNo(9988776655L);
	  p2.setEmail("sindhu@gmail.com");
	  p2.setPlanName("Cash");
	  p2.setPlanStatus("Denied");
	  p2.setDenailReason("Above income limit");
      
	  CitizenPlan p3 = new CitizenPlan();
	  p3.setCitizenName("Vikram");
	  p3.setGender("Male");
	  p3.setPhoneNo(9123456780L);
	  p3.setEmail("vikram@gmail.com");
	  p3.setPlanName("Cash");
	  p3.setPlanStatus("Terminated");
	  p3.setStartDate(LocalDate.now().minusMonths(5));
	  p3.setEndDate(LocalDate.now().plusMonths(2));
	  p3.setTerminatedDate(LocalDate.now());
	  p3.setTerminationReason("Fraudulent documents");
    
	  
	  CitizenPlan p4 = new CitizenPlan();
	  p4.setCitizenName("Harini");
	  p4.setGender("Female");
	  p4.setPhoneNo(9090909090L);
	  p4.setEmail("harini@gmail.com");
	  p4.setPlanName("Food");
	  p4.setPlanStatus("Approved");
	  p4.setStartDate(LocalDate.now());
	  p4.setEndDate(LocalDate.now().plusMonths(6));
	  p4.setBenifitAmount(6200.00);
	  
	  CitizenPlan p5 = new CitizenPlan();
	  p5.setCitizenName("Sathish");
	  p5.setGender("Male");
	  p5.setPhoneNo(9111223344L);
	  p5.setEmail("sathish@gmail.com");
	  p5.setPlanName("Food");
	  p5.setPlanStatus("Denied");
	  p5.setDenailReason("Not in targeted region");
	  
	  CitizenPlan p6 = new CitizenPlan();
	  p6.setCitizenName("Deepa");
	  p6.setGender("Female");
	  p6.setPhoneNo(9099888777L);
	  p6.setEmail("deepa@gmail.com");
	  p6.setPlanName("Food");
	  p6.setPlanStatus("Terminated");
	  p6.setStartDate(LocalDate.now().minusMonths(3));
	  p6.setEndDate(LocalDate.now().plusMonths(5));
	  p6.setTerminatedDate(LocalDate.now());
	  p6.setTerminationReason("Misuse of benefits");
	  
	  CitizenPlan p7 = new CitizenPlan();
	  p7.setCitizenName("Anil Kumar");
	  p7.setGender("Male");
	  p7.setPhoneNo(9000111222L);
	  p7.setEmail("anil@gmail.com");
	  p7.setPlanName("Medical");
	  p7.setPlanStatus("Approved");
	  p7.setStartDate(LocalDate.now());
	  p7.setEndDate(LocalDate.now().plusMonths(12));
	  p7.setBenifitAmount(85000.00);
	  
	  CitizenPlan p8 = new CitizenPlan();
	  p8.setCitizenName("Meghana");
	  p8.setGender("Female");
	  p8.setPhoneNo(8888777766L);
	  p8.setEmail("meghana@gmail.com");
	  p8.setPlanName("Medical");
	  p8.setPlanStatus("Denied");
	  p8.setDenailReason("Medical condition not covered");
	  
	  CitizenPlan p9 = new CitizenPlan();
	  p9.setCitizenName("Srinivas");
	  p9.setGender("Male");
	  p9.setPhoneNo(9191919191L);
	  p9.setEmail("srinivas@gmail.com");
	  p9.setPlanName("Medical");
	  p9.setPlanStatus("Terminated");
	  p9.setStartDate(LocalDate.now().minusMonths(6));
	  p9.setEndDate(LocalDate.now().plusMonths(4));
	  p9.setTerminatedDate(LocalDate.now());
	  p9.setTerminationReason("Failure to attend check-ups");

	  
	  CitizenPlan p10 = new CitizenPlan();
	  p10.setCitizenName("Priyanka");
	  p10.setGender("Female");
	  p10.setPhoneNo(9666443322L);
	  p10.setEmail("priyanka@gmail.com");
	  p10.setPlanName("Employment");
	  p10.setPlanStatus("Approved");
	  p10.setStartDate(LocalDate.now());
	  p10.setEndDate(LocalDate.now().plusMonths(9));
	  p10.setBenifitAmount(96000.00);

	  CitizenPlan p11 = new CitizenPlan();
	  p11.setCitizenName("Arjun");
	  p11.setGender("Male");
	  p11.setPhoneNo(9555333444L);
	  p11.setEmail("arjun@gmail.com");
	  p11.setPlanName("Employment");
	  p11.setPlanStatus("Denied");
	  p11.setDenailReason("Already employed");
    
	  CitizenPlan p12 = new CitizenPlan();
	  p12.setCitizenName("Swetha");
	  p12.setGender("Female");
	  p12.setPhoneNo(9444333222L);
	  p12.setEmail("swetha@gmail.com");
	  p12.setPlanName("Employment");
	  p12.setPlanStatus("Terminated");
	  p12.setStartDate(LocalDate.now().minusMonths(4));
	  p12.setEndDate(LocalDate.now().plusMonths(6));
	  p12.setTerminatedDate(LocalDate.now());
	  p12.setTerminationReason("Dropped out of training");
	  
	  CitizenPlan p13 = new CitizenPlan();
	  p13.setCitizenName("Anil Kumar");
	  p13.setGender("Male");
	  p13.setPhoneNo(9000111222L);
	  p13.setEmail("anil@gmail.com");
	  p13.setPlanName("Medical");
	  p13.setPlanStatus("Approved");
	  p13.setStartDate(LocalDate.now());
	  p13.setEndDate(LocalDate.now().plusMonths(12));
	  p13.setBenifitAmount(85000.00);

	  CitizenPlan p14 = new CitizenPlan();
	  p14.setCitizenName("Meghana");
	  p14.setGender("Female");
	  p14.setPhoneNo(8888777766L);
	  p14.setEmail("meghana@gmail.com");
	  p14.setPlanName("Medical");
	  p14.setPlanStatus("Denied");
	  p14.setDenailReason("Medical condition not covered");

	  CitizenPlan p15 = new CitizenPlan();
	  p15.setCitizenName("Srinivas");
	  p15.setGender("Male");
	  p15.setPhoneNo(9191919191L);
	  p15.setEmail("srinivas@gmail.com");
	  p15.setPlanName("Medical");
	  p15.setPlanStatus("Terminated");
	  p15.setStartDate(LocalDate.now().minusMonths(6));
	  p15.setEndDate(LocalDate.now().plusMonths(4));
	  p15.setTerminatedDate(LocalDate.now());
	  p15.setTerminationReason("Failure to attend check-ups");

	  CitizenPlan p16 = new CitizenPlan();
	  p16.setCitizenName("Navya");
	  p16.setGender("Female");
	  p16.setPhoneNo(9000776655L);
	  p16.setEmail("navya@gmail.com");
	  p16.setPlanName("Medical");
	  p16.setPlanStatus("Approved");
	  p16.setStartDate(LocalDate.now().minusMonths(1));
	  p16.setEndDate(LocalDate.now().plusMonths(11));
	  p16.setBenifitAmount(92000.00);

	  CitizenPlan p17 = new CitizenPlan();
	  p17.setCitizenName("Rajesh");
	  p17.setGender("Male");
	  p17.setPhoneNo(9333444555L);
	  p17.setEmail("rajesh@gmail.com");
	  p17.setPlanName("Medical");
	  p17.setPlanStatus("Denied");
	  p17.setDenailReason("Incomplete medical documents");

	  CitizenPlan p18 = new CitizenPlan();
	  p18.setCitizenName("Keerthi");
	  p18.setGender("Female");
	  p18.setPhoneNo(9555999111L);
	  p18.setEmail("keerthi@gmail.com");
	  p18.setPlanName("Medical");
	  p18.setPlanStatus("Terminated");
	  p18.setStartDate(LocalDate.now().minusMonths(3));
	  p18.setEndDate(LocalDate.now().plusMonths(7));
	  p18.setTerminatedDate(LocalDate.now());
	  p18.setTerminationReason("Violation of treatment protocol");

	  // EMPLOYMENT Plans
	  CitizenPlan p19 = new CitizenPlan();
	  p19.setCitizenName("Priyanka");
	  p19.setGender("Female");
	  p19.setPhoneNo(9666443322L);
	  p19.setEmail("priyanka@gmail.com");
	  p19.setPlanName("Employment");
	  p19.setPlanStatus("Approved");
	  p19.setStartDate(LocalDate.now());
	  p19.setEndDate(LocalDate.now().plusMonths(9));
	  p19.setBenifitAmount(96000.00);

	  CitizenPlan p20 = new CitizenPlan();
	  p20.setCitizenName("Arjun");
	  p20.setGender("Male");
	  p20.setPhoneNo(9555333444L);
	  p20.setEmail("arjun@gmail.com");
	  p20.setPlanName("Employment");
	  p20.setPlanStatus("Denied");
	  p20.setDenailReason("Already employed");

	  CitizenPlan p21 = new CitizenPlan();
	  p21.setCitizenName("Swetha");
	  p21.setGender("Female");
	  p21.setPhoneNo(9444333222L);
	  p21.setEmail("swetha@gmail.com");
	  p21.setPlanName("Employment");
	  p21.setPlanStatus("Terminated");
	  p21.setStartDate(LocalDate.now().minusMonths(4));
	  p21.setEndDate(LocalDate.now().plusMonths(6));
	  p21.setTerminatedDate(LocalDate.now());
	  p21.setTerminationReason("Dropped out of training");

	        List<CitizenPlan> List = Arrays.asList(c1,c2,c3,c4,c5,c6,c7,c8,c9,c10,c11,c12,p1,
    		   p2,p3,p4,p5,p6,p7,p8,p9,p10,p11,p12
    		   );
       
      repo.saveAll(List);
	  
	}

}

