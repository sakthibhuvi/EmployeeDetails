package SakthiSpring.Employeedetails.security;

import java.util.Date;

import javax.crypto.SecretKey;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import io.jsonwebtoken.Jwts;

import io.jsonwebtoken.security.Keys;
@Component
public class JwtUtil {
	private static final String SECRET_KEY_STRING="8ESPrYQhKgDeubokqOSK8pDzW0sZOlFF";
	private final SecretKey SECRET_KEY=Keys.hmacShaKeyFor(SECRET_KEY_STRING.getBytes());
	
	public String genarateToken(UserDetails userdetails) {
		return Jwts.builder()
				.subject(userdetails.getUsername()).issuedAt(new Date())
				.expiration(new Date(System.currentTimeMillis()+1000*60*60)).signWith(SECRET_KEY,Jwts.SIG.HS256).compact();	}
	
	public boolean Validusername(String token,UserDetails userdetails) {
		return Extractname(token).equals(userdetails.getUsername());
		
	}
	public String Extractname(String token) {
		return Jwts.parser().verifyWith(SECRET_KEY).build().parseSignedClaims(token).getPayload().getSubject();
		
	}

}
