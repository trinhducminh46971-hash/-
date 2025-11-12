function ck(){
    var na =form3.checkbyusername;
    var nainfo = document.getElementById("KK");
    if(na.value  == ""){
        // alert("请输入用户名");
        nainfo.innerHTML = "输入要查询的用户名";
        nainfo.style.display = "block";
        na.focus();
        return false;
    } else {
        nainfo.style.display = "none";
        return true;
    }
}