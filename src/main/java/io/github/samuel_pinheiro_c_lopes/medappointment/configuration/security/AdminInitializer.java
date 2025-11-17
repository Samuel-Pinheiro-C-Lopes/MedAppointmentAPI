package io.github.samuel_pinheiro_c_lopes.medappointment.configuration.security;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import io.github.samuel_pinheiro_c_lopes.medappointment.dtos.RoleRequestDTO;
import io.github.samuel_pinheiro_c_lopes.medappointment.dtos.UserRequestDTO;
import io.github.samuel_pinheiro_c_lopes.medappointment.models.Role;
import io.github.samuel_pinheiro_c_lopes.medappointment.services.RoleService;
import io.github.samuel_pinheiro_c_lopes.medappointment.services.UserService;

@Component
public class AdminInitializer implements CommandLineRunner {
	@Value("${app.security.users.admin.username}")
	private String adminUsername;
	@Value("${app.security.users.admin.password}")
	private String adminPassword;
	@Value("${app.security.roles.admin}")
	private String adminRole;
	
	private final UserService userService;
	private final RoleService roleService;
	
	@Autowired
	public AdminInitializer(final UserService userService, final RoleService roleService) {
		this.userService = userService;
		this.roleService = roleService;
	}
	
	@Override
	public void run(String... args) throws Exception {
		final Role role = this.roleService.save(new RoleRequestDTO(this.adminRole));
		
		this.userService.save(new UserRequestDTO(
				this.adminUsername,
				this.adminPassword,
				"",
				"",
				List.of(role.getId()),
				"",
				"",
				"",
				"",
				"",
				"",
				""
		));
	}

}
