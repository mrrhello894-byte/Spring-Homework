package kh.edu.istad.restapi.repository;

import kh.edu.istad.restapi.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface UserRepository extends JpaRepository<User, UUID> {
    Optional<User> findByUsername (String username);
    Optional<User> findByUsernameAndIsActive (String username, Boolean isActive);
    //    List<User>
    List<User> findByIsActive (Boolean isActive);
    Boolean existsByUsername (String username);
    //    JPQL
    @Query(
            value = """
    SELECT EXISTS(
    SELECT u.id, u.username
    FROM User AS u
    WHERE u.username = ?1
    )""", nativeQuery = false)
//    SQL Query
//    )@Query(
//    value = """
//    SELECT EXISTS(
//    SELECT *
//    FROM m2_users
//    WHERE username = ?1
//    )""", nativeQuery = true
//    )
    Boolean checkByUsername(String username);
}
