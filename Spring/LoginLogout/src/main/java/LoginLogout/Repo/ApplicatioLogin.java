package LoginLogout.Repo;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import LoginLogout.Controller.Application;
@Repository
public interface ApplicatioLogin extends MongoRepository<Application, Long> {
Application findByapplication(String name);
}
