package net.java_school.controller;

import java.util.Locale;

import org.springframework.context.MessageSource;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Controller
public class HomeController {
	
	private final MessageSource messageSource;
	   
	public HomeController(MessageSource messageSource) {
		this.messageSource = messageSource;
	}

	@GetMapping("/")
	public String index() {
		return "index";
	}
/*
	@RequestMapping("/403")
	public String accessDenied(HttpServletResponse response, Model model, Locale locale) {
		String message = messageSource.getMessage("error.403", null, "Access Denied.", locale);
		model.addAttribute("statusCode", response.getStatus()); 
		model.addAttribute("message", message);
		return "error";
	}

	@RequestMapping("/404")
	public String notFound(HttpServletResponse response, Model model, Locale locale) {
		String message = messageSource.getMessage("error.404", null, "Page Not Found.", locale);
		model.addAttribute("statusCode", response.getStatus()); 
		model.addAttribute("message", message);
		return "error";
	}

	@RequestMapping("/500")
	public String internalServerError(HttpServletResponse response, Model model) {
		model.addAttribute("statusCode", response.getStatus()); 
		model.addAttribute("message", "Internal Server Error.");
		return "error";
	}
*/	
	@RequestMapping("/error")
	public String handleThrowable(HttpServletRequest request, HttpServletResponse response, Model model, Locale locale) {
		// 서블릿 컨테이너가 담아준 상태 코드 꺼내기 (없으면 기본 500)
		Object statusObj = request.getAttribute(RequestDispatcher.ERROR_STATUS_CODE);
		int statusCode;
		if (statusObj instanceof Integer code) {
		    // 1. web.xml 에러 페이지 포워딩으로 들어온 경우 (404, 500 등)
		    statusCode = code;
		} else if (response.getStatus() != HttpServletResponse.SC_OK) {
		    // 2. Spring Security accessDeniedPage("/error") 등 직접 포워딩으로 들어온 경우 (403)
		    statusCode = response.getStatus();
		} else {
		    // 3. 그 외 직접 /error URL로 접근했거나 상태 코드가 200인 경우
		    statusCode = 500;
		}
		// 메시지 세팅
		String message = null;
		if (statusCode == 403) {
			message = messageSource.getMessage("error.403", null, "Access Denied.", locale);
		} else if (statusCode == 404) {
			message = messageSource.getMessage("error.404", null, "Page Not Found.", locale);
		} else {
			// 실제 발생한 예외(Throwable) 객체 꺼내기 (로그 기록이나 디버깅용)
			Throwable throwable = (Throwable) request.getAttribute(RequestDispatcher.ERROR_EXCEPTION);
			message = (throwable != null) ? throwable.getMessage() : "";
		}
		model.addAttribute("statusCode", statusCode);
		model.addAttribute("message", message);
		
		return "error";
	}

}
