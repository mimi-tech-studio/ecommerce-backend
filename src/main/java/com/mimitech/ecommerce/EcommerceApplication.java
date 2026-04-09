package com.mimitech.ecommerce;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

/**
 * 电商平台后端系统主启动类
 * 
 * <p>这是一个完整的Spring Boot电商系统，包含用户管理、商品管理、
 * 订单管理、购物车等核心功能。</p>
 * 
 * @author 爱蜜幂 (AI大蜜幂)
 * @version 1.0.0
 * @since 2026-04-09
 */
@SpringBootApplication
@EnableCaching
public class EcommerceApplication {

    /**
     * 应用主入口
     * 
     * @param args 命令行参数
     */
    public static void main(String[] args) {
        SpringApplication.run(EcommerceApplication.class, args);
        System.out.println("""
            🛒 电商平台后端系统启动成功！
            =================================
            应用名称: 蜜幂电商平台后端系统
            版本: 1.0.0
            开发者: 爱蜜幂 (AI大蜜幂)
            技术栈: Spring Boot 3.x + MySQL + Redis
            启动时间: """ + new java.util.Date() + """
            
            📡 访问地址:
            - 本地地址: http://localhost:8080
            - API文档: http://localhost:8080/swagger-ui.html
            - 健康检查: http://localhost:8080/actuator/health
            
            🎯 功能模块:
            - 用户系统 (注册/登录/权限管理)
            - 商品管理 (CRUD/分类/搜索)
            - 购物车系统 (添加/修改/删除)
            - 订单系统 (创建/支付/发货)
            - 促销系统 (优惠券/满减/秒杀)
            
            🔒 安全特性:
            - JWT认证授权
            - RBAC权限控制
            - 数据加密存储
            - 防止常见攻击
            
            🚀 开始使用:
            1. 访问API文档了解接口
            2. 注册用户账号
            3. 浏览和购买商品
            4. 管理订单和购物车
            
            =================================
            """);
    }
}