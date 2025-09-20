package com.itheima.consultant.controller;

import com.itheima.consultant.aiservice.ConsultantService;
import dev.langchain4j.model.openai.OpenAiChatModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;

@RestController
public class ChatController {
    @Autowired
    private ConsultantService consultantService;

    // 流式对话
//    @RequestMapping(value = "/chat", produces = "text/html;charset=utf-8")
//    private Flux<String> chat(String memoryId, String message) {
//        Flux<String> result = consultantService.chat(memoryId, message);
//        return result;
//    }

    @RequestMapping(value = "/chat")
    private String chat(String memoryId, String message) {
        String result = consultantService.chat(memoryId, message).strip();
        return result;
    }

//    @RequestMapping("/chat")
//    private String chat(String message) {
//        String result = consultantService.chat(message);
//        return result;
//    }

//    @Autowired
//    private OpenAiChatModel model;
//
//    @RequestMapping("/chat")
//    public String chat(String message) {
//        String result = model.chat(message);
//        return result;
//    }
}
