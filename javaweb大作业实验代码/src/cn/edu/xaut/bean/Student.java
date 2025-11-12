package cn.edu.xaut.bean;

import java.sql.Timestamp;

public class Student {
	private Integer id;
	private String username;
	private String password;
	private String realname;
	private String tel;
	private String email;
	private String college;
	private Timestamp registertime;
	public Integer getId() {
		return id;
	}
	public void setId(Integer id) {
		this.id = id;
	}
	public String getUsername() {
		return username;
	}
	public void setUsername(String username) {
		this.username = username;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	public String getRealname() {
		return realname;
	}
	public void setRealname(String realname) {
		this.realname = realname;
	}
	public String getTel() {
		return tel;
	}
	public void setTel(String tel) {
		this.tel = tel;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getCollege() {
		return college;
	}
	public void setCollege(String college) {
		this.college = college;
	}
	public Timestamp getRegistertime() {
		return registertime;
	}
	public void setRegistertime(Timestamp registertime) {
		this.registertime = registertime;
	}
	public String toString() {
		return "Student [id=" + id + ", username=" + username + ", password=" + password + ", realname=" + realname
				+ ", tel=" + tel + ", email=" + email + ", college=" + college + ", registertime=" + registertime + "]";
	}
	
	
}
