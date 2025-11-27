package com.kontacto.helper;

import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import io.micrometer.core.ipc.http.HttpSender.Request;
import jakarta.servlet.http.HttpSession;

@Component
public class SessionHelper {
    public static void removeMessage() {
        // remove the message after showing it once
        try {
            System.out.println("Removing message from session");
            HttpSession session = ((ServletRequestAttributes) RequestContextHolder.getRequestAttributes()).getRequest()
                    .getSession();

            session.removeAttribute("message");
        } catch (Exception e) {
            System.out.println("Erroe in SessionHelper: "+e);
            e.printStackTrace();
        }
    }
}
