package io.github.samuel_pinheiro_c_lopes.medappointment.dtos;

import java.util.List;

import io.github.samuel_pinheiro_c_lopes.medappointment.models.Role;
import io.github.samuel_pinheiro_c_lopes.medappointment.models.User;
import jakarta.validation.constraints.NotBlank;

public record UserRequestDTO(
		@NotBlank
		String email,
		@NotBlank
		String password, 
		@NotBlank
		String name,
		@NotBlank
		String phone,
		List<Long> roles,
		@NotBlank
		String city,
		@NotBlank
		String district,
		@NotBlank
		String state, 
		@NotBlank
		String postalCode,
		@NotBlank
		String avenue,
		String number,
		String complement
){
	public User toUser() {
		return new User(
				email(), 
				password(), 
				name(), 
				phone(),
				roles()
					.stream()
					.map(Role::new)
					.toList(),
				city(),
				district(),
				state(), 
				postalCode(),
				avenue(),
				number(),
				complement()
		);
	}
}
