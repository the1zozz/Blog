package springBoot.study.blog.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import springBoot.study.blog.enums.UserRole;
import springBoot.study.blog.models.Role;
import springBoot.study.blog.repository.RoleRepository;

@Component
public class DataInitializer implements CommandLineRunner {
    private final RoleRepository roleRepository;

    public DataInitializer(RoleRepository roleRepository) {
        this.roleRepository = roleRepository;
    }

    @Override
    public void run(String... args) {
        // Initialize roles
        if (roleRepository.count() == 0) {
            Role userRole = new Role().setName(UserRole.USER);
            Role compRole = new Role().setName(UserRole.ADMIN);

            roleRepository.save(userRole);
            roleRepository.save(compRole);

            System.out.println("Roles initialized successfully");
        }
    }
}