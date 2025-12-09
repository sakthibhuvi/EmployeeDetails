package SakthiSpring.Employeedetails.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import SakthiSpring.Employeedetails.UserEntity.UserEntity;

public interface Repository  extends JpaRepository<UserEntity, Integer>{


 Optional<UserEntity> findByUsername(String username);
}
