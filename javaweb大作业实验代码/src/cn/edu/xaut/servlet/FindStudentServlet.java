package cn.edu.xaut.servlet;

import java.sql.*;
import java.io.*;
import java.util.*;
import java.util.Date;
import java.sql.*;
import cn.edu.xaut.*;
import cn.edu.xaut.util.*;
import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.*;
import cn.edu.xaut.bean.*;
@WebServlet("/findStudent")
public class FindStudentServlet extends HttpServlet{
	private static final long serialVersionUID = 1L;
	public FindStudentServlet() {
        super();
       
    }
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		
		//设置编码格 
				request.setCharacterEncoding("utf-8");
				response.setContentType("textml;charset=utf-8");
				String username = request.getParameter("checkbyusername");
				try {
					//连接数据� 
					Connection con=DBUtil.getConnection();
					String sql="select * from user where usename = ?";
					PreparedStatement ps=con.prepareStatement(sql);
					ps.setString(1, username);
					Student stu=new Student();
					ResultSet rs=ps.executeQuery();
					while(rs.next())
					{
					stu.setId(rs.getInt("id"));
					stu.setUsername(rs.getString("usename"));
					stu.setPassword(rs.getString("password"));
					stu.setRealname(rs.getString("realname"));
					stu.setTel(rs.getString("tel"));
					stu.setEmail(rs.getString("email"));
					stu.setCollege(rs.getString("college"));
					//stu.setRegistertime(rs.getTimestamp("registertime"));
					}
					rs.close();
					ps.close();
					DBUtil.close();
					request.setAttribute("stu", stu);
				  request.getRequestDispatcher("checkResult.jsp").forward(request, response);
					
					}catch (SQLException e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
	}
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}
}
