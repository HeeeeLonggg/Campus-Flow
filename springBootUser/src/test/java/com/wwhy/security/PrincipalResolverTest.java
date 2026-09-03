package com.wwhy.security;

import com.wwhy.service.RedisService;
import com.wwhy.vo.StudentVO;
import org.junit.Test;
import org.springframework.mock.web.MockHttpServletRequest;

import java.util.Collections;
import java.util.List;

import static org.junit.Assert.assertEquals;

public class PrincipalResolverTest {
    @Test
    public void resolvesStudentFromTokenAndRejectsMissingToken() {
        StudentVO student = new StudentVO();
        student.setId(42L);
        RedisService redis = new StubRedisService(student);
        PrincipalResolver resolver = new PrincipalResolver(redis);

        MockHttpServletRequest request = new MockHttpServletRequest();
        request.addHeader("token", "student-token");
        assertEquals(CurrentPrincipal.Role.STUDENT, resolver.resolve(request).getRole());
        assertEquals(Long.valueOf(42L), resolver.resolve(request).getId());

        MockHttpServletRequest missing = new MockHttpServletRequest();
        assertEquals(CurrentPrincipal.Role.ANONYMOUS, resolver.resolve(missing).getRole());
    }

    private static class StubRedisService implements RedisService {
        private final Object value;
        StubRedisService(Object value) { this.value = value; }
        public Object get(String key) { return "student-token".equals(key) ? value : null; }
        public void remove(String... keys) { }
        public void removePattern(String pattern) { }
        public void remove(String key) { }
        public boolean exists(String key) { return false; }
        public boolean set(String key, Object value) { return false; }
        public boolean set(String key, Object value, Integer expireTime) { return false; }
        public boolean expire(String key, Integer expireTime) { return false; }
        public List<Object> getAllCart(String key) { return Collections.emptyList(); }
        public boolean updateList(String key, long index, Object value) { return false; }
        public boolean removeList(String key, long count, Object value) { return false; }
    }
}
