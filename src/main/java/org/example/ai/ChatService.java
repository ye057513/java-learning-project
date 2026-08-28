package org.example.ai;

import org.springframework.stereotype.Service;
import dev.langchain4j.model.openai.OpenAiChatModel;
import org.springframework.beans.factory.annotation.Value;

@Service
public class ChatService {
    @Value("${llm.api-key}")
    private String apiKey;
    @Value("${llm.base-url}")
    private String baseUrl;
    @Value("${llm.model-name}")
    private String modelName;
    public OpenAiChatModel getModel() {
        return OpenAiChatModel.builder()
                .apiKey(apiKey.toString())
                .baseUrl(baseUrl.toString())
                .modelName(modelName.toString())
                .build();
    }
    public String chat(String userMessage) {
        OpenAiChatModel model = getModel();
        return model.generate(userMessage);
    }

}
