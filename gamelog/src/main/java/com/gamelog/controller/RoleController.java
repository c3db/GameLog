package com.gamelog.controller;

import com.gamelog.entity.Role;
import com.gamelog.exception.GenericNotFoundException;
import com.gamelog.repository.RoleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;
import java.util.Optional;

@RestController
public class RoleController {
    @Autowired
    private RoleRepository roleRepository;

    @PostMapping("/admin/roles")
    public ResponseEntity<?> createRole(@RequestBody String roleName){
        Role role = roleRepository.save(new Role(roleName));

        URI location = UriComponentsBuilder.fromUriString("/api/roles/{roleId}").build(role.getId());

        return ResponseEntity.created(location).build();
    }

    @GetMapping("api/roles/{roleId}")
    public Role getRole(@PathVariable Long roleId){
        Optional<Role> roleOptional = roleRepository.findById(roleId);
        if(roleOptional.isEmpty()){
            throw new GenericNotFoundException("Role not found.");
        }

        return roleOptional.get();
    }
}
