package com.zll.onlineExam.service;

import com.zll.onlineExam.pojo.dto.FileDto;
import com.zll.onlineExam.pojo.in.FileDtoIn;
import com.zll.onlineExam.pojo.Resp;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public interface FileService {
    Resp<FileDto> saveBase64Image(FileDtoIn in);
    Resp<List<FileDto>> saveBase64Images(FileDtoIn in);
    Resp<FileDto> saveFormDataImage(MultipartFile in);
    Resp<List<FileDto>> listFiles(FileDto in);
    Resp<Void> deleteFiles(FileDtoIn in);
}
