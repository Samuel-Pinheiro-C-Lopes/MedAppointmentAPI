package io.github.samuel_pinheiro_c_lopes.medappointment.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import io.github.samuel_pinheiro_c_lopes.medappointment.dtos.UserRequestDTO;
import io.github.samuel_pinheiro_c_lopes.medappointment.dtos.UserResponseDTO;
import io.github.samuel_pinheiro_c_lopes.medappointment.models.Role;
import io.github.samuel_pinheiro_c_lopes.medappointment.models.User;
import io.github.samuel_pinheiro_c_lopes.medappointment.repositories.UserRepository;

@Service
public class UserService {
	private final UserRepository userRepository;
	private final PasswordEncoder passwordEncoder;

	@Autowired
	public UserService(final UserRepository userRepository, final PasswordEncoder passwordEncoder) {
		this.userRepository = userRepository;
		this.passwordEncoder = passwordEncoder;
	}
	
	public UserResponseDTO save(final UserRequestDTO userRequest) {
		final User user = userRequest.toUser();
		user.setPassword(passwordEncoder.encode(user.getPassword()));
		return new UserResponseDTO(this.userRepository.save(user));
	}
	
	public List<UserResponseDTO> findAll() {
		return this.userRepository.findAll()
				.stream()
				.map(u -> new UserResponseDTO(u))
				.toList();
	}
	
	public UserResponseDTO update(final Long id, final UserRequestDTO userRequest) {
		final User toBeUpdatedUser = this.userRepository.getReferenceById(id);
		
		toBeUpdatedUser.setEmail(userRequest.email());
		toBeUpdatedUser.setName(userRequest.name());
		toBeUpdatedUser.setPhone(userRequest.phone());
		toBeUpdatedUser.setPassword(userRequest.password());
		toBeUpdatedUser.setRoles(userRequest.roles().stream().map(r -> new Role(r)).toList());
		toBeUpdatedUser.setAddress(
				userRequest.postalCode(), 
				userRequest.avenue(), 
				userRequest.complement(),
				userRequest.number(),
				userRequest.city(),
				userRequest.district(),
				userRequest.state()
		);
		
		return new UserResponseDTO(this.userRepository.save(toBeUpdatedUser));
	}
	
	public void delete(final Long id) {
		this.userRepository.delete(this.userRepository.getReferenceById(id));
	}
}
