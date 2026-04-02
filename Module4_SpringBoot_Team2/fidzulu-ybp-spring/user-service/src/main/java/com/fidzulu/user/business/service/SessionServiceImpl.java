package com.fidzulu.user.business.service;

import com.fidzulu.common.enums.EventType;
import com.fidzulu.user.dto.response.SessionDTO;
import com.fidzulu.user.dto.response.SessionWithToken;

import java.util.Collections;
import java.util.List;

public class SessionServiceImpl implements SessionService {

    @Override
    public SessionWithToken createSession(int userId, EventType eventType, String callerIp) {
        return null;
    }

    @Override
    public boolean validateSession(String token) {
        return false;
    }

    @Override
    public SessionDTO getSession(String token) {
        return null;
    }

    @Override
    public void expireSession(String token) {
        // TODO: fetch, expire, persist
    }

    @Override
    public List<SessionDTO> getSessionsByUser(int userId) {
        return Collections.emptyList();
    }
}
