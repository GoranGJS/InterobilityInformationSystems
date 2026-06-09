package hr.algebra.iis.users.iisprojectgoran.service;

import hr.algebra.iis.users.iisprojectgoran.model.RefreshToken;
import hr.algebra.iis.users.iisprojectgoran.repository.AccountRepository;
import hr.algebra.iis.users.iisprojectgoran.repository.RefreshTokenRepository;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.time.Instant;
import java.util.Optional;
import java.util.UUID;

@Service
@AllArgsConstructor
@Transactional
public class RefreshTokenService {

    private static final Duration REFRESH_TOKEN_VALIDITY = Duration.ofDays(7);

    private RefreshTokenRepository refreshTokenRepository;
    private AccountRepository accountRepository;

    public RefreshToken createRefreshToken(String username) {
        Optional<RefreshToken> existingRefreshToken = refreshTokenRepository.findByAccountInfo_Name(username);

        existingRefreshToken.ifPresent(refreshToken -> refreshTokenRepository.deleteByToken(refreshToken.getToken()));

        RefreshToken refreshToken = RefreshToken.builder()
                .accountInfo(accountRepository.findByName(username)
                        .orElseThrow(() -> new IllegalArgumentException("Account not found: " + username)))
                .token(UUID.randomUUID().toString())
                .expiryDate(Instant.now().plus(REFRESH_TOKEN_VALIDITY))
                .build();
        return refreshTokenRepository.save(refreshToken);
    }

    public void deleteRefreshToken(String token) {
        Optional<RefreshToken> refreshToken = refreshTokenRepository.findByToken(token);
        if (refreshToken.isPresent()) {
            refreshTokenRepository.delete(refreshToken.get());
        }
    }

    public Optional<RefreshToken> findByToken(String token) {
        return refreshTokenRepository.findByToken(token);
    }

    public RefreshToken verifyExpiration(RefreshToken token) {
        if (token.getExpiryDate().compareTo(Instant.now()) < 0) {
            refreshTokenRepository.delete(token);
            throw new IllegalStateException("Refresh token expired");
        }
        return token;
    }
}
