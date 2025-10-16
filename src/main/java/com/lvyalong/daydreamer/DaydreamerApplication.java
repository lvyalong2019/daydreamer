package com.lvyalong.daydreamer;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Spring Boot 应用启动类
 *
 * @SpringBootApplication 是一个组合注解，包含：
 *   - @SpringBootConfiguration: 标识这是一个配置类
 *   - @EnableAutoConfiguration: 开启自动配置
 *   - @ComponentScan: 自动扫描当前包及其子包下的组件
 *
 * 这个类是应用的入口点，Spring Boot 会从这里启动整个应用
 */
@SpringBootApplication
public class DaydreamerApplication {

	/**
	 * 应用主方法
	 *
	 * @param args 命令行参数
	 *
	 * SpringApplication.run() 方法会：
	 * 1. 创建 Spring 应用上下文
	 * 2. 启动嵌入式 Tomcat 服务器
	 * 3. 自动配置所有 Bean
	 * 4. 扫描并注册所有组件
	 */
	public static void main(String[] args) {
		SpringApplication.run(DaydreamerApplication.class, args);
	}
}
