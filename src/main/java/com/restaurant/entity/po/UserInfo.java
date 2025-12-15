package com.restaurant.entity.po;

import java.io.Serializable;


public class UserInfo implements Serializable {
	/**
 	 * 
 	 */
	private String userId;

	/**
 	 * 
 	 */
	private String username;

	/**
 	 * 
 	 */
	private String password;

	/**
 	 * 
 	 */
	private String email;

	/**
 	 * 
 	 */
	private String avatar;

	/**
 	 * 
 	 */
	private Integer role;


	public void setUserId(String userId) {
		this.userId = userId;
	}

	public String getUserId() {
		return userId;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getUsername() {
		return username;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public String getPassword() {
		return password;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getEmail() {
		return email;
	}

	public void setAvatar(String avatar) {
		this.avatar = avatar;
	}

	public String getAvatar() {
		return avatar;
	}

	public void setRole(Integer role) {
		this.role = role;
	}

	public Integer getRole() {
		return role;
	}
	@Override
	public String toString() {
		return ":" + (userId == null ? "空" : userId) + "," + 
				":" + (username == null ? "空" : username) + "," + 
				":" + (password == null ? "空" : password) + "," + 
				":" + (email == null ? "空" : email) + "," + 
				":" + (avatar == null ? "空" : avatar) + "," + 
				":" + (role == null ? "空" : role);
		}
}