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

	@RequestMapping("/403")
	public String accessDenied(HttpServletResponse response, Model model, Locale locale) {
		String message = messageSource.getMessage("error.403", null, "Access Denied.", locale);
		model.addAttribute("status", response.getStatus()); 
		model.addAttribute("message", message);
		return "error";
	}

	@RequestMapping("/404")
	public String notFound(HttpServletResponse response, Model model, Locale locale) {
		String message = messageSource.getMessage("error.404", null, "Page Not Found.", locale);
		model.addAttribute("status", response.getStatus()); 
		model.addAttribute("message", message);
		return "error";
	}

	@RequestMapping("/500")
	public String internalServerError(HttpServletResponse response, Model model) {
		model.addAttribute("status", response.getStatus()); 
		model.addAttribute("message", "Internal Server Error.");
		return "error";
	}
	
	@RequestMapping("/error")
	public String handleThrowable(HttpServletRequest request, Model model) {
		// 1. 서블릿 컨테이너가 담아준 상태 코드 꺼내기 (없으면 기본 500)
		Object statusObj = request.getAttribute(RequestDispatcher.ERROR_STATUS_CODE);
		int status = (statusObj != null) ? Integer.parseInt(statusObj.toString()) : 500;
		
		// 2. 실제 발생한 예외(Throwable) 객체 꺼내기 (로그 기록이나 디버깅용)
		Throwable throwable = (Throwable) request.getAttribute(RequestDispatcher.ERROR_EXCEPTION);
		String exceptionMessage = (throwable != null) ? throwable.getMessage() : "";
		
		model.addAttribute("status", status);
		model.addAttribute("message", "An unexpected error occurred.");
		model.addAttribute("exception", exceptionMessage); // 필요 시 화면에 노출 (운영 환경에서는 보안상 숨김 권장)
		
		return "error/errorPage";
	}

}
