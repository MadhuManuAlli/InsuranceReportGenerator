package com.nt.ExceptionHandler;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;


@ControllerAdvice
@Controller
public class ExceptionHandling 
{
    
	@ExceptionHandler(value=Exception.class)
	public String ExceotionHandling(Model model)
	{
		model.addAttribute("errMsg","Some Problem got Occured.. Please try after Some Time!!");
		return "errMsg";
	}
}
