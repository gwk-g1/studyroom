package cn.itcast.demo.project144.interceptor;

import cn.itcast.demo.project144.pojo.Result;
import cn.itcast.demo.project144.utils.JwtUtil;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.ModelAndView;

@Slf4j
@Component
public class LoginCheckInterceptor implements HandlerInterceptor {
    @Override//目标资源方法运行前调用，返回true：放行，返回false：不放行
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        //字符集和跨域
        request.setCharacterEncoding("utf-8");
        response.setHeader("Access-Control-Allow-Origin","*");
        response.setHeader("Access-Control-Allow-Methods","*");
        response.setHeader("Access-Control-Allow-Headers","*");
        //获取url
        String url = request.getRequestURL().toString();
        log.info("请求的url:{}", url);
        //判断是否为login
        if (url.contains("login")||url.contains("register")) {
            log.info("登录/注册操作，放行。。。");
            return true;
        }
        //判断令牌有没有
        String jwt = request.getHeader("token");
        if (!StringUtils.hasLength(jwt)) {
            log.info("请求头token为空，返回未登录的信息");
            Result error = Result.error("NOT LOGIN");
            ObjectMapper objectMapper = new ObjectMapper();
            objectMapper.writeValue(response.getWriter(), error);
            return false;
        }
        //校验令牌
        String s = JwtUtil.verifyToken(jwt);
        if (s == null) {//解析令牌失败
            log.info("解析令牌失败，返回未登录的错误信息");
            Result error = Result.error("TOKEN ERROR");
            //手动转json
            ObjectMapper objectMapper = new ObjectMapper();
            objectMapper.writeValue(response.getWriter(), error);
            return false;
        }

        //放行
        log.info("令牌合法，放行");
//        System.out.println("preHandle...");
        return true;

    }

    @Override//目标资源方法运行后运行
    public void postHandle(HttpServletRequest requestuest, HttpServletResponse responseponse, Object handler, ModelAndView modelAndView) throws Exception {
//        System.out.println("postHandle...");
    }

    @Override//视图渲染完毕后执行，最后运行
    public void afterCompletion(HttpServletRequest requestuest, HttpServletResponse responseponse, Object handler, Exception ex) throws Exception {
//        System.out.println("afterCompletion...");
    }
}
