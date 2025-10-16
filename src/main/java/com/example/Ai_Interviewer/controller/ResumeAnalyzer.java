package com.example.Ai_Interviewer.controller;

import com.example.Ai_Interviewer.config.ResumeData;
import jakarta.annotation.Resource;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.messages.UserMessage;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.content.Media;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.core.io.ClassPathResource;
import org.springframework.util.MimeType;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.List;
@CrossOrigin(origins = "http://localhost:5173/")
@RestController
public class ResumeAnalyzer {

    @Autowired
    ResumeData resumeData;

    @Autowired
    @Qualifier("resume")
    ChatClient chatClient;

    @PostMapping(value = "/analyze",consumes = {"multipart/form-data"})
    public void analyzeResume(@RequestPart("pdfData") MultipartFile pdfData) throws IOException {
        String extractedText;
        try (PDDocument document = PDDocument.load(pdfData.getInputStream())) {
            PDFTextStripper stripper = new PDFTextStripper();
            extractedText = stripper.getText(document);
        }

        var prompt = new Prompt(
                "You are a professional resume summarization specialist. Summarize the following resume:\n\n"
                        + extractedText
        );
        String response = chatClient.prompt(prompt).call().content();
        resumeData.setResumeData(response);
    }

}

