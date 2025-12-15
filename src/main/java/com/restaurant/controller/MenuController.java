package com.restaurant.controller;

import com.restaurant.entity.vo.DishVO;
import com.restaurant.entity.vo.ResponseVO;
import com.restaurant.service.MenuService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/menu")
public class MenuController extends ABaseController{

    @Autowired
    private MenuService menuService;

    @GetMapping("/list")
    public ResponseVO listBySeason(@RequestParam Integer season) {
        List<DishVO> dishVOList = menuService.listBySeason(season);
        return getSuccessResponseVO(dishVOList);
    }

    @GetMapping("/recommend")
    public ResponseVO recommendBySeason(@RequestParam Integer season) {
        List<DishVO> dishVOList = menuService.RecommendBySeason(season);
        return getSuccessResponseVO(dishVOList);
    }
}
