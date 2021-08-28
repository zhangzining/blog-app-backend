package com.zyw.zhuangdian.service;

import com.zyw.zhuangdian.pojo.Resp;
import com.zyw.zhuangdian.pojo.dto.FileDto;
import org.springframework.web.multipart.MultipartFile;

public interface FileService {
    Resp<FileDto> saveBase64Image(FileDto in);

    Resp<FileDto> saveFormDataImage(MultipartFile in);
}
