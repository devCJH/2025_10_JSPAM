package com.koreaIT.servletAM;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/usr/article/doModify")
public class DoModifyServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		String title = request.getParameter("title");
		String content = request.getParameter("content");
		int id = Integer.parseInt(request.getParameter("id"));

		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3307/JSP_AM", "root", "");

			Statement stmt = con.createStatement();

			String sql = "UPDATE article";
			sql += " SET updateDate = NOW()";
			sql += ", title = '" + title + "'";
			sql += ", content = '" + content + "'";
			sql += " WHERE id = " + id;

			stmt.executeUpdate(sql);

			stmt.close();
			con.close();
		} catch (Exception e) {
			e.printStackTrace();
		}

		response.setContentType("text/html; charset=UTF-8;");
		response.getWriter().append(String.format(
				"<script>alert('게시물 수정이 완료되었습니다'); location.replace('/usr/article/detail?id=%d');</script>", id));
	}
}
