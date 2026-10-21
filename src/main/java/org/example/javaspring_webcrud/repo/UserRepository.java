package org.example.javaspring_webcrud.repo;

import org.example.javaspring_webcrud.models.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface UserRepository extends JpaRepository<User,Integer>{
    List<User> findByName(String name);

}
