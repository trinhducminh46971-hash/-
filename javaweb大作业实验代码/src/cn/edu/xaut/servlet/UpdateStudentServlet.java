package cn.edu.xaut.servlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.sql.PreparedStatement;
import cn.edu.xaut.bean.Student;
import cn.edu.xaut.util.DBUtil;
import java.io.*;
@WebServlet("/updateProcess")
public class UpdateStudentServlet extends HttpServlet{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	
	public UpdateStudentServlet() {
		super();
		// TODO Auto-generated constructor stub
	}


	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		//鐠佸墽鐤唕equest 閸滐拷 response 閻ㄥ嫮绱惍浣圭壐瀵拷
		req.setCharacterEncoding("utf-8");
		resp.setContentType("text/html;charset=utf-8");
				
		//绾喛顓�
		
		Student student = new Student();
		student.setId(Integer.parseInt(req.getParameter("id")));
		student.setUsername(req.getParameter("username"));
		student.setPassword(req.getParameter("password"));
		student.setRealname(req.getParameter("realname"));
		student.setEmail(req.getParameter("email"));
		student.setTel(req.getParameter("tel"));
		student.setCollege(req.getParameter("college"));
		
		try {
		Connection con=DBUtil.getConnection();
		String sql ="update user set usename=?,password=?,realname=?,email=?,tel=?,college=? where id = ?";
		PreparedStatement ps=con.prepareStatement(sql);
		ps.setString(1, student.getUsername());
		ps.setString(2, student.getPassword());
		ps.setString(3, student.getRealname());
		ps.setString(4, student.getEmail());
		ps.setString(5, student.getTel());
		ps.setString(6, student.getCollege());
		ps.setInt(7, student.getId());
		ps.executeUpdate();
		ps.close();
		DBUtil.close();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		resp.sendRedirect("manage.jsp");
	}
	
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(req, resp);
	}
	
}
