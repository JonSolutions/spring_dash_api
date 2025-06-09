package com.josef.dash_apis.jwtAuth.repositories;

import com.josef.dash_apis.jwtAuth.models.TokenModel;
import com.josef.dash_apis.models.CustomerModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TokenRepository extends JpaRepository<TokenModel, Long> {
TokenModel findByUser(CustomerModel user);
    @Query("""
    SELECT t FROM TokenModel t
    WHERE t.user.customerId = :user_id AND (t.isExpired = false AND t.isRevoked = false)
""")
    List<TokenModel> findAllValidTokensByUser(@Param("user_id") Long id);

TokenModel findByToken(String token);
}
