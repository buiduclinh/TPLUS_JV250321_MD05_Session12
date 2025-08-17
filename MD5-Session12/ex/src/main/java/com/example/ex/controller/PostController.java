package com.example.ex.controller;

import com.example.ex.model.Post;
import com.example.ex.model.User;
import com.example.ex.service.PostService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import jakarta.servlet.http.HttpSession;
import java.util.List;

@Controller
@RequestMapping("/posts")
public class PostController {

    private final PostService postService;

    public PostController(PostService postService) {
        this.postService = postService;
    }

    @GetMapping
    public String listPosts(HttpSession session, Model model) {
        User user = (User) session.getAttribute("user");
        List<Post> posts = postService.getAllPosts(user.getId());
        model.addAttribute("posts", posts);
        return "postList";
    }

    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("post", new Post());
        return "addPost";
    }

    @PostMapping("/add")
    public String addPost(@ModelAttribute Post post,
                          @RequestParam("imageFile") MultipartFile imageFile,
                          HttpSession session) {
        User user = (User) session.getAttribute("user");
        post.setUser(user);
        postService.addPost(post, imageFile);
        return "redirect:/posts";
    }

    @GetMapping("/delete/{id}")
    public String deletePost(@PathVariable Long id) {
        postService.deletePost(id);
        return "redirect:/posts";
    }

    @GetMapping("/get-all-post-friend/{id}")
    public String listFriendPosts(@PathVariable Long id, Model model) {
        List<Post> posts = postService.getAllPosts(id);
        model.addAttribute("posts", posts);
        return "friendPosts";
    }

    @GetMapping("/write-on-the-wall/{id}")
    public String showWriteOnWall(@PathVariable Long id, Model model) {
        model.addAttribute("post", new Post());
        model.addAttribute("friendId", id);
        return "writeOnFriendPost";
    }

    @PostMapping("/write-on-the-wall/{id}")
    public String writeOnWall(@PathVariable Long id,
                              @ModelAttribute Post post,
                              @RequestParam("imageFile") MultipartFile imageFile,
                              HttpSession session) {
        User currentUser = (User) session.getAttribute("user"); // người đăng nhập
        User friend = userRepository.findById(id);              // chủ wall
        post.setUser(friend);
        post.setFriend(currentUser);
        postService.addPost(post, imageFile);
        return "redirect:/posts/get-all-post-friend/" + id;
    }

}

