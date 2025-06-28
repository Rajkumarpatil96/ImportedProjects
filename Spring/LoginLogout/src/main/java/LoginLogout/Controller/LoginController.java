package LoginLogout.Controller;

import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import LoginLogout.service.LoginServices;

@RestController
@RequestMapping("/main")
public class LoginController {
	// LocalDateTime date = LocalDateTime.now();
	Login logg = new Login();
	Application appl = new Application();
	@Autowired
	LoginServices service;

	@PostMapping("/login")
	public void login(@RequestBody Login log) {
		logg.setStartTime(new Date());
		logg.setUsername(log.getUsername());
		logg.set_id(log.get_id());

		service.add(logg);
	}

	@GetMapping("/get/{id}")
	public Login getByid(@PathVariable("id") Long id) {
		return service.getById(id);
	}

	@GetMapping("/find")
	public List<Login> find() {
		return service.getAll();
	}

	@PutMapping("/update/{id}")
	public Login upd(@RequestBody Login log, @PathVariable("id") Long id) {

		Login logg1 = service.getById(id);
//	logg1.set_id(log.get_id());
//	logg1.setStartTime(log.getStartTime());
//	logg1.setUsername(log.getUsername());
		logg1.setEndTime(new Date());
		return service.update(logg1);
	}

	@DeleteMapping("/delete/{id}")
	public String delete(@PathVariable("id") Long id) {
		service.delete(id);
		return "Deleted Success";
	}
}
