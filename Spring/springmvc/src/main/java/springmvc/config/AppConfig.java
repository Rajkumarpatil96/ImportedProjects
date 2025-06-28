package springmvc.config;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.EnableWebMvc;

@Configuration
@ComponentScan(basePackages = {"springmvc.emp", "springmvc.uservalidate", "springmvc.customer"} )
@EnableWebMvc
public class AppConfig {

}
