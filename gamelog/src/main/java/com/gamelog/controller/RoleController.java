package com.gamelog.controller;

import com.gamelog.entity.Role;
import com.gamelog.repository.RoleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class RoleController {
    @Autowired
    private RoleRepository roleRepository;

    @PostMapping("/admin/createRole")
    public ResponseEntity<String> createRole(@RequestBody String roleName){
        roleRepository.save(new Role(roleName));
        return ResponseEntity.ok("Role created");
    }
}
