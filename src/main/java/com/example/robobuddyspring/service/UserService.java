package com.example.robobuddyspring.service;


import com.example.robobuddyspring.model.Recurrence;
import com.example.robobuddyspring.model.Robot;
import com.example.robobuddyspring.model.Task;
import com.example.robobuddyspring.model.User;
import com.example.robobuddyspring.model.UserDto;
import com.example.robobuddyspring.repository.RobotRepository;
import com.example.robobuddyspring.repository.TaskRepository;
import com.example.robobuddyspring.repository.UserRepository;
import com.example.robobuddyspring.util.IdUtil;
import com.example.robobuddyspring.util.PasswordUtil;
import org.springframework.stereotype.Service;

import java.time.LocalTime;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final RobotRepository robotRepository;

    public UserService(UserRepository userRepository, TaskRepository taskRepository, RobotRepository robotRepository) {
        this.userRepository = userRepository;
        this.robotRepository = robotRepository;

    }

    public User createUser(UserDto userdto) {


       User user = new User(IdUtil.uuid(), userdto.getUsername(),
            PasswordUtil.hash(userdto.getPassword()));
    Robot robot = new Robot(IdUtil.uuid(), "Robo");
    user.setRobot(robot);
    User saved = userRepository.save(user);
    robotRepository.save(saved.getUserid(), robot);
    return saved;
    
    }

    public User login(String username, String rawPassword) {
        User user = userRepository.findByUsername(username);
        if (user == null) return null;

        if (!PasswordUtil.matches(rawPassword, user.getPasswordHash())) {
            return null;
        }
        return user;
    }



}
