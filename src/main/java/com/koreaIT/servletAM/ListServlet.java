package com.koreaIT.servletAM;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.koreaIT.servletAM.dto.Article;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/usr/article/list")
public class ListServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3307/JSP_AM", "root", "");
			
			Statement stmt = con.createStatement();
			
			String sql = "SELECT *";
			sql += " FROM article";
			sql += " ORDER BY id DESC";
			
			ResultSet rs = stmt.executeQuery(sql);
			
			List<Article> articles = new ArrayList<>();
			
			while (rs.next()) {
				int id = rs.getInt("id");
				String regDate = rs.getString("regDate");
				String updateDate = rs.getString("updateDate");
				String title = rs.getString("title");
				String content = rs.getString("content");
				
				articles.add(new Article(id, regDate, updateDate, title, content));
			}
			
			request.setAttribute("articles", articles);
			
			stmt.close();
			con.close();
		} catch (Exception e) {
			e.printStackTrace();
		}

		request.getRequestDispatcher("/view/article/list.jsp").forward(request, response);
	}
}
