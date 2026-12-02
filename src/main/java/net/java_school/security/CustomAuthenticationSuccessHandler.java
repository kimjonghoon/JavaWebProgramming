package net.java_school.security;

import java.io.IOException;

import org.springframework.security.core.Authentication;
import org.springframework.security.web.authentication.SavedRequestAwareAuthenticationSuccessHandler;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class CustomAuthenticationSuccessHandler extends SavedRequestAwareAuthenticationSuccessHandler {

	@Override
	public void onAuthenticationSuccess(HttpServletRequest request, HttpServletResponse response,
			Authentication authentication) throws ServletException, IOException {
		// 1. 권한이 없어 로그인 페이지로 강제 이동된 경우 (기존 기능 유지)
		if (request.getSession().getAttribute("SPRING_SECURITY_SAVED_REQUEST") != null) {
			super.onAuthenticationSuccess(request, response, authentication);
			return;
		}
		// 2. 로그인이 필요 없는 페이지에서 직접 로그인 버튼을 눌렀을 경우
		String prevPage = (String) request.getSession().getAttribute("prevPage");//prevPage는 컨트롤러에서 셋팅
		request.getSession().removeAttribute("prevPage");//세션에 남은 prevPage는 지워주는 게 안전
		if (prevPage != null) {
			this.getRedirectStrategy().sendRedirect(request, response, prevPage);
		} else {
			super.onAuthenticationSuccess(request, response, authentication);
		}
	}
}
