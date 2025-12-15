package com.restaurant.controller;


import java.util.HashMap;
import java.util.Map;

import com.restaurant.constants.JwtClaimsConstant;
import com.restaurant.entity.dto.RegisterDTO;
import com.restaurant.entity.dto.ResetPwdDTO;
import com.restaurant.entity.dto.LoginDTO;
import com.restaurant.entity.vo.UserLoginVO;
import com.restaurant.properties.JwtProperties;
import com.restaurant.service.UserInfoService;
import com.restaurant.entity.vo.ResponseVO;
import com.restaurant.entity.po.UserInfo;
import com.restaurant.utils.JwtUtil;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.Resource;

@RestController
@RequestMapping("/user")
public class UserController extends ABaseController{

	@Resource
	private JwtProperties jwtProperties;
	@Resource
	private UserInfoService userInfoService;

	@RequestMapping("/login")
	public ResponseVO login(@RequestBody LoginDTO loginDTO) {
		UserInfo userInfo = userInfoService.login(loginDTO.getUsername(),loginDTO.getPassword());
		//登录成功后，生成jwt令牌
		Map<String, Object> claims = new HashMap<>();
		claims.put(JwtClaimsConstant.USER_ID, userInfo.getUserId());
		String token = JwtUtil.createJWT(
				jwtProperties.getJwtSecretKey(),
				jwtProperties.getJwtTtl(),
				claims);

		System.out.println(token);

		UserLoginVO userLoginVO = UserLoginVO.builder()
				.userId(userInfo.getUserId())
				.username(userInfo.getUsername())
				.avatar(userInfo.getAvatar())
				.role(userInfo.getRole())
				.token(token)
				.build();
		return getSuccessResponseVO(userLoginVO);
	}

	@RequestMapping("/register")
	public ResponseVO register(@RequestBody RegisterDTO registerDTO) {
		userInfoService.register(registerDTO);
		return getSuccessResponseVO(null);
	}

	@RequestMapping("/reset-password")
	public ResponseVO resetPwd(@RequestBody ResetPwdDTO resetPwdDTO) {
		userInfoService.resetPwd(resetPwdDTO.getUsername(),resetPwdDTO.getOldPassword(), resetPwdDTO.getNewPassword());
		return getSuccessResponseVO(null);
	}

	@RequestMapping("/avatar")
	public ResponseVO uploadAvatar(@RequestParam MultipartFile file) {
		String url = userInfoService.uploadAvatar(file);
		return getSuccessResponseVO(url);
	}


}
