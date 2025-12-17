package com.hrm.util;

import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.UUID;

/**
 * 文件操作工具类
 */
public class FileUtil {
    
    private static final String UPLOAD_DIR = "uploads/";
    private static final SimpleDateFormat DATE_FORMAT = new SimpleDateFormat("yyyy/MM/dd/");
    
    /**
     * 保存上传的文件
     */
    public static String saveFile(MultipartFile file, String subDir) throws IOException {
        if (file == null || file.isEmpty()) {
            throw new IllegalArgumentException("文件不能为空");
        }
        
        // 创建目录结构：uploads/子目录/年月日/
        String dateDir = DATE_FORMAT.format(new Date());
        String fullDir = UPLOAD_DIR + subDir + "/" + dateDir;
        
        File directory = new File(fullDir);
        if (!directory.exists()) {
            directory.mkdirs();
        }
        
        // 生成唯一文件名
        String originalFilename = file.getOriginalFilename();
        String fileExtension = "";
        if (originalFilename != null && originalFilename.contains(".")) {
            fileExtension = originalFilename.substring(originalFilename.lastIndexOf("."));
        }
        
        String filename = UUID.randomUUID().toString().replace("-", "") + fileExtension;
        String filepath = fullDir + filename;
        
        // 保存文件
        Path path = Paths.get(filepath);
        Files.copy(file.getInputStream(), path);
        
        // 返回相对路径
        return "/" + filepath;
    }
    
    /**
     * 保存图片文件
     */
    public static String saveImage(MultipartFile imageFile, String subDir) throws IOException {
        // 验证文件类型
        String contentType = imageFile.getContentType();
        if (contentType == null || !contentType.startsWith("image/")) {
            throw new IllegalArgumentException("只能上传图片文件");
        }
        
        // 验证文件大小（最大10MB）
        if (imageFile.getSize() > 10 * 1024 * 1024) {
            throw new IllegalArgumentException("图片大小不能超过10MB");
        }
        
        return saveFile(imageFile, subDir + "/images");
    }
    
    /**
     * 删除文件
     */
    public static boolean deleteFile(String filepath) {
        if (filepath == null || filepath.trim().isEmpty()) {
            return false;
        }
        
        // 移除路径开头的斜杠
        if (filepath.startsWith("/")) {
            filepath = filepath.substring(1);
        }
        
        File file = new File(filepath);
        return file.exists() && file.delete();
    }
    
    /**
     * 获取文件扩展名
     */
    public static String getFileExtension(String filename) {
        if (filename == null || !filename.contains(".")) {
            return "";
        }
        return filename.substring(filename.lastIndexOf(".") + 1).toLowerCase();
    }
    
    /**
     * 验证文件扩展名
     */
    public static boolean validateFileExtension(String filename, String[] allowedExtensions) {
        String extension = getFileExtension(filename);
        if (extension.isEmpty()) {
            return false;
        }
        
        for (String allowed : allowedExtensions) {
            if (allowed.equalsIgnoreCase(extension)) {
                return true;
            }
        }
        return false;
    }
    
    /**
     * 获取文件大小（带单位）
     */
    public static String getFileSizeWithUnit(long size) {
        if (size < 1024) {
            return size + " B";
        } else if (size < 1024 * 1024) {
            return String.format("%.1f KB", size / 1024.0);
        } else if (size < 1024 * 1024 * 1024) {
            return String.format("%.1f MB", size / (1024.0 * 1024.0));
        } else {
            return String.format("%.1f GB", size / (1024.0 * 1024.0 * 1024.0));
        }
    }
    
    /**
     * 清理临时文件
     */
    public static void cleanupTempFiles(String tempDir, int days) {
        File directory = new File(tempDir);
        if (!directory.exists() || !directory.isDirectory()) {
            return;
        }
        
        File[] files = directory.listFiles();
        if (files == null) {
            return;
        }
        
        long cutoffTime = System.currentTimeMillis() - (days * 24L * 60 * 60 * 1000);
        
        for (File file : files) {
            if (file.lastModified() < cutoffTime) {
                file.delete();
            }
        }
    }
}