package hr.algebra.iis.users.iisprojectgoran.repository;

import hr.algebra.iis.users.iisprojectgoran.model.Account;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface AccountRepository extends JpaRepository<Account, Long> {
    Optional<Account> findByName(String name);

    Optional<Account> findByEmail(String email);
}
