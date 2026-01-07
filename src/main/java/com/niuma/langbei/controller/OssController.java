package com.niuma.langbei.controller;


import com.niuma.langbei.common.BaseResponse;
import com.niuma.langbei.common.ResultUtils;
import com.niuma.langbei.service.LocalFileService;
import com.niuma.langbei.service.OssService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.Resource;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

@Api(description = "文件管理")
@CrossOrigin(origins = {"https://hb.dogbin.vip/"}, allowCredentials = "true")
@RestController
@RequestMapping("/fileOss")
public class OssController {

    @Resource
    private OssService ossService;

    @Resource
    private LocalFileService localFileService;

    //上传头像到阿里云OSS（需要配置阿里云密钥）
    @ApiOperation(value = "文件上传到OSS")
    @PostMapping("/upload")
    public BaseResponse<String> uploadOssFile(@RequestParam(required = false) MultipartFile file) {
        //获取上传的文件
        if (file.isEmpty()) {
            return null;
        }
        //返回上传到oss的路径
        String url = ossService.uploadFileAvatar(file);
        //返回r对象
        return ResultUtils.success(url);
    }

    //上传头像到本地
    @ApiOperation(value = "上传头像到本地")
    @PostMapping("/uploadAvatar")
    public BaseResponse<String> uploadAvatar(@RequestParam("file") MultipartFile file) {
        String url = localFileService.uploadFile(file, "avatar");
        return ResultUtils.success(url);
    }

    //上传队伍头像到本地
    @ApiOperation(value = "上传队伍头像到本地")
    @PostMapping("/uploadTeamAvatar")
    public BaseResponse<String> uploadTeamAvatar(@RequestParam("file") MultipartFile file) {
        String url = localFileService.uploadFile(file, "team");
        return ResultUtils.success(url);
    }
}
