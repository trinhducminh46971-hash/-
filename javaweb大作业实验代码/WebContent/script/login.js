function check(){
    var username = form1.username;
    var password = form1.password;
    var imagecode = form1.imagecode;
    var usernameinfo = document.getElementById("usernameinfo");
    var passwordinfo = document.getElementById("passwordinfo");
    var imagecodeinfo = document.getElementById("imagecodeinfo");
    if(username.value  == ""){
        // alert("请输入用户名");
        usernameinfo.innerHTML = "请输入用户名";
        usernameinfo.style.display = "block";
        username.focus();
        return false;
    } else {
        usernameinfo.style.display = "none";
    }

    if(password.value  == ""){
        // alert("请输入密码");
        passwordinfo.innerHTML = "请输入密码";
        passwordinfo.style.display = "block";
        password.focus();
        return false;
    } else {
        passwordinfo.style.display = "none";
    }

    if(imagecode.value  == ""){
        // alert("请输入验证码");
        imagecodeinfo.innerHTML = "请输入验证码";
        imagecodeinfo.style.display = "block";
        imagecode.focus();
        return false;
    } else {
        imagecodeinfo.style.display = "none";
    }
    if(imagecode.value  != "uwv6"){
        // alert("验证码输入不正确");
        imagecodeinfo.innerHTML = "验证码输入不正确";
        imagecodeinfo.style.display = "block";
        imagecode.focus();
        return false;
    } else {
        imagecodeinfo.style.display = "none";
    }
    return true;
}

window.onload = function(){
    var d= new Date();
    var year = d.getFullYear();
    var month = d.getMonth();
    var date = d.getDate();
    var currentdate = document.getElementById("currentdate");
    currentdate.innerHTML = year+"/"+ (month+1) +"/"+date;
}