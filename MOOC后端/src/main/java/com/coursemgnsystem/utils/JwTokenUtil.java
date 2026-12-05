package com.coursemgnsystem.utils;

import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.StrUtil;

import javax.servlet.http.HttpServletRequest;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;

import com.coursemgnsystem.entity.User;

import com.coursemgnsystem.service.UserService;
import jakarta.annotation.PostConstruct;
import jakarta.annotation.Resource;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import java.util.Date;

@Component
public class JwTokenUtil {
    private static UserService staticuserService;
    private static final Logger log = LoggerFactory.getLogger(JwTokenUtil.class);

    @Resource
    private UserService userService;

    @PostConstruct
    public void setUserService(){
        staticuserService = userService;
    }

    //Generate Token
    public static String genToken(String userID, String password){
        return JWT.create().withAudience(userID) //User Id as payload
                .withExpiresAt(DateUtil.offsetHour(new Date(), 144)) //expire at 144 hours later
                .sign(Algorithm.HMAC256(password));//use password as secret key
    }

    //Acquire user info that currently login in
    public static User getCurrentUser(){
        String token = null;
        try{
            HttpServletRequest request = (HttpServletRequest) ((ServletRequestAttributes) RequestContextHolder.getRequestAttributes()).getRequest();
            token = request.getHeader("token");
            if(StrUtil.isBlank(token)){
                token = request.getParameter("token");
            }
            if(StrUtil.isBlank(token)){
                log.error("获取当前登录的token失败,token:{}",token);
                return null;
            }
            //decode token,acquire id
            String userID = JWT.decode(token).getAudience().get(0);
            return staticuserService.findById(Integer.valueOf(userID));
        }catch (Exception e){
            log.error(e.getMessage());
            return null;
        }
    }
}
