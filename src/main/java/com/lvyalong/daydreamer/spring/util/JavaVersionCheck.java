package com.lvyalong.daydreamer.spring.util;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

/**
 * Java 版本检查工具类
 *
 * @Component 注解的作用：
 * 1. 标识这是一个 Spring 组件
 * 2. Spring 会自动扫描并创建这个类的实例
 * 3. 可以在应用启动时执行一些初始化代码
 *
 * CommandLineRunner 接口：
 * 1. 实现这个接口的类会在 Spring Boot 应用启动后执行
 * 2. run 方法中可以放置初始化代码
 * 3. 可以有多个 CommandLineRunner，使用 @Order 指定执行顺序
 */
@Component
public class JavaVersionCheck implements CommandLineRunner {

    /**
     * 应用启动后执行的方法
     *
     * @param args 命令行参数
     * @throws Exception 可能抛出的异常
     *
     * 这个方法会在应用完全启动后，开始接收请求前执行
     * 适合做一些检查、初始化数据等操作
     */
    @Override
    public void run(String... args) throws Exception {
        System.out.println("==========================================");
        System.out.println("🚀 Daydreamer 应用启动成功!");
        System.out.println("✅ Java 版本: " + System.getProperty("java.version"));
        System.out.println("✅ Spring Boot 3 + Java 17 + MyBatis 项目初始化完成!");
        System.out.println("✅ 应用将在 3 秒后开始接收请求...");
        System.out.println("==========================================");

        // 模拟一些启动过程
        Thread.sleep(3000);
        System.out.println("🎉 应用已就绪，开始处理请求!");
    }
}
