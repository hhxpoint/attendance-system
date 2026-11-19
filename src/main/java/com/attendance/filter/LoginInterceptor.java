package com.attendance.filter;

import com.alibaba.fastjson2.JSON;
import com.attendance.model.User;
import com.attendance.util.Result;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * 登录拦截器
 * @author 赵敏
 */
@Component
public class LoginInterceptor implements HandlerInterceptor {
    
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        // 放行OPTIONS请求
//        if ("OPTIONS".equalsIgnoreCase(request.getMethod())) {
//            return true;
//        }
//
//        // 放行登录接口
//        String uri = request.getRequestURI();
//        if (uri.contains("/user/login") || uri.contains("/user/logout")) {
//            return true;
//        }
//
//        // 检查Session
//        User user = null;
//        if (request.getSession(false) != null) {
//            user = (User) request.getSession().getAttribute("currentUser");
//        }
//
//        if (user == null) {
//            sendUnauthorized(response);
//            return false;
//        }
        
        return true;
    }
    
    private void sendUnauthorized(HttpServletResponse response) throws IOException {
        response.setContentType("application/json;charset=UTF-8");
        response.setStatus(401);
        response.getWriter().write(JSON.toJSONString(Result.unauthorized()));
    }
}
