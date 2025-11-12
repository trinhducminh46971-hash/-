/**
 * 
 */

function registerCheck() {
	if (form1.username.value == "") { //判断用户名是否为空
		document.getElementById("err").innerHTML = "请输入用户名！";

		return false;
	} else if (form1.password.value == "") { //判断密码是否为空
		// alert("请输入密码！");
		document.getElementById("err").innerHTML = "请输入密码！";
		return false;
	} else if (form1.repassword.value == "") { //确认密码是否为空

		document.getElementById("err").innerHTML = "请确认密码！";
		return false;
	} else if (form1.user.value == "") { //确认姓名是否为空

		document.getElementById("err").innerHTML = "请输入姓名！";
		return false;
	} else if (form1.tel.value == "") { //判断密码电话号码是否为空

		document.getElementById("err").innerHTML = "请输入电话号码！";
		return false;
	} else if (form1.email.value == "") { //判断邮箱是否为空               
		document.getElementById("err").innerHTML = "请输入邮箱！";
		return false;
	} else if (form1.college.value == "") { //判断所在单位是否为空

		document.getElementById("err").innerHTML = "请输入所在单位！";
		return false;
	} else if (form1.imageCode.value == "") { //判断验证码是否为空

		document.getElementById("err").innerHTML = "请输入验证码！";
		return false;
	} else if (!ischina(form1.user.value)) {

		document.getElementById("err").innerHTML = "姓名必须填写中文！";
		return false;
	} else if (!isTelCode(form1.tel.value)) {

		document.getElementById("err").innerHTML = "电话码格式不正确！";
		return false;
	} else {
//		alert("注册成功！");
		document.getElementById("err").innerHTML = "";
		return true;
	}
}
/*校验是否中文名称组成 */
function ischina(str) {
	var reg = /^[\u4E00-\u9FA5]{2,4}$/; /*定义验证表达式*/
	return reg.test(str); /*进行验证*/
}

/*校验电话码格式 */
function isTelCode(str) {
	var reg = /^((0\d{2,3}-\d{7,8})|(1[3584]\d{9}))$/;
	return reg.test(str);
}