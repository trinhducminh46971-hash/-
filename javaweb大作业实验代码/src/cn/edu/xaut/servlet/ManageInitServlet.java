package cn.edu.xaut.servlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.sql.PreparedStatement;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import cn.edu.xaut.bean.Student;

import cn.edu.xaut.util.DBUtil;
import net.sf.json.JSONArray;
import java.util.*;
import cn.edu.xaut.bean.*;
/**
 * Servlet implementation class ManageInit
 */
@WebServlet("/manageInit")
public class ManageInitServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public ManageInitServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		response.setContentType("text/html; charset=UTF-8");
		request.setCharacterEncoding("UTF-8");
		
		//执行业务
		try {
			Connection con=DBUtil.getConnection();
			String sql="select * from user";
			PreparedStatement ps=con.prepareStatement(sql);
			ResultSet rs=ps.executeQuery();
			List<Student> stuList = new ArrayList<Student>(); 
			while(rs.next())
			{Student stu=new Student();
			stu.setId(rs.getInt("id"));
			stu.setUsername(rs.getString("usename"));
			stu.setPassword(rs.getString("password"));
			stu.setRealname(rs.getString("realname"));
			stu.setTel(rs.getString("tel"));
			stu.setEmail(rs.getString("email"));
			stu.setCollege(rs.getString("college"));
			//stu.setRegistertime(rs.getTimestamp("registertime"));
			stuList.add(stu);}
			rs.close();
			ps.close();
			DBUtil.close();
			//将JavaBean对象转换成json
			JSONArray stuListJson = JSONArray.fromObject(stuList);
			request.setAttribute("res", stuListJson);
			System.out.println(stuListJson.toString());
			PrintWriter out = response.getWriter();
			out.println(stuListJson);//将数据传送到前端
			
		}catch (SQLException e) {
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
