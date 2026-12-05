package com.coursemgnsystem.utils;
import com.auth0.jwt.JWT;

import com.auth0.jwt.JWTVerifier;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.exceptions.JWTVerificationException;
import com.coursemgnsystem.entity.User;
import com.coursemgnsystem.exception.CustomException;
import com.coursemgnsystem.service.UserService;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpMethod;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

@Component
public class JwtInterceptor implements HandlerInterceptor {

    private static final Logger log = LoggerFactory.getLogger(JwtInterceptor.class);

    @Resource
    private UserService userService;

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) {
        if (request.getMethod().equals(HttpMethod.OPTIONS.name())) {
            return true;
        }
        try {
            String token = request.getHeader("token");
            if (token == null || token.isEmpty()) {
                token = request.getParameter("token");
            }
            if (token == null || token.isEmpty()) {
                throw new CustomException("Token丢失，请重新登录");
            }

            String userId = JWT.decode(token).getAudience().get(0);
            User user = userService.findById(Integer.parseInt(userId));
            if (userId.isEmpty()) {
                throw new CustomException("Token验证失败，请重新登录");
            }

            if (user == null) {
                throw new CustomException("用户不存在，请重新登录");
            }
            try{
                JWTVerifier jwtVerifier = JWT.require(Algorithm.HMAC256(user.getPassword())).build();
                jwtVerifier.verify(token);
            }catch(JWTVerificationException je){
                throw new CustomException("Token验证失败，请重新登录，有可能是会话过期（24小时），也有可能其他原因");
            }
            return true;
        } catch (Exception e) {
            log.error("Error in JwtInterceptor: ", e);
            throw new CustomException("An error occurred, please login again.");
        }
    }


}
