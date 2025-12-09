package SakthiSpring.Employeedetails.UserController;


import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.HttpClientErrorException.Unauthorized;

import SakthiSpring.Employeedetails.UserEntity.UserEntity;
import SakthiSpring.Employeedetails.security.JwtUtil;

@RestController
@RequestMapping("/auth")
public class AuthController {
	
	@Autowired
	private JwtUtil jwtUtil;
	@Autowired
	private AuthenticationManager authenticationmanager;
	
@PostMapping("/login")
	public  ResponseEntity<Map<String, String>> Login(@RequestBody UserEntity user ) {
		
	try {	
Authentication authentication=authenticationmanager.authenticate(new UsernamePasswordAuthenticationToken
		(user.getUsername(),user.getPassword()));
UserDetails userdetails=(UserDetails) authentication.getPrincipal();
String token=jwtUtil.genarateToken(userdetails);
return ResponseEntity.ok(Map.of("token",token));
	}
	catch(Exception e){
		return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(Map.of("error","invalid"));
		
	}
	}
}
