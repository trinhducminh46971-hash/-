<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>注册页面</title>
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
				<h2>注册</h2>

				<form action="registerProcess" name="form1" method="POST"
					onsubmit="return registerCheck();">
					<table class="formtable">
						<tr>
							<td colspan="2"><span> <i id="err"
									name="err" style="color:red"></i>
							</span></td>
						</tr>
						<tr>
							<td>用户名:</td>
							<td><input type="text" name="username" id="username"
								maxlength="16" minlength="8" /></td>
							<td></td>
						</tr>

						<tr>
							<td>密&nbsp;&nbsp;&nbsp;码:</td>
							<td><input type="password" name="password" id="password"
								maxlength="16" minlength="8" /></td>
						</tr>
						<tr>
							<td>确认密码:</td>
							<td><input type="password" name="repassword" id="repassword"
								maxlength="16" minlength="8" /></td>
						</tr>
						<tr>
							<td>姓名:</td>
							<td><input type="text" name="realname" id="user" /></td>
						</tr>
						<tr>
							<td>手机号码:</td>
							<td><input type="text" name="tel" id="tel" /></td>

						</tr>
						<tr>
						<tr>
							<td>邮箱:</td>
							<td><input type="email" name="email" id="email" /></td>

						</tr>
						<tr>
						<tr>
							<td>所在学院:</td>
							<td><input type="text" name="college" id="college" /></td>

						</tr>
						<tr>
							<td>验证码:</td>
							<td><input type="text" name="imageCode" id="imageCode" /></td>
							<td><img alt="验证码" src="img/timg.jpg" /></td>
						</tr>
						
					</table>
					<input type="submit" class="button"> <input type="reset"
						class="button">
				</form>
			</div>
		</div>
		<div id="footer">
			<div id="footbg">ruangonghuan@126.com</div>
		</div>
	</div>
</body>
</html>