package SakthiSpring.Familydetails.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import SakthiSpring.Familydetails.UserEntity.UserEntity;

public interface Repository  extends JpaRepository<UserEntity, Integer>{


 Optional<UserEntity> findByUsername(String username);
}
