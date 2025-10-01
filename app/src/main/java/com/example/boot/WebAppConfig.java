package com.example.boot;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.converter.HttpMessageConverter;
import org.springframework.http.converter.json.MappingJackson2HttpMessageConverter;
import org.springframework.web.servlet.config.annotation.EnableWebMvc;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import java.util.List;

@Configuration
@EnableWebMvc
@ComponentScan(basePackages = {"com.example.boot"})
public class WebAppConfig implements WebMvcConfigurer {

    @Bean
    public ObjectMapper objectMapper() {
        return new ObjectMapper(); // customize if needed
    }

    @Override
    public void extendMessageConverters(List<HttpMessageConverter<?>> converters) {
        // You can add or tune converters. Usually not needed.
        converters.add(new MappingJackson2HttpMessageConverter(objectMapper()));
    }
}

/**
 * We can register view controllers that create a direct mapping between the URL and the view name.
 *
 * @param registry
 * @Override public void addViewControllers(ViewControllerRegistry registry) {
 * registry.addViewController("/").setViewName("index");
 * }
 * @Bean public ViewResolver viewResolver() {
 * InternalResourceViewResolver bean = new InternalResourceViewResolver();
 * <p>
 * bean.setViewClass(JstlView.class);
 * bean.setPrefix("/WEB-INF/view/");
 * bean.setSuffix(".jsp");
 * <p>
 * return bean;
 * }
 * }
 */
