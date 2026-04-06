package com.financeapp.financedashboard.controller;

import java.util.List;
import org.springframework.web.bind.annotation.*;
import lombok.RequiredArgsConstructor;

import com.financeapp.financedashboard.model.Role;
import com.financeapp.financedashboard.model.User;
import com.financeapp.financedashboard.security.RoleBasedAccess;
import com.financeapp.financedashboard.service.UserService;


@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService service;

    @PostMapping
public User create(@RequestBody User user,
                   @RequestParam Role role) {

    // role = who is making the request (ADMIN)
    RoleBasedAccess.checkAdmin(role);

    return service.createUser(user);
}

    @GetMapping
    public List<User> getAll() {
        return service.getAllUsers();
    }
}