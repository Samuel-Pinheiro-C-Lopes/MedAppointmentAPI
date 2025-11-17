package io.github.samuel_pinheiro_c_lopes.medappointment.configuration.security;

import java.io.IOException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import io.github.samuel_pinheiro_c_lopes.medappointment.models.User;
import io.github.samuel_pinheiro_c_lopes.medappointment.repositories.UserRepository;
import io.github.samuel_pinheiro_c_lopes.medappointment.services.JWTokenService;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class SecurityFilter extends OncePerRequestFilter {
	private final String AUTHORIZATION_HEADER =  "Authorization";
	private final String AUTHORIZATION_PREFIX = "Bearer";
	
	private final JWTokenService jwtokenService;
	private final UserRepository userRepository;
	
	@Autowired
	public SecurityFilter(final JWTokenService jwtokenService, final UserRepository userRepository) {
		this.jwtokenService = jwtokenService;
		this.userRepository = userRepository;
	}
	
	@Override
	protected void doFilterInternal(
			final HttpServletRequest request, 
			final HttpServletResponse response, 
			final FilterChain filterChain
	) throws ServletException, IOException {
		final String rawToken = request.getHeader(AUTHORIZATION_HEADER);
		System.out.println("Raw token: " + rawToken);
		System.out.println("Request Method: " + request.getMethod());
		java.util.Enumeration<String> headerNames = request.getHeaderNames();
		if (headerNames != null) {
		    while (headerNames.hasMoreElements()) {
		        String name = headerNames.nextElement();
		        // Print all header names and their values
		        System.out.println("Header: " + name + " = " + request.getHeader(name));
		    }
		}
		
		final String token = this.retrieveToken(request);
		
		System.out.println("here: " + Boolean.valueOf(token == null).toString());
		System.out.println("Request: " + request.toString());
		System.out.println("Headers names: " + request.getHeaderNames());
		
		if (token != null)
			this.setContextAuthentication(token);
		
		filterChain.doFilter(request, response);
	}
	
	private void setContextAuthentication(final String token) {
		final String username = jwtokenService.getSubject(token);
		final User user = this.userRepository.findUserByEmail(username);
		final var authentication = new UsernamePasswordAuthenticationToken(user, null, user.getAuthorities());
		System.out.println(authentication.getAuthorities().toString());
		SecurityContextHolder.getContext().setAuthentication(authentication);
	}
	
	private String retrieveToken(final HttpServletRequest request) {
		final String token = request.getHeader(AUTHORIZATION_HEADER);
		
		if (token == null || token.isEmpty() || !token.startsWith(AUTHORIZATION_PREFIX) || token.length() < 7)
			return null;
		System.out.println("Token:" + token.substring(7));
		return token.substring(7);
	}
}
