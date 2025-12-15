package com.restaurant.service;



import com.restaurant.entity.dto.RegisterDTO;
import com.restaurant.entity.po.UserInfo;
import org.springframework.web.multipart.MultipartFile;


public interface UserInfoService{

	UserInfo login(String username,String password);

	Void register(RegisterDTO registerDTO);

	Void resetPwd(String username, String oldPassword, String newPassword);

	String uploadAvatar(MultipartFile file);
}