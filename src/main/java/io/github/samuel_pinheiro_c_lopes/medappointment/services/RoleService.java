package io.github.samuel_pinheiro_c_lopes.medappointment.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import io.github.samuel_pinheiro_c_lopes.medappointment.dtos.RoleRequestDTO;
import io.github.samuel_pinheiro_c_lopes.medappointment.models.Role;
import io.github.samuel_pinheiro_c_lopes.medappointment.repositories.RoleRepository;

@Service
public class RoleService {
	private final RoleRepository roleRepository;
	
	@Autowired
	public RoleService(final RoleRepository roleRepository) {
		this.roleRepository = roleRepository;
	}
	
	public Role save(final RoleRequestDTO roleRequest) {
		return this.roleRepository.save(new Role(roleRequest.name()));
	}
}
