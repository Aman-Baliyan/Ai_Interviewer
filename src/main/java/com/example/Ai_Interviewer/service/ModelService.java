package com.example.Ai_Interviewer.service;

import com.example.Ai_Interviewer.config.ResumeData;
import com.example.Ai_Interviewer.config.WebclientConfig;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.messages.Message;
import org.springframework.ai.chat.messages.UserMessage;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.ai.chat.model.ChatResponse;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.content.Media;
import org.springframework.ai.vertexai.gemini.VertexAiGeminiChatModel;
import org.springframework.ai.vertexai.gemini.VertexAiGeminiChatOptions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.util.MimeType;
import org.springframework.util.MimeTypeUtils;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.reactive.function.client.WebClient;

import java.io.IOException;
import java.util.Base64;
import java.util.List;

@Service
public class ModelService {

    @Autowired
    ResumeData resumeData;

    @Autowired
    WebClient webClient;

    @Autowired
    ObjectMapper objectMapper;

    @Autowired
    @Qualifier("interview")
    ChatClient chatClient;


    // for Starting the interview
    public String start(){
        return chatClient
                .prompt()
                .user("Here is the candidate's resume:\n" + resumeData +
                        "\nStart the technical interview by asking the first question.")
                .call()
                .content();
    }


    // for audio bytes to text
    public String transcribe(byte[] audioBytes) {
        try {
            String responseJson = webClient.post()
                    .uri(uriBuilder -> uriBuilder
                    .path("/v1/listen")
                    .queryParam("model", "nova-2")
                    .queryParam("punctuate", true)
                    .queryParam("smart_format", true)
                    .build())
                    .contentType(MediaType.parseMediaType("audio/webm"))
                    .bodyValue(audioBytes)
                    .retrieve()
                    .bodyToMono(String.class)
                    .block();

            JsonNode root = objectMapper.readTree(responseJson);
            return root.path("results")
                    .path("channels").get(0)
                    .path("alternatives").get(0)
                    .path("transcript")
                    .asText();

        } catch (Exception e) {
            e.printStackTrace();
            return "I do not know the answer";
        }
    }

    // Continuing the interview
    public String continueInterview(String answer) throws IOException {
//        Message userMessage = new UserMessage("here is the answer of the user analyze it and ask next question" + answer);
//        Prompt prompt = new Prompt(userMessage);
        return chatClient.prompt().user(answer).call().content();
    }
}
