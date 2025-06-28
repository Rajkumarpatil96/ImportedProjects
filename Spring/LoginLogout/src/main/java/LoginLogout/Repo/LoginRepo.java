package LoginLogout.Repo;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import LoginLogout.Controller.Login;

@Repository
public interface LoginRepo extends  MongoRepository<Login, Long>{
   // Login findByUserId(Long id);

}
