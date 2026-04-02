package com.fidzulu.user.business.service;

import com.fidzulu.common.enums.EventType;
import com.fidzulu.user.dto.response.SessionDTO;
import com.fidzulu.user.dto.response.SessionWithToken;

import java.util.List;

public interface SessionService {
    SessionWithToken createSession(int userId, EventType eventType, String callerIp);
    boolean validateSession(String token);
    SessionDTO getSession(String token);
    void expireSession(String token);
    List<SessionDTO> getSessionsByUser(int userId);
}
