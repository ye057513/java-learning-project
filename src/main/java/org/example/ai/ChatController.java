package org.example.ai;

import org.example.rest.Result;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api/ai")
public class ChatController {
    private final ChatService chatService;

    public ChatController(ChatService chatService) {
        this.chatService = chatService;
    }
    @PostMapping("/chat")
    public Result<String> chat(@RequestBody Map<String,String> body) {
        String userMessage=body.get("userMessage");
        String response= chatService.chat(userMessage);
        return Result.success(response);
    }
}
