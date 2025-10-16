package com.example.Ai_Interviewer.controller;

import com.example.Ai_Interviewer.service.ModelService;
import org.slf4j.ILoggerFactory;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.socket.BinaryMessage;
import org.springframework.web.socket.TextMessage;
import org.springframework.web.socket.WebSocketSession;
import org.springframework.web.socket.handler.AbstractWebSocketHandler;

import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;
import java.util.concurrent.ConcurrentHashMap;


@Component
public class SocketHandler extends AbstractWebSocketHandler {

    @Autowired
    ModelService modelService;
    private final Logger logger = LoggerFactory.getLogger(SocketHandler.class);

    private final ConcurrentHashMap<String, ByteArrayOutputStream> userBuffers = new ConcurrentHashMap<>();

    @Override
    public void handleBinaryMessage(WebSocketSession session, BinaryMessage message) throws Exception {
        ByteBuffer buffer = message.getPayload();
        byte[] bytes = new byte[buffer.remaining()];
        buffer.get(bytes);
        userBuffers.computeIfAbsent(session.getId(), id -> new ByteArrayOutputStream()).write(bytes);

    }

    @Override
    public void handleTextMessage(WebSocketSession session, TextMessage message) throws Exception {
        String payload = message.getPayload();
        String sessionId = session.getId();
        if (payload.contains("end-of-speech")) {
            ByteArrayOutputStream buffer = userBuffers.remove(session.getId());
            if (buffer != null) {
                byte[] fullAudio = buffer.toByteArray();
                String text = modelService.transcribe(fullAudio);
//                String res = modelService.continueInterview(text);
//                session.sendMessage(new TextMessage(res));
                logger.info("User answer is - {}", text);
                session.sendMessage(new TextMessage("I got the answer"));
            }
            else{
//                logger.info("========== outside the empty =====");
//                String res = modelService.continueInterview("I do not know the answer");
//                session.sendMessage(new TextMessage(res));
                session.sendMessage(new TextMessage("I got the answer"));
            }
        }
        else if(payload.contains("start-interview")){
//             String res =  modelService.start();
//            session.sendMessage(new TextMessage(res));
            session.sendMessage(new TextMessage("I got the answer"));
        }

    }
}

