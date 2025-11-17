package io.github.samuel_pinheiro_c_lopes.medappointment.dtos;

import io.github.samuel_pinheiro_c_lopes.medappointment.models.User;

public record UserResponseDTO(String email, String name, String telephone) {
	public UserResponseDTO(final User user) {
		this(user.getEmail(), user.getName(), user.getPhone());
	}
}
