package org.example.ai;

import org.example.rest.Result;
import org.springframework.web.bind.annotation.*;

import java.util.Map;


@RestController
@RequestMapping("/api/ai")
public class RagController {
    private final RagService ragService;
    public RagController(RagService ragService) {
        this.ragService = ragService;
    }
    @PostMapping("/ask")
    public Result<String> ask(@RequestBody Map<String, String> body) {
        String question = body.get("question");
        String answer = ragService.ask(question);
        return Result.success(answer);
    }
}
