package LoginLogout.Controller;

import java.util.Date;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import LoginLogout.Repo.ApplicatioLogin;
import LoginLogout.service.LoginServices;

@RestController
public class AppController {
	Login logg = new Login();
	Application appl = new Application();

	@Autowired
	LoginServices service;
	@Autowired
	ApplicatioLogin ap;

	@PostMapping("/appl/{id}")
	public void application(@RequestBody Application app, @PathVariable("id") Long id) {
//		appl.setApplication(app.getApplication());
		appl.setStartTime(new Date());
		service.loginApp(app, id);
//		service.applogin(appl);
	}
	
	@PutMapping("/appupdate/{name}")
	public Application updateApp(@PathVariable String name, @RequestBody Application aps) {
		Application apps=ap.findByapplication(aps.getApplication());
		System.out.println(apps);
		apps.setEndTime(new Date());
		return service.Appupdate(apps);
		
	}

}
