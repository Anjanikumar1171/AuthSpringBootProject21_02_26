package com.substring.auth.auth_app_backend.service;

import com.substring.auth.auth_app_backend.dtos.UserDto;
import com.substring.auth.auth_app_backend.entities.Provider;
import com.substring.auth.auth_app_backend.entities.User;
import com.substring.auth.auth_app_backend.exceptions.ResourceNotFoundException;
import com.substring.auth.auth_app_backend.helpers.UserHelpers;
import com.substring.auth.auth_app_backend.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final ModelMapper modelMapper;

    //Create user
    @Override
    @Transactional
    public UserDto createUser(UserDto userDto) {
        if(userDto.getEmail()==null || userDto.getEmail().isBlank()){
            throw new IllegalArgumentException("Email Is Must Required");
        }
        if(userRepository.existsByEmail(userDto.getEmail())){
            throw new IllegalArgumentException("Email Already Exists");
        }
         User user = modelMapper.map(userDto, User.class);
         user.setProvider(userDto.getProvider()!=null?userDto.getProvider(): Provider.LOCAL);
         User savedUser=userRepository.save(user);
        return modelMapper.map(savedUser, UserDto.class);
    }

    //get Single user
    @Override
    public UserDto getUserByEmail(String email) {
      userRepository.findByEmail(email).orElseThrow(() -> new ResourceNotFoundException("Email Not Found"));
        return modelMapper.map(userRepository.findByEmail(email), UserDto.class);
    }

    @Override
    public UserDto updateUser(UserDto userDto, String userId) {

        UUID uId=UserHelpers.parseUUID(userId);

        User user=userRepository.findById(uId).orElseThrow(() -> new ResourceNotFoundException("User Not Found"));
        if(userDto.getName()!=null)user.setName(userDto.getName());
        if(userDto.getProvider()!=null)user.setProvider(userDto.getProvider());
        if(userDto.getImage()!=null)user.setImage(userDto.getImage());
        if(userDto.getPassword()!=null)user.setPassword(userDto.getPassword());
        user.setEnable(userDto.isEnable());
        user.setUpdateAT(Instant.now());
        User updatedUser =  userRepository.save(user);
        return modelMapper.map(updatedUser, UserDto.class);
    }

    @Override
    public void deleteUser(String userId) {

        UUID uId=UserHelpers.parseUUID(userId);
        User user=userRepository.findById(uId).orElseThrow(() -> new ResourceNotFoundException("User Not Found On this Id"));
        userRepository.delete(user);


    }

    @Override
    @Transactional
    public Iterable<UserDto> getALlUser() {
        return userRepository.findAll()
                .stream()
                .map(user -> modelMapper.map(user, UserDto.class))
                .toList();
    }
}
