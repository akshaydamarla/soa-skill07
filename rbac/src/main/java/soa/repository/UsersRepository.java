package soa.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import soa.model.Users;

public interface UsersRepository extends JpaRepository<Users, Long>{
	
	@Query("select U from Users U where U.username=:uname and U.password=:pwd")
	public Users validateCredentials(@Param("uname") String uname, @Param("pwd") String pwd);

}
