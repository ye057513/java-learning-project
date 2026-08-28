package org.example.ai;

import dev.langchain4j.data.embedding.Embedding;
import dev.langchain4j.model.embedding.EmbeddingModel;
import dev.langchain4j.model.openai.OpenAiEmbeddingModel;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.nio.file.*;
import java.util.*;

@Service
public class RagService {
    @Value("${llm.api-key}")
    private String apiKey;
    @Value("${llm.base-url}")
    private String baseUrl;
    @Value("${llm.embedding-model-name}")
    private String embeddingModelName;
    private EmbeddingModel embeddingModel;
    private List<String> chunks = new ArrayList<>();
    private List<float[]> embeddings = new ArrayList<>();
    @PostConstruct
    public void init() throws IOException {
        embeddingModel = OpenAiEmbeddingModel.builder()
                .apiKey(apiKey)
                .baseUrl(baseUrl)
                .modelName(embeddingModelName)
                .build();
        String text=Files.readString(Path.of("E:/learning/knowledge.txt"));
        String[] parts = text.split("\\n\\s*\\n");
        for (String part : parts) {
            String trimmed=part.trim();
            if(trimmed.isEmpty()) continue;
            chunks.add(trimmed);
            Embedding embedding=embeddingModel.embed(trimmed).content();
            embeddings.add(embedding.vector());
        }
    }
    private final ChatService chatService;
    public RagService(ChatService chatService) {
        this.chatService = chatService;
    }
    public String ask(String question) {
        float[] questionVeC=embeddingModel.embed(question).content().vector();
        int bestIdx=0;
        double bestScore=-1;
        for (int i=0;i<embeddings.size();i++) {
            double score=cosineSimilarity(questionVeC,embeddings.get(i));
            if(score>bestScore) {
                bestScore=score;
                bestIdx=i;
            }
        }
        String bestChunk=chunks.get(bestIdx);
        String prompt="请基于以下文档内容回答问题。如果文档中没有相关信息，请如实说不知道。\n\n"
                + "【文档内容】\n" + bestChunk + "\n\n"
                + "【用户问题】\n" + question;
        return chatService.chat(prompt);
    }
    private double cosineSimilarity(float[] a, float[] b) {
        double dotProduct=0,aNorm=0,bNorm=0;
        for (int i=0;i<a.length;i++) {
            dotProduct+=a[i]*b[i];
            aNorm+=a[i]*a[i];
            bNorm+=b[i]*b[i];
        }
        return dotProduct/(Math.sqrt(aNorm)*Math.sqrt(bNorm));
    }

}
