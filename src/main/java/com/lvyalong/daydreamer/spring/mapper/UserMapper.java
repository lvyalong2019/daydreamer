package com.lvyalong.daydreamer.spring.mapper;

import com.lvyalong.daydreamer.spring.entity.User;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Optional;

/**
 * 用户数据访问接口
 *
 * @Mapper 注解的作用：
 * 1. 标识这是一个 MyBatis Mapper 接口
 * 2. Spring Boot 会自动扫描并创建这个接口的实现类
 * 3. 可以在其他类中通过 @Autowired 注入使用
 *
 * MyBatis Mapper 的最佳实践：
 * 1. 一个表对应一个 Mapper 接口
 * 2. 方法名要有意义，符合查询意图
 * 3. 使用 Optional 包装可能为空的返回值
 * 4. 复杂查询使用 @Param 注解明确参数名
 */
@Mapper
public interface UserMapper {

    /**
     * 根据ID查询用户
     *
     * @param id 用户ID
     * @return 用户信息，使用 Optional 包装，避免空指针异常
     */
    Optional<User> selectById(Long id);

    /**
     * 查询所有用户
     *
     * @return 用户列表，如果没有用户返回空列表而不是 null
     */
    List<User> selectAll();

    /**
     * 插入用户
     *
     * @param user 用户实体，ID 由数据库自动生成
     * @return 影响的行数，1 表示插入成功
     */
    int insert(User user);

    /**
     * 更新用户信息
     *
     * @param user 用户实体，必须包含ID
     * @return 影响的行数，1 表示更新成功
     */
    int update(User user);

    /**
     * 根据ID删除用户
     *
     * @param id 用户ID
     * @return 影响的行数，1 表示删除成功
     */
    int deleteById(Long id);

    /**
     * 根据条件查询用户
     *
     * @param username 用户名（可选）
     * @param email 邮箱（可选）
     * @return 符合条件的用户列表
     *
     * @Param 注解的作用：
     * 1. 明确参数在 SQL 中的名称
     * 2. 当方法有多个参数时必须使用
     * 3. 使代码更清晰，便于维护
     */
    List<User> selectByCondition(@Param("username") String username,
                                 @Param("email") String email);
}
