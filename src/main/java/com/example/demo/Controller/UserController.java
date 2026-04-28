package com.example.demo.Controller;

import com.example.demo.DTO.UserDto;
import com.example.demo.Service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/user")
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping("/create")
    public ResponseEntity<UserDto> createUser(@RequestBody UserDto userDto) {
        UserDto result = userService.createUser(userDto);
        return ResponseEntity.ok(result);
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserDto> getUserById(@PathVariable Long id){
        UserDto userDto = userService.getUser(id);
//        return ResponseEntity.ok(userDto);
        return new ResponseEntity<>(userDto, HttpStatus.OK);
    }

    @GetMapping("/email")
    public ResponseEntity<UserDto> findByEmail(@RequestParam String email){
        return ResponseEntity.ok(userService.getUserByEmail(email));
    }

    @GetMapping("/getusers")
    public ResponseEntity<Page<UserDto>> getAllUsers(@RequestParam (defaultValue  = "0") int page,
            @RequestParam (defaultValue = "2") int size,
            @RequestParam (defaultValue = "id") String sortBy){
        Page<UserDto> users = userService.getAllUsers(page, size, sortBy);
        return ResponseEntity.ok(users);
    }
}
