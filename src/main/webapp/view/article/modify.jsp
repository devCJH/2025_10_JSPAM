<%@page import="com.koreaIT.servletAM.dto.Article"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    
<%
	Article article = (Article) request.getAttribute("article");
%>

<%@ include file="/view/common/header.jsp" %>
	
<form action="/usr/article/doModify">
	<input type="hidden" name="id" value="<%= article.getId() %>" />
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
			<td><input type="text" name="title" value="<%= article.getTitle() %>" /></td>
		</tr>
		<tr>
			<th>내용</th>
			<td><textarea name="content"><%= article.getContent() %></textarea></td>
		</tr>
		<tr>
			<td colspan="2"><button>수정</button></td>
		</tr>
	</table>
</form>

<div>
	<button onclick="history.back();">뒤로가기</button>
</div>

<%@ include file="/view/common/footer.jsp" %>
