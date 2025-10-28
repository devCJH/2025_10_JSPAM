<%@page import="com.koreaIT.servletAM.dto.Article"%>
<%@page import="java.util.List"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    
<%
	List<Article> articles = (List<Article>) request.getAttribute("articles");
%>

<%@ include file="/view/common/header.jsp" %>

<table border="1">
	<tr>
		<th>번호</th>
		<th>제목</th>
		<th>작성일</th>
	</tr>
	<% for (Article article : articles) { %>
		<tr>
			<td><%= article.getId() %></td>
			<td><a href="/usr/article/detail?id=<%= article.getId() %>"><%= article.getTitle() %></a></td>
			<td><%= article.getRegDate() %></td>
		</tr>
	<% } %>
</table>

<div>
	<button onclick="history.back();">뒤로가기</button>
</div>

<%@ include file="/view/common/footer.jsp" %>