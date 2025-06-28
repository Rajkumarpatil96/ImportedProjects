package LoginLogout.service;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import LoginLogout.Controller.Application;
import LoginLogout.Controller.Login;
import LoginLogout.Repo.ApplicatioLogin;
import LoginLogout.Repo.LoginRepo;

@Service
public class LoginServices {

	@Autowired
	LoginRepo repo;

	@Autowired
	ApplicatioLogin login;

	public void add(Login log) {
		repo.save(log);
	}

	public void logout(Login log) {
		repo.save(log);
	}

	public List<Login> getAll() {
		return repo.findAll();
	}

	public Login update(Login log) {
		Login login = repo.findById(log.get_id()).get();
		System.out.println(login);
		log.setStartTime(login.getStartTime());
		log.set_id(login.get_id());
		log.setUsername(login.getUsername());
		return repo.save(log);
	}
public Application Appupdate(Application app) {
	Application apps=login.findByapplication(app.getApplication());
	
	app.setApplication(apps.getApplication());
	app.setStartTime(apps.getStartTime());
	
	return login.save(app);
}
	

	public void loginApp(Application app, Long id) {
		List<Login> logins = repo.findAll();

		Login currentLoginUser = null;

		for (Login eachLogin : logins) {
			if (eachLogin.get_id()
					== id) {
				currentLoginUser = eachLogin;
			}
		}

		List<Application> apps = null;

		if (currentLoginUser != null) {
			apps = logins.get(logins.indexOf(currentLoginUser)).getApplications();
		}

		if (apps != null) {
			app.setStartTime(new Date());
			apps.add(app);
		} else {
			apps = new ArrayList<>();
			app.setStartTime(new Date());
			apps.add(app);
			currentLoginUser.setApplications(apps);
		}

		repo.save(currentLoginUser);
	}

	public Login getById(Long id) {
		return repo.findById(id).get();
//		return repo.findByUserId(id);
	}

	public void delete(Long id) {
		repo.deleteById(id);
	}

}
