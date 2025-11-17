package io.github.samuel_pinheiro_c_lopes.medappointment.models;

import java.util.List;

import org.springframework.security.core.userdetails.UserDetails;

import jakarta.persistence.Column;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.OneToOne;

@Entity
public class User implements UserDetails {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	@Column(nullable = false)
	private String name;
	@Column(nullable = false)
	private String phone;
	@Column(unique = true, nullable = false)
	private String email;
	@Column(nullable = false)
	private String password;
	@ManyToMany
	private List<Role> roles;
	@OneToOne(optional = true)
	private Doctor doctor;
	@OneToOne(optional = true)
	private Patient patient;
	@Embedded
	private Address address;
	
	public User() { 
		super();
		this.address = new Address();
	}
	
	/*		List<Long> roles,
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
		String complement*/
	public User(
			String email,
			String password, 
			String name,
			String phone,
			List<Role> roles,
			String city,
			String district,
			String state,
			String postalCode,
			String avenue,
			String number,
			String complement
	) {
		this();
		this.email = email;
		this.password = password;
		this.name = name;
		this.phone = phone;
		this.roles = roles;
		this.address = new Address(
				postalCode, 
				avenue, 
				complement, 
				number, 
				city, 
				district, 
				state
		);
	}
	
	@Override
	public String getUsername() {
		return this.getEmail();
	}

	@Override
	public List<Role> getAuthorities() {
		return this.getRoles();
	}
	
	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getPhone() {
		return phone;
	}

	public void setPhone(String phone) {
		this.phone = phone;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public List<Role> getRoles() {
		return roles;
	}

	public void setRoles(List<Role> roles) {
		this.roles = roles;
	}

	public Doctor getDoctor() {
		return doctor;
	}

	public void setDoctor(Doctor doctor) {
		this.doctor = doctor;
	}

	public Patient getPatient() {
		return patient;
	}

	public void setPatient(Patient patient) {
		this.patient = patient;
	}

	public Address getAddress() {
		return address;
	}

	public void setAddress(Address address) {
		this.address = address;
	}
	
	public void setAddress(
			String postalCode, 
			String avenue, 
			String complement, 
			String number, 
			String city, 
			String district, 
			String state
	) {
		this.address = new Address(postalCode, avenue, complement, number, city, district, state);
	}
}
