package com.vcube.sbthapp02.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import com.vcube.sbthapp02.model.User;
import com.vcube.sbthapp02.service.UserService;

@Controller
public class UserController {
@Autowired 
UserService userservice;

@GetMapping("/")
String home() {
	return "home";
}
@GetMapping("/login1")
String login() {
	return "login";
}

@GetMapping("/add")
String addUser(Model model) {
	model.addAttribute("user",new User());
	return "add-user";
}

@PostMapping("/save")
String saveUser(@ModelAttribute User user) {
	userservice.insertUser(user);
	return "redirect:/users";
}

@GetMapping("/users")
String getAllUser(Model model) {
	model.addAttribute("users",userservice.getAllUsers());
	return "users";
}

@PostMapping("/login")
String login(@RequestParam String username,@RequestParam String password, Model model){
	User user=userservice.getUserByUsernameAndPassword(username, password);
	if(user!=null) {
		return "redirect:/users";
	}
	model.addAttribute("error","Invalid Credentials");
	return "login";
}

@GetMapping("/delete")
public String deleteUser(@RequestParam int uid) {
	userservice.deleteUserById(uid);
	return "redirect:/users";
}

@GetMapping("/edit")
public String editUser(@RequestParam int uid,Model model) {
	User user=userservice.getUserById(uid);
	model.addAttribute("user",user);
	return "add-user";
}
}
