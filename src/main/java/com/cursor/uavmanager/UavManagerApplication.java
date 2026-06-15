// 声明当前类所在的包，对应目录 com/cursor/uavmanager
package com.cursor.uavmanager;

// Spring Boot 启动类
import org.springframework.boot.SpringApplication;
// 自动配置注解：启用 Web、MyBatis、Shiro 等
import org.springframework.boot.autoconfigure.SpringBootApplication;

// 用于在启动前创建 SQLite 数据库目录
import java.io.File;

/**
 * 旧版无人机管理系统 — Spring Boot 启动入口。
 * 运行 main 方法后，浏览器访问 http://localhost:8081/login
 */
@SpringBootApplication // 标记为主应用，并扫描当前包及子包下的组件
public class UavManagerApplication {

    /**
     * Java 程序入口，JVM 从这里开始执行。
     *
     * @param args 命令行参数（本项目中一般不用）
     */
    public static void main(String[] args) {
        // SQLite 数据库文件路径为 ./data/uav.db，需要先确保 data 目录存在
        File dataDir = new File("data");
        if (!dataDir.exists()) {
            dataDir.mkdirs(); // 不存在则创建 data 文件夹
        }
        // 启动 Spring Boot，加载所有配置和 Bean
        SpringApplication.run(UavManagerApplication.class, args);
    }
}
