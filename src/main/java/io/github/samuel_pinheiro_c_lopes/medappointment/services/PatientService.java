package io.github.samuel_pinheiro_c_lopes.medappointment.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import io.github.samuel_pinheiro_c_lopes.medappointment.repositories.PatientRepository;

@Service
public class PatientService {
	private final PatientRepository patientRepository;
	//private final UserRepository userRepository;
	
	@Autowired
	public PatientService(final PatientRepository patientRepository) {
		this.patientRepository = patientRepository;
	}
	
}
