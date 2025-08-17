package com.example.ex.service;

import com.cloudinary.Cloudinary;
import com.example.ex.model.Post;
import com.example.ex.repo.PostRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@Service
public class PostService {
    private final PostRepository postRepository;
    private final Cloudinary cloudinaryService;

    public PostService(PostRepository postRepository, Cloudinary cloudinaryService) {
        this.postRepository = postRepository;
        this.cloudinaryService = cloudinaryService;
    }

    public List<Post> getAllPosts(Long userId) {
        return postRepository.findAllPost(userId);
    }

    public void addPost(Post post, MultipartFile imageFile) {
        if (!imageFile.isEmpty()) {
            String url = cloudinaryService.uploadImage(imageFile);
            post.setImage(url);
        }
        postRepository.save(post);
    }

    public void deletePost(Long id) {
        postRepository.delete(id);
    }
}
