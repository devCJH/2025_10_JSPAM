<%@page import="com.koreaIT.servletAM.dto.Article"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    
<%
	Article article = (Article) request.getAttribute("article");
%>

<%@ include file="/view/common/header.jsp" %>
	
<table border="1">
	<tr>
		<th>번호</th>
		<td><%= article.getId() %></td>
	</tr>
	<tr>
		<th>작성일</th>
		<td><%= article.getRegDate() %></td>
	</tr>
	<tr>
		<th>수정일</th>
		<td><%= article.getUpdateDate() %></td>
	</tr>
	<tr>
		<th>제목</th>
		<td><%= article.getTitle() %></td>
	</tr>
	<tr>
		<th>내용</th>
		<td><%= article.getContent() %></td>
	</tr>
</table>

<div>
	<a href="/usr/article/modify?id=<%= article.getId() %>">수정</a>
	<a href="/usr/article/doDelete?id=<%= article.getId() %>" onclick="if(confirm('정말 삭제하시겠습니까?') == false) return false;">삭제</a>
	<button onclick="history.back();">뒤로가기</button>
</div>

<%@ include file="/view/common/footer.jsp" %>
