package SakthiSpring.Employeedetails.CustomerService;

import java.util.Collection;
import java.util.Collections;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Component;

import SakthiSpring.Employeedetails.Repository.Repository;
import SakthiSpring.Employeedetails.UserEntity.UserEntity;

@Component
public class CustomService  implements UserDetailsService{

	@Autowired
	private Repository repo;
	
	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		// TODO Auto-generated method stub
		
		
		UserEntity user=repo.findByUsername(username).orElseThrow(()->new UsernameNotFoundException("user not found"));
		return new User(user.getUsername(),user.getPassword(),Collections.singleton(new SimpleGrantedAuthority("role")));
	}

}
