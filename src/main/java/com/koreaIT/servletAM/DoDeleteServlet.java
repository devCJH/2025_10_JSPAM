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

@WebServlet("/usr/article/doDelete")
public class DoDeleteServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		int id = -1;
		
		if (request.getParameter("id") != null && !request.getParameter("id").equals("")) {
			id = Integer.parseInt(request.getParameter("id"));
		}

		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3307/JSP_AM", "root", "");

			Statement stmt = con.createStatement();

			String sql = "DELETE FROM article";
			sql += " WHERE id = " + id;

			stmt.executeUpdate(sql);

			stmt.close();
			con.close();
		} catch (Exception e) {
			e.printStackTrace();
		}

		response.setContentType("text/html; charset=UTF-8;");
		response.getWriter().append("<script>alert('게시물 삭제가 완료되었습니다'); location.replace('/usr/article/list');</script>");
	}
}
