package com.koreaIT.servletAM;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

import com.koreaIT.servletAM.dto.Article;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/usr/article/detail")
public class DetailServlet extends HttpServlet {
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
			
			String sql = "SELECT *";
			sql += " FROM article";
			sql += " WHERE id = " + id;
			
			ResultSet rs = stmt.executeQuery(sql);
			
			Article article = null;
			
			while (rs.next()) {
				String regDate = rs.getString("regDate");
				String updateDate = rs.getString("updateDate");
				String title = rs.getString("title");
				String content = rs.getString("content");
				
				article = new Article(id, regDate, updateDate, title, content);
			}
			
			request.setAttribute("article", article);
			
			stmt.close();
			con.close();
		} catch (Exception e) {
			e.printStackTrace();
		}

		request.getRequestDispatcher("/view/article/detail.jsp").forward(request, response);
	}
}
