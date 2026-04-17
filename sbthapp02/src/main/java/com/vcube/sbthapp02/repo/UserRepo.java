package com.vcube.sbthapp02.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.vcube.sbthapp02.model.User;

@Repository
public interface UserRepo extends JpaRepository<User,Integer> {
User findUserByUsernameAndPassword(String username,String password);
}
