package com.lvyalong.daydreamer.spring.entity;

import lombok.Data;  // Lombok 注解，自动生成 getter、setter、toString 等方法
import java.time.LocalDateTime;

/**
 * 用户实体类
 *
 * 这个类对应数据库中的 user 表
 * 使用 Lombok 的 @Data 注解简化代码，避免手写 getter/setter
 *
 * 实体类的最佳实践：
 * 1. 类名与表名对应（可以使用 @Table 注解指定表名）
 * 2. 属性名与字段名对应（可以使用 @Column 注解指定字段名）
 * 3. 使用包装类型而不是基本类型，可以表示 null
 */
@Data
public class User {
    /** 主键ID */
    private Long id;

    /** 用户名，唯一 */
    private String username;

    /** 邮箱地址 */
    private String email;

    /** 年龄，使用 Integer 而不是 int，可以存储 null */
    private Integer age;

    /** 创建时间，由数据库自动生成 */
    private LocalDateTime createTime;

    /** 更新时间，由数据库自动更新 */
    private LocalDateTime updateTime;

    /**
     * 用户创建请求 DTO（Data Transfer Object）
     *
     * 使用 Java 17 的 record 特性，创建不可变的数据传输对象
     * record 会自动生成构造函数、getter、equals、hashCode 和 toString 方法
     *
     * 为什么使用 DTO：
     * 1. 分离实体类和接口参数，避免实体类被污染
     * 2. 隐藏不需要暴露的字段
     * 3. 验证注解可以放在 DTO 上而不是实体类上
     */
    public record UserCreateRequest(
            String username,  // 用户名
            String email,     // 邮箱
            Integer age       // 年龄
    ) {}

    /**
     * 用户响应 DTO
     *
     * 用于接口返回，隐藏敏感字段或计算字段
     */
    public record UserResponse(
            Long id,                    // 用户ID
            String username,            // 用户名
            String email,               // 邮箱
            Integer age,                // 年龄
            LocalDateTime createTime    // 创建时间
    ) {}
}
