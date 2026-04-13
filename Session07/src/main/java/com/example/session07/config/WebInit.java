package com.example.session07.config;

import jakarta.servlet.MultipartConfigElement;
import jakarta.servlet.ServletRegistration;
import org.jspecify.annotations.Nullable;
import org.springframework.web.servlet.support.AbstractAnnotationConfigDispatcherServletInitializer;

public class WebInit extends AbstractAnnotationConfigDispatcherServletInitializer {
    @Override
    protected Class<?> @Nullable [] getRootConfigClasses() {
        return new Class[0];
    }
    // Liệt kê các lớp cấu hình ở đây
    @Override
    protected Class<?> @Nullable [] getServletConfigClasses() {
        return new Class[]{AppConfig.class};
    }
    // Cấu hình đường dẫn request sẽ đi qua
    @Override
    protected String[] getServletMappings() {
        return new String[]{"/"};
    }
    @Override
    protected void customizeRegistration(ServletRegistration.Dynamic registration) {
        MultipartConfigElement multipartConfig  = new MultipartConfigElement(
                "C:/RikkeiFood_Temp/",
                10 * 1024 * 1024,
                15 * 1024 * 1024,
                0
        );
        registration.setMultipartConfig(multipartConfig);
    }
}
