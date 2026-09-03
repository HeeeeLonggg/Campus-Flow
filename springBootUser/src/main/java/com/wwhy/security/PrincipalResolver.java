package com.wwhy.security;

import com.wwhy.service.RedisService;
import com.wwhy.vo.StudentVO;
import com.wwhy.vo.TeacherVO;

import javax.servlet.http.HttpServletRequest;

public class PrincipalResolver {
    private final RedisService redisService;

    public PrincipalResolver(RedisService redisService) { this.redisService = redisService; }

    public CurrentPrincipal resolve(HttpServletRequest request) {
        if (request == null || redisService == null) return CurrentPrincipal.anonymous();
        String token = request.getHeader("token");
        if (token == null || token.trim().length() == 0) return CurrentPrincipal.anonymous();
        Object value = redisService.get(token);
        if (value instanceof TeacherVO && ((TeacherVO) value).getId() != null) {
            return CurrentPrincipal.teacher(((TeacherVO) value).getId());
        }
        if (value instanceof StudentVO && ((StudentVO) value).getId() != null) {
            return CurrentPrincipal.student(((StudentVO) value).getId());
        }
        return CurrentPrincipal.anonymous();
    }
}
