package com.nt.SerachRequest;

import java.time.LocalDate;

import org.springframework.stereotype.Component;

import lombok.Data;

@Component
@Data
public class SearchRequest 
{

	private String planName;
	private String planStatus;
	private String Gender;
	private LocalDate startDate;
	private LocalDate EndDate;
	
	
	
}
