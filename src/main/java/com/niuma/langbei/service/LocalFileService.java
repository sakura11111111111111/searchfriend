package com.niuma.langbei.service;

import org.springframework.web.multipart.MultipartFile;

/**
 * 本地文件存储服务
 */
public interface LocalFileService {
    
    /**
     * 上传文件到本地
     * @param file 文件
     * @param subDir 子目录（如 avatar、team 等）
     * @return 可访问的URL
     */
    String uploadFile(MultipartFile file, String subDir);
}
