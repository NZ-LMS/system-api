package com.nozomi.system_api;

import com.nozomi.system_api.service.ApplicationUserRoleService;
import com.nozomi.system_api.service.ApplicationUserService;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@RequiredArgsConstructor
public class SystemApiApplication implements CommandLineRunner {
	private final ApplicationUserService applicationUserService;
	private final ApplicationUserRoleService applicationUserRoleService;

	public static void main(String[] args) {
		SpringApplication.run(SystemApiApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		applicationUserRoleService.initializeRoles();
		applicationUserService.initializeAdmin();
	}
}
