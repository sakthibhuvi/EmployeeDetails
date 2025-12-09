package SakthiSpring.Employeedetails.UserEntity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="Familydetails")

public class UserEntity {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
int id;
	private String username;
	public String getUsername() {
		return username;
	}
	public void setUsername(String username) {
		this.username = username;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	private String password;
public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getEmail() {
		return email;
	}
	public UserEntity() {
		super();
	}
	public UserEntity(int id, String name, String email,String username,String password) {
		super();
		this.id = id;
		this.name = name;
		this.email = email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
String name;
String email;




}
