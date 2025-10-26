package com.lvyalong.daydreamer.spring.controller;


import com.lvyalong.daydreamer.spring.entity.User;
import com.lvyalong.daydreamer.spring.mapper.UserMapper;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 用户控制器
 *
 * @RestController 注解的作用：
 * 1. 标识这是一个 RESTful Web 控制器
 * 2. 组合了 @Controller 和 @ResponseBody
 * 3. 方法的返回值会自动序列化为 JSON
 *
 * @RequestMapping 定义控制器的基础路径
 * 完整的路径是：/api/users
 *
 * 控制器的最佳实践：
 * 1. 一个资源对应一个控制器
 * 2. 使用合适的 HTTP 方法（GET/POST/PUT/DELETE）
 * 3. 返回合适的状态码
 * 4. 做好参数验证和异常处理
 */
@RestController
@RequestMapping("/users")
public class UserController {

    //todo 为什么不用@Autowired
    private final UserMapper userMapper;

    /**
     * 构造函数注入
     * todo 推荐使用构造函数注入而不是字段注入???
     * Spring 推荐使用构造函数注入而不是字段注入，因为：
     * 1. 依赖关系明确，不可变
     * 2. 便于测试
     * 3. 避免空指针异常
     */
    public UserController(UserMapper userMapper) {
        this.userMapper = userMapper;
    }

    /**
     * 获取所有用户
     *
     * @return 用户列表
     *
     * @GetMapping 是 @RequestMapping(method = RequestMethod.GET) 的简写
     * 对应 HTTP GET 请求
     */
    @GetMapping
    public List<User> getAllUsers() {
        return userMapper.selectAll();
    }

    /**
     * 根据ID获取用户
     *
     * @param id 用户ID，从路径中获取
     * @return 用户信息，如果不存在返回 null（实际项目中应该返回 404）
     *
     * @PathVariable 从 URL 路径中获取参数
     * 请求示例：GET /api/users/1
     */
    @GetMapping("/{id}")
    public User getUserById(@PathVariable Long id) {
        // orElse(null) 表示如果用户不存在返回 null
        // 实际项目中应该抛出异常或返回 404 状态码
        return userMapper.selectById(id).orElse(null);
    }
}
