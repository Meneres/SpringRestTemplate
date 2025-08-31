package com.maven.service;

import com.maven.model.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Arrays;
import java.util.List;

@Service
public class UserService {
    
    private static final String BASE_URL = "http://94.198.50.185:7081/api/users";
    private final RestTemplate restTemplate;
    private String sessionId;

    @Autowired
    public UserService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    /**
     * Получить список всех пользователей и сохранить session id
     */
    public List<User> getAllUsers() {
        ResponseEntity<User[]> response = restTemplate.getForEntity(BASE_URL, User[].class);
        
        // Сохраняем session id из заголовка Set-Cookie
        List<String> cookies = response.getHeaders().get("Set-Cookie");
        if (cookies != null && !cookies.isEmpty()) {
            this.sessionId = cookies.get(0);
            System.out.println("Session ID получен: " + this.sessionId);
        }
        
        return Arrays.asList(response.getBody());
    }

    /**
     * Создать нового пользователя
     */
    public String createUser(User user) {
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        if (sessionId != null) {
            headers.set("Cookie", sessionId);
        }
        
        HttpEntity<User> request = new HttpEntity<>(user, headers);
        ResponseEntity<String> response = restTemplate.postForEntity(BASE_URL, request, String.class);
        
        return response.getBody();
    }

    /**
     * Обновить пользователя
     */
    public String updateUser(User user) {
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        if (sessionId != null) {
            headers.set("Cookie", sessionId);
        }
        
        HttpEntity<User> request = new HttpEntity<>(user, headers);
        ResponseEntity<String> response = restTemplate.exchange(
            BASE_URL, 
            HttpMethod.PUT, 
            request, 
            String.class
        );
        
        return response.getBody();
    }

    /**
     * Удалить пользователя по id
     */
    public String deleteUser(Long id) {
        HttpHeaders headers = new HttpHeaders();
        if (sessionId != null) {
            headers.set("Cookie", sessionId);
        }
        
        HttpEntity<String> request = new HttpEntity<>(headers);
        ResponseEntity<String> response = restTemplate.exchange(
            BASE_URL + "/" + id, 
            HttpMethod.DELETE, 
            request, 
            String.class
        );
        
        return response.getBody();
    }

    public String getSessionId() {
        return sessionId;
    }
}
