package com.vcube.sbthapp02.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.vcube.sbthapp02.model.User;
import com.vcube.sbthapp02.repo.UserRepo;

@Service
public class UserService {
@Autowired
UserRepo userrepo;

public User getUserByUsernameAndPassword(String username,String password) {
	return userrepo.findUserByUsernameAndPassword(username, password);
}

//insert details
public User insertUser(User user) {
	return userrepo.save(user);
}

//get all detatils of user
public List<User> getAllUsers(){
	return userrepo.findAll();
}

//get details by id
public User getUserById(int uid) {
	return userrepo.findById(uid).orElse(null);
}


//delete
public void deleteUserById(int uid) {
	userrepo.deleteById(uid);
}

}
