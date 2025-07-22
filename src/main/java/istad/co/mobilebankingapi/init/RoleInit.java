package istad.co.mobilebankingapi.init;


import istad.co.mobilebankingapi.domain.Role;
import istad.co.mobilebankingapi.domain.User;
import istad.co.mobilebankingapi.repository.RoleRepository;
import istad.co.mobilebankingapi.repository.UserRepository;
import istad.co.mobilebankingapi.security.SecurityPasswordConfig;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class RoleInit {

    private final RoleRepository roleRepository;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @PostConstruct
    void init() {

        Role defaultRole = new Role();
        defaultRole.setRole("USER");
        Role admin = new Role();
        admin.setRole("ADMIN");
        Role staff = new Role();
        staff.setRole("STAFF");
        Role customer = new Role();
        customer.setRole("CUSTOMER");

        if (roleRepository.count() == 0) {
            roleRepository.saveAll(List.of(defaultRole, admin, staff, customer));
        }

        if (userRepository.count() == 0) {
            User userAdmin = new User();
            userAdmin.setUsername("admin");
            userAdmin.setPassword("pwd@123");
            userAdmin.setIsEnable(true);
            userAdmin.setRoles(List.of(defaultRole, admin));

//            User userStaff = new User();
//            userStaff.setUsername("staff");
//            userStaff.setPassword("pwd@123");
//            userStaff.setIsEnable(true);
//            userStaff.setRoles(List.of(defaultRole, staff));
//
//            User userCustomer = new User();
//            userCustomer.setUsername("customer");
//            userCustomer.setPassword("pwd@123");
//            userCustomer.setIsEnable(true);
//            userCustomer.setRoles(List.of(defaultRole, customer));

            userRepository.saveAll(List.of(userAdmin));
        }

    }
}
