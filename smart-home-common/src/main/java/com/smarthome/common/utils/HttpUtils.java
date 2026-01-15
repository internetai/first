package com.smarthome.common.utils;

import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.web.client.RestTemplate;

/**
 * HTTP请求工具类（调用天气API）
 */
public class HttpUtils {

    /**
     * GET请求
     */
    public static String doGet(String url) {
        return doGet(url, new HttpHeaders());
    }

    /**
     * GET请求（带请求头）
     */
    public static String doGet(String url, HttpHeaders headers) {
        RestTemplate restTemplate = new RestTemplate();
        HttpEntity<String> entity = new HttpEntity<>(headers);
        ResponseEntity<String> response = restTemplate.exchange(url, HttpMethod.GET, entity, String.class);
        return response.getBody();
    }
}