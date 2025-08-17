package com.example.ex.service;

import com.cloudinary.Cloudinary;
import com.example.ex.model.User;
import com.example.ex.repo.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
public class UserService {
    private final UserRepository userRepository;
    private final Cloudinary cloudinaryService;

    public UserService(UserRepository userRepository, Cloudinary cloudinaryService) {
        this.userRepository = userRepository;
        this.cloudinaryService = cloudinaryService;
    }

    public boolean register(User user, MultipartFile avatarFile) {
        if (userRepository.findByEmail(user.getEmail()) != null) {
            return false; // email đã tồn tại
        }
        String avatarUrl = cloudinaryService.uploadImage(avatarFile);
        user.setAvatar(avatarUrl);
        userRepository.save(user);
        return true;
    }

    public User login(String email, String password) {
        User user = userRepository.findByEmail(email);
        if (user != null && user.getPassword().equals(password)) {
            return user;
        }
        return null;
    }
    public UserService(UserRepository userRepository, Cloudinary cloudinaryService) {
        this.userRepository = userRepository;
        this.cloudinaryService = cloudinaryService;
    }

    public User findUserByEmail(String email) {
        return userRepository.findByEmail(email);
    }

    public void updateUser(User user, MultipartFile avatarFile) {
        if (!avatarFile.isEmpty()) {
            String avatarUrl = cloudinaryService.uploadImage(avatarFile);
            user.setAvatar(avatarUrl);
        }
        userRepository.save(user);
    }

    public void addFriend(User user, User friend) {
        user.getFriends().add(friend);
        userRepository.save(user);
    }
}
