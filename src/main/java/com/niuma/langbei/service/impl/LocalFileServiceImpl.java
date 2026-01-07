package com.niuma.langbei.service.impl;

import com.niuma.langbei.common.ErrorCode;
import com.niuma.langbei.exception.BusinessException;
import com.niuma.langbei.service.LocalFileService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.UUID;

/**
 * 本地文件存储服务实现
 */
@Service
public class LocalFileServiceImpl implements LocalFileService {

    @Value("${file.upload.path:uploads}")
    private String uploadPath;

    @Value("${file.upload.url-prefix:/api/uploads}")
    private String urlPrefix;

    @Override
    public String uploadFile(MultipartFile file, String subDir) {
        if (file == null || file.isEmpty()) {
            throw new BusinessException(ErrorCode.PARAMS_ERROR, "文件不能为空");
        }

        // 获取原始文件名和扩展名
        String originalFilename = file.getOriginalFilename();
        String ext = "";
        if (originalFilename != null && originalFilename.contains(".")) {
            ext = originalFilename.substring(originalFilename.lastIndexOf("."));
        }

        // 验证文件类型（只允许图片）
        String[] allowedExtensions = {".jpg", ".jpeg", ".png", ".gif", ".webp"};
        boolean isAllowed = false;
        for (String allowedExt : allowedExtensions) {
            if (ext.toLowerCase().equals(allowedExt)) {
                isAllowed = true;
                break;
            }
        }
        if (!isAllowed) {
            throw new BusinessException(ErrorCode.PARAMS_ERROR, "只支持jpg/png/gif/webp格式的图片");
        }

        // 生成文件名：日期目录 + UUID + 扩展名
        String dateDir = new SimpleDateFormat("yyyy/MM/dd").format(new Date());
        String newFileName = UUID.randomUUID().toString().replaceAll("-", "") + ext;

        // 完整存储路径
        String relativePath = subDir + "/" + dateDir + "/" + newFileName;
        String fullPath = uploadPath + "/" + relativePath;

        // 创建目录
        File destFile = new File(fullPath);
        if (!destFile.getParentFile().exists()) {
            destFile.getParentFile().mkdirs();
        }

        // 保存文件
        try {
            file.transferTo(destFile);
        } catch (IOException e) {
            throw new BusinessException(ErrorCode.SYSTEM_ERROR, "文件保存失败");
        }

        // 返回可访问的URL
        return urlPrefix + "/" + relativePath;
    }
}
