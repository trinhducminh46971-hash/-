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

@WebServlet("/registerProcess")
public class RegisterProcessServlet extends HttpServlet {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public RegisterProcessServlet() {
		super();
		// TODO Auto-generated constructor stub
	}

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		// TODO Auto-generated method stub
		// 设置request �?response 的编码格�?
		req.setCharacterEncoding("utf-8");
		resp.setContentType("text/html;charset=utf-8");
 
		// 获取各项参数	
     User user=new User();
     user.setUsername(req.getParameter("username"));
     user.setPassword(req.getParameter("password"));
     user.setRealname(req.getParameter("realname"));
     user.setTel(req.getParameter("tel"));
     user.setEmail(req.getParameter("email"));
     user.setCollege(req.getParameter("college"));
     req.setAttribute("user", user);
		try { Connection conn=DBUtil.getConnection();
      Connection con = DBUtil.getConnection();
		
		//建立查询
		String sql = "INSERT INTO user (usename,password,realname,tel,email,college,registertime) VALUES (?,?,?,?,?,?,?);";
		PreparedStatement ps = con.prepareStatement(sql);
		ps.setString(1, user.getUsername());
		ps.setString(2, user.getPassword());
		ps.setString(3,user.getRealname());
		ps.setString(4,user.getTel());
		ps.setString(5,user.getEmail());
		ps.setString(6,user.getCollege());
		
		Timestamp registertime = new Timestamp(new Date().getTime());
		ps.setTimestamp(7, registertime);
		
		// 执行查询
		int cnt= ps.executeUpdate();
		System.out.println(cnt); 
		if(cnt>0) {RequestDispatcher  rd=req.getRequestDispatcher("registerResult.jsp");
		rd.forward(req, resp);}
		//关闭连接
		ps.close();
		DBUtil.close();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (ServletException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(req, resp);
	}

}

