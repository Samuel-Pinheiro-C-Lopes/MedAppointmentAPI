package io.github.samuel_pinheiro_c_lopes.medappointment.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import io.github.samuel_pinheiro_c_lopes.medappointment.models.Appointment;

public interface AppointmentRepository extends JpaRepository<Appointment, Long> {

}
