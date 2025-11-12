<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ page import="cn.edu.xaut.bean.User"%>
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
				<h2>注册成功</h2>
				<jsp:useBean id="user" class="cn.edu.xaut.bean.User" scope="request"/>
				<%
					System.out.println(user);
				%>

				<table class="formtable">
					<tr>
						<td align="right">账号：</td>
						<td><jsp:getProperty property="username" name="user"/></td>
					</tr>
					<tr>
						<td align="right">密码：</td>
						<td><jsp:getProperty property="password" name="user"/></td>
					</tr>
					<tr>
						<td align="right">姓名：</td>
						<td><jsp:getProperty property="realname" name="user"/></td>
					</tr>
					<tr>
						<td align="right">手机号码:：</td>
						<td><jsp:getProperty property="tel" name="user"/></td>
					</tr>
					<tr>
						<td align="right">邮箱:：</td>
						<td><jsp:getProperty property="email" name="user"/></td>
					</tr>
					<tr>
						<td align="right">所在学院：</td>
						<td><jsp:getProperty property="college" name="user"/></td>
					</tr>
				</table>
			</div>
		</div>
		<div id="footer">
			<div id="footbg">ruangonghuan@126.com</div>
		</div>
	</div>
</body>
</html>