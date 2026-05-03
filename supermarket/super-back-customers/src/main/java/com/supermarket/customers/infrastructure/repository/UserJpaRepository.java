package com.supermarket.customers.infrastructure.repository;

import com.supermarket.customers.infrastructure.entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.Instant;
import java.util.Optional;

public interface UserJpaRepository extends JpaRepository<UserEntity,Long> {

    Optional<UserEntity> findByUserName(String userName);

    @Modifying
    @Query("""
   update UserEntity u
      set u.failedAttemps = coalesce(u.failedAttemps, 0) + 1
    where u.userName = :userName
""")
    int incrementFailedAttempts(@Param("userName") String userName);

    @Modifying
    @Query("""
   update UserEntity u
      set u.locked = true,
          u.lockUntil = :lockUntil
    where u.userName = :userName
      and coalesce(u.failedAttemps, 0) >= :maxAttempts
""")
    int lockIfThresholdReached(@Param("userName") String userName,
                               @Param("maxAttempts") int maxAttempts,
                               @Param("lockUntil") Instant lockUntil);

    @Modifying
    @Query("""
   update UserEntity u
      set u.failedAttemps = 0,
          u.locked = false,
          u.lockUntil = null,
          u.lastLoginAt = :now
    where u.userName = :userName
""")
    int resetSecurityStateOnSuccess(@Param("userName") String userName,
                                    @Param("now") Instant now);
}
