package io.github.samuel_pinheiro_c_lopes.medappointment.dtos;

import org.hibernate.validator.constraints.br.CPF;

import jakarta.persistence.Column;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

/*
 *     Nome

    E-mail

    Telefone

    CPF

    Endereço completo (logradouro, número, complemento, bairro, cidade, UF e CEP)
    
    	@Column(nullable = false)
	private String cep;
	@Column(nullable = true)
	private String complemento;
	@Column(nullable = true)
	private Integer numero;
	@Column(nullable = false)
	private String cidade;
	@Column(nullable = false)
	private String bairro;
	@Column(nullable = false)
	private String uf;
 * */
public record PatientRequestDTO(
		@NotBlank
		String name,
		@NotBlank
		@Email
		String email, 
		@NotBlank
		String telephone,
		@NotBlank
		@CPF
		String cpf,
		@NotBlank
		String cep,
		@NotBlank
		String bairro,
		@NotBlank
		String uf,
		@NotBlank
		String cidade, 
		String complemento
		) {

}
