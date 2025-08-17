package com.example.ex.controller;

import com.example.ex.model.User;
import com.example.ex.service.UserService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/auth")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/register")
    public String showRegisterForm(Model model) {
        model.addAttribute("user", new User());
        return "register";
    }

    @PostMapping("/register")
    public String register(@ModelAttribute("user") User user,
                           @RequestParam("avatarFile") MultipartFile avatarFile,
                           Model model) {
        boolean success = userService.register(user, avatarFile);
        if (!success) {
            model.addAttribute("error", "Email đã tồn tại!");
            return "register";
        }
        return "redirect:/auth/login";
    }

    @GetMapping("/login")
    public String showLoginForm() {
        return "login";
    }

    @PostMapping("/login")
    public String login(@RequestParam String email,
                        @RequestParam String password,
                        HttpSession session,
                        Model model) {
        User user = userService.login(email, password);
        if (user == null) {
            model.addAttribute("error", "Email hoặc mật khẩu không đúng!");
            return "login";
        }
        session.setAttribute("user", user);
        return "redirect:/posts";
    }

    public UserController(UserService userService, UserRepository userRepository) {
        this.userService = userService;
        this.userRepository = userRepository;
    }

    // Hiển thị profile
    @GetMapping
    public String profile(HttpSession session, Model model) {
        User user = (User) session.getAttribute("user");
        model.addAttribute("user", user);
        return "profile";
    }

    // Cập nhật profile
    @PostMapping
    public String updateProfile(@ModelAttribute User updatedUser,
                                @RequestParam("avatarFile") MultipartFile avatarFile,
                                HttpSession session) {
        User currentUser = (User) session.getAttribute("user");
        currentUser.setFullName(updatedUser.getFullName());
        currentUser.setPassword(updatedUser.getPassword());
        userService.updateUser(currentUser, avatarFile);
        session.setAttribute("user", currentUser);
        return "redirect:/users";
    }

    // Form tìm bạn bè
    @GetMapping("/search-friend")
    public String searchFriendForm() {
        return "searchFriend";
    }

    // Xử lý tìm kiếm
    @PostMapping("/search-user")
    public String searchUser(@RequestParam String email, Model model) {
        User foundUser = userService.findUserByEmail(email);
        model.addAttribute("foundUser", foundUser);
        return "searchFriend";
    }

    // Thêm bạn
    @GetMapping("/add-friend/{id}")
    public String addFriend(@PathVariable Long id, HttpSession session) {
        User currentUser = (User) session.getAttribute("user");
        User friend = userRepository.findById(id);
        userService.addFriend(currentUser, friend);
        return "redirect:/users/get-all-friend";
    }

    // Danh sách bạn bè
    @GetMapping("/get-all-friend")
    public String listFriends(HttpSession session, Model model) {
        User currentUser = (User) session.getAttribute("user");
        model.addAttribute("friends", currentUser.getFriends());
        return "listFriend";
    }
}

