package com.pineapple.controller;

import com.pineapple.entity.vo.ResponseVO;
import com.pineapple.entity.vo.UserInfoVO;
import com.pineapple.service.UserInfoService;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import javax.validation.constraints.Email;
import javax.validation.constraints.NotEmpty;

/**
 *  Controller
 */
@RestController("accountController")
@RequestMapping("/account")
public class AccountController extends ABaseController{

	@Resource
	private UserInfoService userInfoService;

	@RequestMapping("/login")
	public ResponseVO login(@NotEmpty String userName,
							@NotEmpty String password){

			UserInfoVO userInfoVo = userInfoService.login(userName, password);
			return getSuccessResponseVO(userInfoVo);
	}

}