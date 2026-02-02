package gentjanahani.u2w5d1.config;

import gentjanahani.u2w5d1.entities.ElementiMenu;
import gentjanahani.u2w5d1.entities.PizzaMargherita;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ConfigClass {
    @Bean
    public ElementiMenu margherita(){
        return new PizzaMargherita();
    }
}
