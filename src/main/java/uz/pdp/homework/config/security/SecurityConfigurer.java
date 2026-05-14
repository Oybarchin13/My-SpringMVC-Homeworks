package uz.pdp.homework.config.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfigurer {

    public SecurityFilterChain securityFilterChain(HttpSecurity http){
        http.authorizeHttpRequests(form -> form
                .requestMatchers("/auth/login")
                .permitAll()
                .anyRequest()
                .authenticated()
        );
        http.formLogin(form -> form
                .loginPage("/auth/login")
        );

        return http.build();
    }

    @Bean
    public UserDetailsService userDetailsService(){
        UserDetails admin = User.withDefaultPasswordEncoder()
                .username("admin")
                .password("123").build();
        return new InMemoryUserDetailsManager(admin);
    }


}
