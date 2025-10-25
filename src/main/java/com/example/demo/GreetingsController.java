package com.example.demo;

import com.example.demo.domain.Message;
import com.example.demo.repos.MessageRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.List;
import java.util.Map;
import java.util.Objects;

@Controller
@RequiredArgsConstructor
public class GreetingsController {

    private final MessageRepo messageRepo;

    @GetMapping("/greeting")
    public String greeting(
            @RequestParam(name = "name", required = false, defaultValue = "World") String name,
            Model model) {
        model.addAttribute("name", name);
        return "greeting";
    }
    @GetMapping("/main")
    public String main(Model model){
      Iterable<Message> messages =  messageRepo.findAll();
        model.addAttribute("messages",messages);
        return "hello";
    }

    @PostMapping("/main")  // добавьте путь
    public String add(@RequestParam String text, @RequestParam String tag, Model model) {
        Message message = new Message(text, tag);
        messageRepo.save(message);
        Iterable<Message> messages = messageRepo.findAll();
        model.addAttribute("messages", messages);
        return "hello";
    }

    @PostMapping("/filter")
    public String filter(@RequestParam(required = false) String filter,
                         Model model) {
        Iterable<Message> messages = (filter == null || filter.isBlank())
                ? messageRepo.findAll()
                : messageRepo.findByTag(filter);
        model.addAttribute("messages", messages);
        return "hello";
    }

}