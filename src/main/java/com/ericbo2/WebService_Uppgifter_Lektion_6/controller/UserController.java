package com.ericbo2.WebService_Uppgifter_Lektion_6.controller;

import com.ericbo2.WebService_Uppgifter_Lektion_6.model.CustomUser;
import com.ericbo2.WebService_Uppgifter_Lektion_6.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/v1/student")
public class UserController {

    @Autowired
    UserRepository userRepository;

    @GetMapping()
    public ResponseEntity<List<CustomUser>> getAllUsers(@RequestParam() String username) {

        return ResponseEntity.ok(userRepository.findByUsername(username));
    }

    @PostMapping
    public ResponseEntity<CustomUser> postUser(@RequestBody CustomUser customUser) {
        if (customUser.getUsername() == null && customUser.getPassword() == null) {
            //id autogenerate och lämnar det så för säkerhet
            return ResponseEntity.badRequest().body(customUser);
        }


        return ResponseEntity.status(HttpStatus.CREATED).body(userRepository.save(customUser));

    }
}
