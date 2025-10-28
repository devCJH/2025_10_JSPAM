<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    
<%@ include file="/view/common/header.jsp" %>

<form action="/usr/article/doWrite">
	<table border="1">
		<tr>
			<th>제목</th>
			<td><input type="text" name="title" placeholder="제목을 입력하세요"/></td>
		</tr>
		<tr>
			<th>내용</th>
			<td><textarea name="content" placeholder="내용을 입력하세요"></textarea></td>
		</tr>
		<tr>
			<td colspan="2">
				<button>작성</button>
			</td>
		</tr>
	</table>
</form>

<div>
	<button onclick="history.back();">뒤로가기</button>
</div>

<%@ include file="/view/common/footer.jsp" %>
