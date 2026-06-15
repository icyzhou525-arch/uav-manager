// 配置类包：Spring 和 Shiro 相关配置
package com.cursor.uavmanager.config;

import org.apache.shiro.authz.Authorizer;
// SimpleAccountRealm：在内存里配置用户名密码，适合演示
import org.apache.shiro.realm.SimpleAccountRealm;
import org.apache.shiro.realm.Realm;
import org.apache.shiro.authz.ModularRealmAuthorizer;
import org.apache.shiro.spring.web.config.DefaultShiroFilterChainDefinition;
import org.apache.shiro.spring.web.config.ShiroFilterChainDefinition;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.Collection;

/**
 * Shiro 安全配置。
 * 负责：登录账号、哪些 URL 需要登录、哪些可以匿名访问。
 */
@Configuration
public class ShiroConfig {

    /**
     * 配置登录账号（存在内存里，不是数据库）
     * admin/123456 角色 admin；user/123456 角色 user
     */
    @Bean
    public SimpleAccountRealm simpleAccountRealm() {
        SimpleAccountRealm realm = new SimpleAccountRealm();
        realm.addAccount("admin", "123456", "admin");
        realm.addAccount("user", "123456", "user");
        return realm;
    }

    /**
     * Shiro 授权器 Bean（Spring Boot Shiro 自动配置需要名为 authorizer 的 Bean）
     */
    @Bean(name = "authorizer")
    public Authorizer authorizer(Collection<Realm> realms) {
        ModularRealmAuthorizer authorizer = new ModularRealmAuthorizer();
        authorizer.setRealms(realms);
        return authorizer;
    }

    /**
     * URL 访问规则（过滤器链）
     * anon = 匿名可访问；authc = 必须登录；logout = 退出
     */
    @Bean
    public ShiroFilterChainDefinition shiroFilterChainDefinition() {
        DefaultShiroFilterChainDefinition chain = new DefaultShiroFilterChainDefinition();
        chain.addPathDefinition("/login", "anon");       // 登录页不用登录
        chain.addPathDefinition("/logout", "logout");    // 退出
        chain.addPathDefinition("/error", "anon");
        chain.addPathDefinition("/static/**", "anon");     // 静态资源
        chain.addPathDefinition("/webjars/**", "anon");
        chain.addPathDefinition("/**", "authc");           // 其它所有路径都要登录
        return chain;
    }
}
