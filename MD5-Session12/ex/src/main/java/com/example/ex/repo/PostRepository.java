package com.example.ex.repo;

import com.example.ex.model.Post;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.stereotype.Repository;
import jakarta.transaction.Transactional;
import java.util.List;

@Repository
@Transactional
public class PostRepository {

    private final SessionFactory sessionFactory;

    public PostRepository(SessionFactory sessionFactory) {
        this.sessionFactory = sessionFactory;
    }

    public void save(Post post) {
        sessionFactory.getCurrentSession().persist(post);
    }

    public List<Post> findAllPost(long userId) {
        return sessionFactory.getCurrentSession()
                .createQuery("FROM Post p WHERE p.user.id = :userId", Post.class)
                .setParameter("userId", userId)
                .list();
    }

    public void delete(Long id) {
        Session session = sessionFactory.getCurrentSession();
        Post post = session.get(Post.class, id);
        if (post != null) session.remove(post);
    }
}

