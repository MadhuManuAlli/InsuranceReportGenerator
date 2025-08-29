
package com.nt.Util;

import java.io.File;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Component;
import jakarta.mail.internet.MimeMessage;

@Component
public class EmailMsg 
{
    @Autowired
	private JavaMailSender mailsender;
	
	public void EmailGeneration(String subject, String Body, String to , File f) throws Exception
	{
		MimeMessage mimeMsg = mailsender.createMimeMessage();
		MimeMessageHelper helper= new MimeMessageHelper(mimeMsg,true);
		
		helper.setSubject(subject);
		helper.setText(Body,true);
		helper.setTo(to);
		helper.addAttachment("plans-info", f);
		
		mailsender.send(mimeMsg);
		f.delete();
		
	}
	
	
}
