package hr.algebra.iis.users.iisprojectgoran.service;

import hr.algebra.iis.users.iisprojectgoran.configuration.ApiMode;
import hr.algebra.iis.users.iisprojectgoran.configuration.ApiModeProperties;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ApiModeService {

    private static final String SESSION_KEY = "apiMode";

    private final ApiModeProperties apiModeProperties;

    public ApiMode getMode(HttpSession session) {
        Object sessionMode = session.getAttribute(SESSION_KEY);
        if (sessionMode instanceof ApiMode apiMode) {
            return apiMode;
        }
        return apiModeProperties.getMode();
    }

    public void setMode(HttpSession session, ApiMode mode) {
        session.setAttribute(SESSION_KEY, mode);
    }

    public String getStatusLabel(ApiMode mode) {
        return mode == ApiMode.ONLINE ? "Online" : "Offline";
    }

    public String getApiDescription(ApiMode mode) {
        return mode == ApiMode.ONLINE ? "Public REST API" : "Custom REST API";
    }
}
