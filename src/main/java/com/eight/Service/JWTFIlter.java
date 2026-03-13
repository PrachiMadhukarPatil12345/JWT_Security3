package com.eight.Service;


import java.io.IOException;

import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;

import com.eight.Service.CustomWorkerDetailsService;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Service;
import org.springframework.web.filter.OncePerRequestFilter;
import com.eight.Service.CustomWorkerDetailsService;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Service
public class JWTFIlter extends OncePerRequestFilter
{

	private final JWTUtil jwtService;
	private final CustomWorkerDetailsService workerDetailsService;

	public JWTFIlter(JWTUtil jwtService, CustomWorkerDetailsService workerDetailsService) {
		this.jwtService = jwtService;
		this.workerDetailsService = workerDetailsService;
	}

	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
			throws ServletException, IOException {

		final String authHeader = request.getHeader("Authorization");

		// 1️⃣ No token → continue
		if (authHeader == null || !authHeader.startsWith("Bearer ")) {
			filterChain.doFilter(request, response);
			return;
		}

		// 2️⃣ Extract token
		String token = authHeader.substring(7);
		if (!jwtService.validateToken(token)) {
			response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
			return;
		}

		// 4️⃣ Extract username
		String username = jwtService.extractUsername(token);

		// 5️⃣ Set authentication only if not already set
		if (username != null && SecurityContextHolder.getContext().getAuthentication() == null)
		{

			UserDetails userDetails = workerDetailsService.loadUserByUsername(username);

			UsernamePasswordAuthenticationToken authToken = new UsernamePasswordAuthenticationToken(userDetails, null,
					userDetails.getAuthorities());

			authToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));

			SecurityContextHolder.getContext().setAuthentication(authToken);
		}

		// 6️⃣ Continue filter chain
		filterChain.doFilter(request, response);
	}

}

