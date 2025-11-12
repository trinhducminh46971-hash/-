<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>学生信息管理页面</title>
<link rel="stylesheet" href="css/style.css">
<link rel="stylesheet" href="css/manage.css">
<script type="text/javascript" src="script/jQuery3.6.0.js"></script>
<script type="text/javascript"   src="script/ck.js"></script>
<script type="text/javascript">

	$(function(){
		$.ajax({
			type:"GET",
			url:"manageInit",
			data:null,
			dataType:"json",
			success:function(stuListJson){
				$.each(stuListJson,function(index,student){
					var idTd = $("<td></td>").append(student.id);
					var usernameTd = $("<td></td>").append(student.username);
					var passwordTd = $("<td></td>").append(student.password);
					var realnameTd = $("<td></td>").append(student.realname);
					var telTd = $("<td></td>").append(student.tel);
					var typeTd = $("<td></td>").append("学生");
					var emailTd = $("<td></td>").append(student.email);
					var collegeTd = $("<td></td>").append(student.college);
					var btn1 = $("<a></a>").append("修改").attr("href","updateStudent.jsp?id="+student.id+"&username="+student.username
							+"&password="+student.password+"&realname="+student.realname+"&tel="+student.tel+"&email="+student.email+"&college="+student.college);
					var btn2 = $("<a></a>").append("删除").attr("href","deleteStudent?id="+student.id).attr("onclick","if(confirm('是否删除该用户')==true){return true;} else{return false;}"); // <a href="deleteStudent">删除</a>
					var btnTd = $("<td></td>").append(btn1).append(btn2);
					var tr = $("<tr></tr>").append(usernameTd)
											.append(realnameTd)
											.append(typeTd)
											.append(telTd)
											.append(emailTd)
											.append(collegeTd)
											.append(btnTd);
					$("table tbody").append(tr);
				})
			}
		});
	});

</script>

</head>
<body>

<%
/*
	String username = request.getParameter("username");
	String password = request.getParameter("password");
	boolean isLoginSuccess = false;
	
	Cookie[] cookies = request.getCookies();
	for(Cookie cookie : cookies) {
		if("loginSuccess".equals(cookie.getName())){
			isLoginSuccess = true;
			break;
		}
	}
	if(!isLoginSuccess){
		if(!"zhangsan".equals(username) || !"111".equals(password)){
			//response.sendRedirect("login.jsp");
			out.print("<script>alert('请输入正确的用户名和密码'); window.location='login.jsp'</script>");
		} else {
			Cookie cookie = new Cookie("loginSuccess", username);
			cookie.setMaxAge(60*60*24*30);
			response.addCookie(cookie);
		}
	}
	*/
	
	
	/*
	if(session.getAttribute("loginSuccess") == null) {
		String username = request.getParameter("username");
		String password = request.getParameter("password");
		if("zhangsan".equals(username) && "111".equals(password)){
			session.setAttribute("loginSuccess", username);
		} else {
			//out.print("<script>alert('请输入正确的用户名和密码'); window.location='login.jsp'</script>");
			response.sendRedirect("login.jsp");
		}
	}
	*/
	
	
	
	
%>
	<div id="wrap">
		<div id="header">
			<div id="top">
				<div id="righttop">2021/09/08</div>
				<div id="lefttop">
					<h1>
						<a href="#">main</a>
					</h1>
				</div>
			</div>

			<div id="content">
				<h2>学生信息管理</h2>

				<form action="findStudent"   name="form3" >
					<input type="text" name="checkbyusername"> <span id="KK" class="info"></span><input type="submit" value="查找"  id="chazhao"  onclick= "return ck();"  >
					<span align="left" ><a href="login.jsp">切换用户</a></span>
					</form>
					

					<table class="formtable">
						<thead>
							<tr>
								<th>学号</th>
								<th>姓名</th>
								<th>用户类型</th>
								<th>手机号</th>
								<th>邮箱</th>
								<th>所在学院</th>
								<th>操作</th>
							</tr>
						</thead>
						<tbody>
						</tbody>
						
						
				<!--  	<tr>
							<td>1</td>
							<td>张飞</td>
							<td>学生</td>
							<td>13992795438</td>
							<td>zhangfei@xaut.edu.cn</td>
							<td>计算机学院</td>
							<td><a href="#">查看</a> <a href="#">修改</a> <a href="#">删除</a>
							</td>
						</tr>
						<tr>
							<td>2</td>
							<td>赵云</td>
							<td>学生</td>
							<td>13892749231</td>
							<td>zhaoyun@xaut.edu.cn</td>
							<td>自动化学院</td>
							<td><a href="#">查看</a> <a href="#">修改</a> <a href="#">删除</a>
							</td>
						</tr>
						<tr>
							<td>3</td>
							<td>关羽</td>
							<td>学生</td>
							<td>15760936656</td>
							<td>guanyu@xaut.edu.cn</td>
							<td>水利学院</td>
							<td><a href="#">查看</a> <a href="#">修改</a> <a href="#">删除</a>
							</td>
						</tr>
						<tr>
							<td>4</td>
							<td>刘备</td>
							<td>学生</td>
							<td>13259775722</td>
							<td>liubei@xaut.edu.cn</td>
							<td>自动化学院</td>
							<td><a href="#">查看</a> <a href="#">修改</a> <a href="#">删除</a>
							</td>
						</tr> -->
					</table>
				
			</div>
		</div>
		<div id="footer">
			<div id="footbg">ruangonghuan@126.com</div>
		</div>
	</div>
</body>
</html>