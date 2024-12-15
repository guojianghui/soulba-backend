package com.yupi.soulba.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import springfox.documentation.builders.ApiInfoBuilder;
import springfox.documentation.builders.PathSelectors;
import springfox.documentation.builders.RequestHandlerSelectors;
import springfox.documentation.service.ApiInfo;
import springfox.documentation.service.Contact;
import springfox.documentation.spi.DocumentationType;
import springfox.documentation.spring.web.plugins.Docket;
import springfox.documentation.swagger2.annotations.EnableSwagger2WebMvc;


/**
 * 自定义 Swagger 接口文档的配置
 * 
 * @author 过江辉 黄云杰
 */
@Configuration
@EnableSwagger2WebMvc
@Profile({"dev", "test"})
public class swaggerConfig {

    @Bean(value = "defaultApi2")
    public Docket createRestApi(){
        return new Docket(DocumentationType.SWAGGER_2)
                .apiInfo(apiInfo())
                .select()
                .apis(RequestHandlerSelectors.basePackage("com.yupi.soulba.controller"))
                .paths(PathSelectors.any())
                .build();
    }

    /**
     * 配置swagger基本信息
     * @return
     */
    private ApiInfo apiInfo(){
        return new ApiInfoBuilder()
                .title("408用户中心")
                .description("接口文档")
                .termsOfServiceUrl("xxx")
                .contact(new Contact("guojiang","xxx","xxx"))
                .version("1.0")
                .build();
                
    }
}

