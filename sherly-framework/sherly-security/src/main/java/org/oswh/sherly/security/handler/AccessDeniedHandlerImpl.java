package org.oswh.sherly.security.handler;

import cn.hutool.json.JSONUtil;
import org.oswh.sherly.exception.enums.GlobalErrorCodeEnum;
import org.oswh.sherly.model.Result;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.web.access.AccessDeniedHandler;
import org.springframework.stereotype.Component;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;


@Component
public class AccessDeniedHandlerImpl implements AccessDeniedHandler {

    @Override
    public void handle(HttpServletRequest request, HttpServletResponse response, AccessDeniedException accessDeniedException) throws IOException {
        Result<?> result = Result.error(GlobalErrorCodeEnum.ACCESS_DENY);
        String jsonResult = JSONUtil.toJsonStr(result);

        response.setStatus(200);
        response.setContentType("application/json");
        response.setCharacterEncoding("utf-8");
        response.getWriter().print(jsonResult);
    }
}
