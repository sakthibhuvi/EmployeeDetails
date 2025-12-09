package SakthiSpring.Employeedetails.JwtFilter;

import java.io.IOException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import SakthiSpring.Employeedetails.CustomerService.CustomService;
import SakthiSpring.Employeedetails.security.JwtUtil;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class JwtFilter  extends OncePerRequestFilter {
	@Autowired
	private JwtUtil jwtutil;
	@Autowired
	private CustomService customservice;

	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
			throws ServletException, IOException {
	String authreader=request.getHeader("Authorization");
	if(authreader==null || !authreader.startsWith("Bearer ")) {
		filterChain.doFilter(request, response);
		return;
	}
	String token=authreader.substring(7);
	try {
		String username=jwtutil.Extractname(token);
		if(username!=null && SecurityContextHolder.getContext().getAuthentication()==null) {
			UserDetails userdetails=customservice.loadUserByUsername(username);
			if(jwtutil.Validusername(token, userdetails)) {
UsernamePasswordAuthenticationToken authenticationtoken=
new UsernamePasswordAuthenticationToken(userdetails.getUsername(),
		userdetails.getPassword(),userdetails.getAuthorities());
				authenticationtoken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
				SecurityContextHolder.getContext().setAuthentication(authenticationtoken);
			}
		}
		
	} catch (Exception e) {
		response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
		return;
	}
		filterChain.doFilter(request, response);
	}
	

}
