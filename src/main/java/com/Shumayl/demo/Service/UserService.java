package com.Shumayl.demo.Service;


import com.Shumayl.demo.Entity.User;
import com.Shumayl.demo.Entity.UserResponse;
import com.Shumayl.demo.Exception.ResourceNotFoundException;
import com.Shumayl.demo.Repository.UserRepository;
import com.Shumayl.demo.UserMapper;
import lombok.RequiredArgsConstructor;
import org.mapstruct.factory.Mappers;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    private final String CACHE_NAME = "User";

    @Cacheable(cacheNames = CACHE_NAME, key = "#id")
    public UserResponse getbyId(int id){

        UserMapper mapper = Mappers.getMapper(UserMapper.class);
        User user = userRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("No user found with id " + id));
        UserResponse userResponse = mapper.mapUsertoUserResponse(user);
        return userResponse;
    }
    public List<UserResponse> getAll(){
        UserMapper mapper = Mappers.getMapper(UserMapper.class);
        List<User> all = userRepository.findAll();
        List<UserResponse> list = all.stream().map(u -> mapper.mapUsertoUserResponse(u)).toList();
        return list;
    }

    @CachePut(cacheNames = CACHE_NAME, key = "#result.id")
    public User createUser(User user){
        User save = userRepository.save(user);
        System.out.println("the user is saved");
        return user;
    }
    @CachePut(cacheNames = CACHE_NAME, key = "#id")
    public UserResponse updateUser(int id,UserResponse user){

        UserMapper mapper = Mappers.getMapper(UserMapper.class);
        User user1 = userRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Bhai nahi mil raha with the id " + id));

        user1.setAge(user.getAge());
        user1.setName(user.getUsername());
        user1.setId(user1.getId());


        UserResponse userResponse = mapper.mapUsertoUserResponse(user1);

        return userResponse;
    }
    @CacheEvict(cacheNames = CACHE_NAME , key = "#id")
    public void deleteById(int id){
        User user = userRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("user not found with emp id" + id));

        if(user == null){
            throw new RuntimeException("User doesn't exists ");
        }

        userRepository.deleteById(id);
    }

}
