<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
	<%@ page import ="cn.edu.xaut.bean.Student" %>>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>注册结果</title>
<link rel="stylesheet" href="css/style.css">
<script src="script/register.js"></script>
</head>
<body>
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
				<h2>查询信息</h2>
				<jsp:useBean id="stu" class="cn.edu.xaut.bean.Student"  scope="request"> </jsp:useBean>
				
				<table class="formtable"> 
				<thead>
					<tr>
						<th>学号</th>
						<th>密码</th>
						<th>姓名</th>
						<th>手机号</th>
						<th>邮箱</th>
						<th>所在学院</th>
					</tr>
				</thead>
				<tbody>
				<td><jsp:getProperty property="username" name="stu"/></td>
				<td><jsp:getProperty property="password" name="stu"/></td>
				<td><jsp:getProperty property="realname" name="stu"/></td>
				<td><jsp:getProperty property="tel" name="stu"/></td>
				<td><jsp:getProperty property="email" name="stu"/></td>
				<td><jsp:getProperty property="college" name="stu"/></td>
				</tbody>
				</table>
			</div>
		</div>
		<div id="footer">
			<div id="footbg">ruangonghuan@126.com</div>
		</div>
	</div>
</body>
</html>