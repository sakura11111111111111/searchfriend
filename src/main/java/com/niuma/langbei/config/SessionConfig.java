package com.niuma.langbei.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.session.web.http.CookieSerializer;
import org.springframework.session.web.http.DefaultCookieSerializer;

/**
 * Session Cookie 配置
 * 解决跨域请求时 Cookie 无法携带的问题
 */
@Configuration
public class SessionConfig {

    @Bean
    public CookieSerializer cookieSerializer() {
        DefaultCookieSerializer serializer = new DefaultCookieSerializer();
        // Cookie 名称
        serializer.setCookieName("SESSION");
        // 允许跨站点请求携带 Cookie（需要 HTTPS）
        serializer.setSameSite("None");
        // 仅通过 HTTPS 传输
        serializer.setUseSecureCookie(true);
        // 设置 Cookie 路径
        serializer.setCookiePath("/");
        // 不设置 domain，让浏览器自动处理
        return serializer;
    }
}
