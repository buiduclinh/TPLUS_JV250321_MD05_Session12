package com.example.ex.repo;

import com.example.ex.model.Message;
import org.hibernate.SessionFactory;
import org.springframework.stereotype.Repository;
import jakarta.transaction.Transactional;
import java.util.List;

@Repository
@Transactional
public class MessageRepository {
    private final SessionFactory sessionFactory;

    public MessageRepository(SessionFactory sessionFactory) {
        this.sessionFactory = sessionFactory;
    }

    public void save(Message message) {
        sessionFactory.getCurrentSession().persist(message);
    }

    public List<Message> findConversation(Long senderId, Long receiverId) {
        return sessionFactory.getCurrentSession()
                .createQuery("FROM Message m WHERE " +
                        "(m.sender.id = :s AND m.receiver.id = :r) OR " +
                        "(m.sender.id = :r AND m.receiver.id = :s) " +
                        "ORDER BY m.sentDate ASC", Message.class)
                .setParameter("s", senderId)
                .setParameter("r", receiverId)
                .list();
    }
}

