package cn.edu.xaut.servlet;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import cn.edu.xaut.bean.User;

import cn.edu.xaut.util.DBUtil;
import cn.edu.xaut.bean.*;
import java.util.*;
/**
 * Servlet implementation class LoginProcessServlet
 */
@WebServlet("/loginProcess")
public class LoginProcessServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public LoginProcessServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		//设置request 和 response 的编码格式
		request.setCharacterEncoding("utf-8");
		response.setContentType("text/html;charset=utf-8");
		
		//确认用户名和密码
		String username = request.getParameter("username");
		String password = request.getParameter("password");
		
		//执行业务
		
		
		try {
			
			Connection con=DBUtil.getConnection();
			String sql="select usename,password,realname,tel,email,college from user where usename = ? and password = ?";
			PreparedStatement ps=con.prepareStatement(sql);
			ps.setString(1, username);  ps.setString(2, password);
			ResultSet rs=ps.executeQuery();
			List<User> stulist =new ArrayList<User>();
			while (rs.next())
			{User user=new User();
			user.setUsername(rs.getString("usename"));
			user.setPassword(rs.getString("password"));
			user.setRealname(rs.getString("realname"));
			user.setTel(rs.getString("tel"));
			user.setEmail(rs.getString("email"));
			user.setCollege(rs.getString("college"));
			stulist.add(user);}
		if(stulist.isEmpty()) response.sendRedirect("login.jsp");	
		else {request.getRequestDispatcher("manage.jsp").forward(request, response);
		stulist.clear();}	
			rs.close();
			ps.close();
			DBUtil.close();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}