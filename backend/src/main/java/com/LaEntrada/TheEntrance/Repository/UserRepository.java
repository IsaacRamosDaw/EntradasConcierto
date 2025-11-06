package com.LaEntrada.TheEntrance.Repository;
// Qué hace el jpaRepository
import com.LaEntrada.TheEntrance.Models.User;
import org.springframework.data.jpa.repository.JpaRepository;
// Qué hace el stereotype Repository
import org.springframework.stereotype.Repository;

// Qué hace el @Repository
@Repository
public interface UserRepository extends JpaRepository<User, Long> {
}
