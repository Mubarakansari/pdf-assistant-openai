package com.pdfassistant.controller;

import dev.langchain4j.chain.ConversationalRetrievalChain;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("chatController")
@RequiredArgsConstructor
@Slf4j
public class ChatController {
    private final ConversationalRetrievalChain conversationalRetrievalChain;

    @PostMapping
    public String chatWithPdf(@RequestBody String message) {
        String systemPrompt = """
                You are an expert assistant that answers questions *only* based on the provided PDF context.
                If no relevant information is found in the document, respond exactly with:
                "Sorry, I couldn’t find relevant information in the uploaded PDF."
                """;
        String userQuery = """
                System: %s
                User: %s
                """.formatted(systemPrompt, message);
        log.info("userQuery = {}", userQuery);
        var answer = conversationalRetrievalChain.execute(userQuery);

        log.info("Question: {}", message);
        log.info("Answer: {}", answer);
        return answer;
    }
}
