package com.codeying;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;

import java.nio.file.Path;
import java.nio.file.Paths;

/**
 * 启动类
 */
@SpringBootApplication
@EnableAsync
@MapperScan("com.codeying.mapper")
public class App {

    // 文件上传路径（支持通过 JVM -Dfile.upload.dir 或环境变量 FILE_UPLOAD_DIR 配置，默认 user.dir/fileUpload）
    public static String fileUploadPath = resolveUploadPath();

    public static void main(String[] args) {
        SpringApplication.run(App.class, args);
    }

    private static String resolveUploadPath() {
        String configured = System.getProperty("file.upload.dir");
        if (configured == null || configured.trim().isEmpty()) {
            configured = System.getenv("FILE_UPLOAD_DIR");
        }
        Path basePath;
        if (configured == null || configured.trim().isEmpty()) {
            basePath = Paths.get(System.getProperty("user.dir"), "fileUpload");
        } else {
            basePath = Paths.get(configured.trim());
        }
        return basePath.toAbsolutePath().toString();
    }
}
