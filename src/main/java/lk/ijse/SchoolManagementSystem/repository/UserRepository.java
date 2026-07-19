package lk.ijse.SchoolManagementSystem.repository;

import lk.ijse.SchoolManagementSystem.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByName(String username);

    Optional<User> findByNameAndPassword(String username, String password);

}