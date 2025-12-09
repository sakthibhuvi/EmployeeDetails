package SakthiSpring.Employeedetails.UserController;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import SakthiSpring.Employeedetails.Repository.Repository;
import SakthiSpring.Employeedetails.ResourceNotFound.ResorceNotFound;
import SakthiSpring.Employeedetails.UserEntity.UserEntity;

@RestController
@RequestMapping
public class UserController {
	@Autowired
	private Repository repo;
	@Autowired
	private PasswordEncoder passwordEncoder;
	
	@GetMapping("api/user")
	public List<UserEntity> getUserlist(){
		return repo.findAll();
		
	}
	
	@PostMapping("api/user")
	public UserEntity addUser(@RequestBody UserEntity user) {
		user.setPassword(passwordEncoder.encode(user.getPassword()));
		return repo.save(user);
		
	}
	
	@GetMapping("api/user/{id}")
	public UserEntity getSingleUser(@PathVariable Integer id) {
		return repo.findById(id).orElseThrow(()->new ResorceNotFound("User not found" + id));
		
	}
	
	@PutMapping("api/user/{id}")
	public UserEntity updateuser(@PathVariable Integer id,@RequestBody UserEntity user) {
		UserEntity userdata=repo.findById(id).orElseThrow(()->new ResorceNotFound("User not found" + id));
		userdata.setName(user.getName());
		userdata.setEmail(user.getEmail());
		return repo.save(userdata);
	}
	@DeleteMapping("api/user/{id}")
	public ResponseEntity<?> deleteuser(@PathVariable Integer id) {
		UserEntity userdata=repo.findById(id).orElseThrow(()->new ResorceNotFound("User not found" + id));
		repo.delete(userdata);
		return ResponseEntity.ok().build();
		
	}
	
	

}
