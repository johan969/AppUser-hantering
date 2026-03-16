package se.iths.johan.appuserhantering.web;

import jakarta.websocket.*;
import jakarta.websocket.server.ServerEndpoint;

import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;


@ServerEndpoint("/ws/chat")
public class ChatServer {

    private static final Set<Session> sessions = ConcurrentHashMap.newKeySet();

    @OnOpen
    public void onOpen(Session session) {
        sessions.add(session);
        // Körs när en klient kopplar upp sig
    }

    @OnMessage
    public void onMessage(String message, Session session) {
        for (Session s : sessions) {
            if (s.isOpen()) {
                try {
                    s.getBasicRemote().sendText(message);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
        // Körs när servern tar emot ett textmeddelande
    }


    @OnClose
    public void onClose(Session session) {
        sessions.remove(session);

        // Körs när klienten kopplar ner
    }

    @OnError
    public void onError(Session session, Throwable throwable) {

        // Körs vid fel
    }
}


