package hr.algebra.iis.users.iisprojectgoran.repository;

import hr.algebra.iis.users.iisprojectgoran.model.RefreshToken;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface RefreshTokenRepository extends CrudRepository<RefreshToken, Integer> {
    Optional<RefreshToken> findByToken(String token);

    Optional<RefreshToken> findByAccountInfo_Name(String name);

    void deleteByToken(String token);
}
