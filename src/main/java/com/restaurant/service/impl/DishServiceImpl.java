package com.restaurant.service.impl;


import java.io.File;
import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.UUID;

import com.restaurant.entity.dto.DishAddDTO;
import com.restaurant.exception.BusinessException;
import com.restaurant.mappers.DishInfoMapper;
import com.restaurant.mappers.DishSeasonCostMapper;
import com.restaurant.service.DishService;
import com.restaurant.entity.po.DishInfo;
import com.restaurant.utils.IdUtil;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.Resource;

@Service
public class DishServiceImpl implements DishService {

	@Resource
	private DishInfoMapper dishInfoMapper;
	@Resource
	private DishSeasonCostMapper dishSeasonCostMapper;

	@Override
	public void add(DishAddDTO dishAddDTO) {
		String id = IdUtil.randomId8char();
		DishInfo dishInfo = new DishInfo();
		dishInfo.setDishId(id);
		dishInfo.setDishImage(dishAddDTO.getDishImage());
		dishInfo.setDishName(dishAddDTO.getDishName());
		dishInfo.setPrice(dishAddDTO.getPrice());
		dishInfo.setStatus(dishAddDTO.getStatus());
		dishInfo.setCategory(dishAddDTO.getCategory());
		this.dishInfoMapper.insert(dishInfo);
	}


	@Override
	public void updateDishInfoByDishId(DishInfo bean, String dishId) {
		if(bean.getDishName()==null||"".equals(bean.getDishName())){
			throw new BusinessException("菜名不能为空");
		}
		if(bean.getPrice()==null){
			throw new BusinessException("售价不能为空");
		}
		if(bean.getCategory()<0||bean.getCategory()>3){
			throw new BusinessException("无效分类");
		}

		this.dishInfoMapper.updateByDishId(bean, dishId);
	}


	@Override
	@Transactional
	public void deleteDishInfoByDishId(List<String> idList) {
		if(idList==null){
			throw new BusinessException("删除的菜品不能为空");
		}
		for (String id : idList) {
			DishInfo dishInfo = this.dishInfoMapper.selectByDishId(id);
			if(dishInfo.getStatus()==1){
				throw new BusinessException("已启用的菜品不能删除");
			}
		}
		dishSeasonCostMapper.deleteByDishIdBatch(idList);
		dishInfoMapper.deleteByDishIdBatch(idList);
	}

	@Override
	public List<DishInfo> list() {
		return dishInfoMapper.list();
	}

	@Override
	public String uploadImage(MultipartFile file) {
		if (file.isEmpty()) {
			return  null;
		}
		try {
			// 获取当前项目的根目录
			String projectRoot = System.getProperty("user.dir");  // 获取项目根目录
			String uploadDir = "file/dishImage";  // 相对路径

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
			String fileUrl = "/file/dishImage/" + fileName;

			return fileUrl;


		} catch (IOException e) {
			e.printStackTrace();
			throw new BusinessException("上传图片失败");
		}
	}

	@Override
	public void updateDishStatus(Integer status, String dishId) {
		if(status == 1){
			Integer count = dishSeasonCostMapper.countByDishId(dishId);
			if(count==0){
				throw new BusinessException("没有季节成本的菜品无法启用");
			}
		}
		dishInfoMapper.updateStatusByDishId(status,dishId);
	}
}