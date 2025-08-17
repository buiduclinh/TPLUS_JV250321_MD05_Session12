package com.example.ex.controller;

import com.example.ex.model.Message;
import com.example.ex.model.User;
import com.example.ex.repo.UserRepository;
import com.example.ex.service.MessageService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import jakarta.servlet.http.HttpSession;
import java.util.List;

@Controller
@RequestMapping("/messages")
public class MessageController {
    private final MessageService messageService;
    private final UserRepository userRepository;

    public MessageController(MessageService messageService, UserRepository userRepository) {
        this.messageService = messageService;
        this.userRepository = userRepository;
    }

    @GetMapping("/sender/{sid}/receiver/{rid}")
    public String showMessages(@PathVariable Long sid,
                               @PathVariable Long rid,
                               Model model) {
        List<Message> messages = messageService.getConversation(sid, rid);
        model.addAttribute("messages", messages);
        model.addAttribute("senderId", sid);
        model.addAttribute("receiverId", rid);
        return "messages";
    }

    @PostMapping("/sender/{sid}/receiver/{rid}")
    public String sendMessage(@PathVariable Long sid,
                              @PathVariable Long rid,
                              @RequestParam String content) {
        User sender = userRepository.findById(sid);
        User receiver = userRepository.findById(rid);
        Message msg = new Message();
        msg.setSender(sender);
        msg.setReceiver(receiver);
        msg.setContent(content);
        messageService.sendMessage(msg);
        return "redirect:/messages/sender/" + sid + "/receiver/" + rid;
    }
}

