package SakthiSpring.Employeedetails.ResourceNotFound;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(value = HttpStatus.NOT_FOUND)
public class ResorceNotFound  extends RuntimeException{

	public ResorceNotFound( String message) {
		super(message);
	}
	

}
