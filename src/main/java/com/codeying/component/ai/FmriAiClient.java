package com.codeying.component.ai;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.FileSystemResource;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.StringHttpMessageConverter;
import org.springframework.stereotype.Component;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestTemplate;

import java.io.File;
import java.nio.charset.StandardCharsets;
import java.util.Map;

/** 简单的 fMRI AI 模型客户端，使用 multipart 传文件流 */
@Component
public class FmriAiClient {
    private static final Logger log = LoggerFactory.getLogger(FmriAiClient.class);
    // 模型地址
    @Value("${ai.fmri.url:http://localhost:9000/predict}")
    private String predictUrl;

    private final RestTemplate restTemplate;
    
    public FmriAiClient() {
        this.restTemplate = new RestTemplate();
        // 配置 StringHttpMessageConverter 使用 UTF-8 编码，解决中文乱码问题
        this.restTemplate.getMessageConverters().stream()
            .filter(converter -> converter instanceof StringHttpMessageConverter)
            .forEach(converter -> ((StringHttpMessageConverter) converter)
                .setDefaultCharset(StandardCharsets.UTF_8));
    }


    public Map<String, Object> predict(File file) {
        log.info("[AI] request url={} file={} size={} bytes", predictUrl, file.getAbsolutePath(), file.length());
        MultiValueMap<String, Object> body = new LinkedMultiValueMap<>();
        body.add("file", new FileSystemResource(file));

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.MULTIPART_FORM_DATA);

        ResponseEntity<Map> resp = restTemplate.exchange(
                predictUrl,
                HttpMethod.POST,
                new HttpEntity<>(body, headers),
            Map.class);
        log.info("[AI] response status={} body={}", resp.getStatusCode(), resp.getBody());
        return resp.getBody();
    }
}
