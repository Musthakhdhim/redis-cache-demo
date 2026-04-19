package com.cache.cache_demo.service;

import com.cache.cache_demo.model.User;
import com.cache.cache_demo.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    @Cacheable(cacheNames = "users",key = "#id")
    public User findUserById(Integer id){
        return userRepository.findById(id).orElse(null);
    }


    @CachePut(cacheNames = "users",key = "#id")
    public User updateUserById(Integer id, User user) {
        User user1=userRepository.findById(id).orElse(null);

        if(user1!=null){
            user1.setName(user.getName());
            user1.setLocation(user.getLocation());

            userRepository.save(user1);
        }

        return user1;

    }
}
