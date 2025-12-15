package com.restaurant.mappers;

import com.restaurant.entity.po.UserInfo;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;


@Mapper
public interface UserInfoMapper {

	@Select("select * from user_info where username = #{username}")
	UserInfo selectByUsername(@Param("username")String username);

	Integer updateByUserId(@Param("bean") UserInfo t, @Param("userId")String userId);

	@Insert("INSERT INTO user_info(user_id, username, email, password, avatar, role) " +
			"VALUES(#{userId}, #{username}, #{email}, #{password}, #{avatar}, #{role})")
	void insert(UserInfo userInfo);

	@Select(" SELECT avatar FROM user_info WHERE avatar IS NOT NULL")
    List<String> selectAllAvatarPaths();
}