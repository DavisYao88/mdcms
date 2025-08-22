package com.mdcms;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.core.env.Environment;

import java.util.TimeZone;

/**
 * 启动程序
 * 
 * @author Davis Yao
 */
@SpringBootApplication(exclude = { DataSourceAutoConfiguration.class })
public class MdCmsApplication
{
    public static void main(String[] args)
    {
        // System.setProperty("spring.devtools.restart.enabled", "false");
        ConfigurableApplicationContext context = SpringApplication.run(MdCmsApplication.class, args);
        Environment env = context.getEnvironment();
        String port = env.getProperty("server.port", "9200");
        String contextPath = env.getProperty("server.servlet.context-path", "");
         String active = env.getProperty("spring.profiles.active", "");
        System.out.println("Default TimeZone: " + TimeZone.getDefault());
        System.out.println("(♥◠‿◠)ﾉﾞ  MDCMS启动成功");
         System.out.println("启动环境: " + active);
        System.out.println("服务地址: http://localhost:" + port + contextPath);
        System.out.println("接口文档: http://localhost:" + port + contextPath + "swagger-ui/index.html");
    }
}
