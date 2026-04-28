package com.example.demo.Service;

import ch.qos.logback.core.util.StringUtil;
import com.example.demo.DTO.UserDto;
import com.example.demo.Enity.User;
import com.example.demo.Exception.BadRequestException;
import com.example.demo.Exception.ResourceNotFoundException;
import com.example.demo.Mapper.UserMapper;
import com.example.demo.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService {

    @Autowired
    private  UserRepository userRepository;;

    @Autowired
    private UserMapper userMapper;

    public UserDto createUser(UserDto userDto){
        if(userDto == null ||  userDto.getName() == null || userDto.getName().isBlank() ||
                userDto.getEmail() == null || userDto.getEmail().isBlank()){
            throw new BadRequestException("Username or email cannot be empty");
        }

        User userSave = userRepository.save(userMapper.toEntity(userDto));

        return userMapper.toDto(userSave);
    }

    public UserDto getUser(Long id) {
        User user = userRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("User doesn't exixt"));

        return userMapper.toDto(user);
    }

    public UserDto getUserByEmail(String email){
        User user = userRepository.findByEmail(email).orElseThrow(()->new ResourceNotFoundException("User doesn't exixt"));
        return userMapper.toDto(user);
    }

    public Page<UserDto> getAllUsers(int page, int size, String sortBy){
        Pageable pageable = PageRequest.of(page, size, Sort.by(sortBy));
        Page<User> users = userRepository.findAll(pageable);
        return users.map(user-> userMapper.toDto(user));
    }
}
