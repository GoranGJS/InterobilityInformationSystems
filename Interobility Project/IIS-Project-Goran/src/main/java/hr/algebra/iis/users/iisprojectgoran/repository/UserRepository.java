package hr.algebra.iis.users.iisprojectgoran.repository;

import hr.algebra.iis.users.iisprojectgoran.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User, Integer> {
}
