package istad.co.mobilebankingapi.security;

import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.jaas.memory.InMemoryConfiguration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
@RequiredArgsConstructor
public class SecurityConfig {

    private final SecurityPasswordConfig securityPasswordConfig;

    @Bean
    public SecurityFilterChain configureApiSecurity(HttpSecurity http) throws Exception {
        // TODO
        // Make all endpoints secured
        http.authorizeHttpRequests(endpoints -> endpoints
                .requestMatchers( HttpMethod.GET ,"/api/v1/customers/**").hasAnyRole("ADMIN", "CUSTOMER" , "STAFF")
                .requestMatchers( HttpMethod.DELETE ,"/api/v1/customers/**").hasAnyRole("ADMIN")
                .requestMatchers( HttpMethod.PUT ,"/api/v1/customers/**").hasAnyRole("ADMIN", "CUSTOMER")
                .requestMatchers( HttpMethod.POST ,"/api/v1/customers/**").hasAnyRole("ADMIN", "STAFF")
                .anyRequest()
                .authenticated()
        );

        // Disable form login of web
        http.formLogin(form -> form.disable());

        // Set security mechanism = HTTP Basic Authentication => JWT, Oauth2
        http.httpBasic(Customizer.withDefaults());

        // CSRF common protection ->  CSRF generate token (Spring Security)
        http.csrf(token -> token.disable());

        // Make stateless API
        http.sessionManagement(session ->
                session.sessionCreationPolicy(SessionCreationPolicy.STATELESS));
        return http.build();
    }

    @Bean
    public InMemoryUserDetailsManager inMemoryUserDetailsManager (){
        InMemoryUserDetailsManager inMemoryUserDetailsManager = new InMemoryUserDetailsManager();

        UserDetails admin = User.builder()
                .username("admin")
                .password(securityPasswordConfig.passwordEncoder().encode("1234"))
                .roles("ADMIN")
                .build();
        inMemoryUserDetailsManager.createUser(admin);

        UserDetails staff = User.builder()
                .username("staff")
                .password(securityPasswordConfig.passwordEncoder().encode("12345"))
                .roles("STAFF")
                .build();
        inMemoryUserDetailsManager.createUser(staff);

        UserDetails customer = User.builder()
                .username("customer")
                .password(securityPasswordConfig.passwordEncoder().encode("123456"))
                .roles("CUSTOMER")    // Fixed: Changed from STAFF to CUSTOMER
                .build();
        inMemoryUserDetailsManager.createUser(customer);

        return inMemoryUserDetailsManager;
    }
}
