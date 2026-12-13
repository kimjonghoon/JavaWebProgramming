<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<!DOCTYPE html>
<html lang="<spring:message code="lang"/>">
<spring:message code="lang" var="lang"/>
<head>
<meta charset="UTF-8" />
<title>Title</title>
<meta name="Keywords" content="Keywords"/>
<meta name="Description" content="Description"/>
<meta id="app-meta" data-context-path="${pageContext.request.contextPath}"/>
<%@ include file="../inc/common-meta-links-scripts.jsp"%>
<script src="<c:url value="/resources/js/commons.js"/>"></script>
<link rel="stylesheet" href="<c:url value="/resources/css/prettify.css"/>" type="text/css"/>
<script src="<c:url value="/resources/js/prettify.js"/>"></script>
<script>
const contextPath = document.getElementById('app-meta').dataset.contextPath;
$(document).ready(function() {
	let slug = "${slug}";
	if (slug) {
		if ("${lang}" === "en") slug = slug + "_en";
		const filename = slug + ".html";
    		// $.get() 메서드를 사용해 html 파일을 가져옵니다.
		$.get(`\${contextPath}/resources/docs/\${filename}`)
			.done(function(htmlData) {
				// 성공 시 #content-area에 HTML 삽입
				$('#content-area').html(htmlData);
				//구글 코드 프리티파이(prettyPrint) 함수 호출
				if (typeof PR !== 'undefined' && PR.prettyPrint) {
					PR.prettyPrint();
				}
				$('pre.prettyprint').html(function() {
					return this.innerHTML.replace(/\t/g, '&nbsp;&nbsp;')
				});
				$('pre.prettyprint').dblclick(function() {
					selectRange(this);
				});
				//title
				const title = $(htmlData).find('h1').first().text();
				$(document).attr('title', title);
				//Keywords meta tag content value
				const keywordsArr = $(htmlData).find('em').map(function() {
					return $(this).text();
				}).get();
				if (keywordsArr) {
					const keywords = keywordsArr.join(',');
					$('meta[name="Keywords"]').attr('content',keywords);
				}
				const description = $(htmlData).find('#description').text();
				$('meta[name="Description"]').attr('content',description);
				//last modified formatted date
				const lang = document.documentElement.lang;
				const locale = (lang == "ko") ? 'ko-KR' : 'en-US';
				formatTargetDate('#last-modified',locale,'medium');				
			})
			.fail(function() {
				// 실패 시 에러 메시지 출력
				$('#content-area').html('<p style="color:red;">글을 불러오는데 실패했습니다.</p>');
			});
	} else {
		$('#content-area').html('<p>잘못된 접근입니다.</p>');
	}
});
</script>
<style>
#sidebar  {
    display: none;
}
#content  {
    margin-left: 0;
}
#content-area em {
	font-style: normal;
}
</style>
</head>
<body>
<div id="wrap">
	
	<div id="header">
		<%@ include file="../inc/header.jsp" %>
	</div>
	
	<div id="main-menu" lang="en">
		<%@ include file="../inc/main-menu.jsp" %>
	</div>
	
	<div id="container">
		<div id="content">

<div id="content-area"></div>

		</div>
	</div>

	<div id="sidebar" lang="en">
		
	</div>

	<div id="extra">
		<%@ include file="../inc/extra.jsp" %>
	</div>
	
	<div id="footer">
		<%@ include file="../inc/footer.jsp" %>
	</div>
	
</div>
</body>
</html>
