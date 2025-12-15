package com.restaurant.service.impl;


import java.io.File;
import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.UUID;

import com.restaurant.entity.dto.RegisterDTO;
import com.restaurant.exception.BusinessException;
import com.restaurant.mappers.UserInfoMapper;
import com.restaurant.service.UserInfoService;
import com.restaurant.entity.po.UserInfo;
import com.restaurant.utils.IdUtil;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.Resource;

@Service
public class UserServiceImpl implements UserInfoService{

	@Resource
	private UserInfoMapper userInfoMapper;


	@Override
	public UserInfo login(String username, String password) {
		UserInfo userinfo = userInfoMapper.selectByUsername(username);
		if (userinfo == null) {
			throw new BusinessException("账号或密码错误");
		}
		if(!password.equals(userinfo.getPassword())){
			throw new BusinessException("账号或密码错误");
		}
		return userinfo;
	}

	@Override
	public Void register(RegisterDTO registerDTO) {
		UserInfo temp = this.userInfoMapper.selectByUsername(registerDTO.getUsername());
		if (temp != null) {
			throw new BusinessException("用户名已存在！");
		}
		temp = new UserInfo();
		temp.setUsername(registerDTO.getUsername());
		temp.setPassword(registerDTO.getPassword());
		temp.setAvatar(registerDTO.getAvatar());
		temp.setEmail(registerDTO.getEmail());
		temp.setRole(registerDTO.getRole());
		temp.setUserId(IdUtil.randomId8Digit());
		this.userInfoMapper.insert(temp);
		return null;
	}

	@Override
	public Void resetPwd(String username, String oldPassword, String newPassword) {
		UserInfo temp = this.userInfoMapper.selectByUsername(username);
		if (temp == null) {
			throw new BusinessException("账号或密码错误");
		}
		if(!temp.getPassword().equals(oldPassword)){
			throw new BusinessException("账号或密码错误");
		}
		temp.setPassword(newPassword);
		userInfoMapper.updateByUserId(temp, temp.getUserId());
		return null;
	}


	@Override
	public String uploadAvatar(MultipartFile file) {
		if (file.isEmpty()) {
			return  null;
		}
		try {
			// 获取当前项目的根目录
			String projectRoot = System.getProperty("user.dir");  // 获取项目根目录
			String uploadDir = "file/avatar";  // 相对路径

			// 创建保存文件的路径
			Path uploadPath = Paths.get(projectRoot, uploadDir);
			File directory = uploadPath.toFile();

			// 确保目录存在
			if (!directory.exists()) {
				directory.mkdirs();  // 如果不存在则创建目录
			}

			// 获取原文件名的扩展名（后缀）
			String originalFileName = file.getOriginalFilename();
			String fileExtension = originalFileName.substring(originalFileName.lastIndexOf("."));

			if (fileExtension == null || fileExtension.isEmpty()) {
				throw  new BusinessException("扩展文件名为空");
			}

			// 检查后缀是否是 jpg 或 png
			if (!(fileExtension.equals(".jpg") || fileExtension.equals(".png"))) {
				throw  new BusinessException("不是.jpg或者.png格式");
			}

			// 使用 UUID 生成唯一的文件名，并保留原文件的后缀
			String fileName = UUID.randomUUID().toString()  + fileExtension;

			// 保存文件到指定路径
			File destinationFile = new File(directory, fileName);
			file.transferTo(destinationFile);

			// 返回文件的相对路径或URL
			String fileUrl = "/file/avatar/" + fileName;

			return fileUrl;


		} catch (IOException e) {
			e.printStackTrace();
			throw new BusinessException("上传头像失败");
		}
	}
}