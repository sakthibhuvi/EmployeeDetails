package SakthiSpring.Employeedetails.UserController;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.service.annotation.GetExchange;

@Controller
@ResponseBody
public class HomeController {

	
	@GetMapping
		public String getHomepage() {
			return "welcome to  home page ";
		
	}
	@GetMapping("/dashboard")
	public String getlogin() {
		return" you has been loginned successfully";
	}
	
}
