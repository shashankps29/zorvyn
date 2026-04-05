package com.backend.zorvyn.repo;
import com.backend.zorvyn.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepo extends JpaRepository<User, Long> {

}