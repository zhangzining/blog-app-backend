package com.zyw.zhuangdian.service.impl;

import com.zyw.zhuangdian.pojo.Resp;
import com.zyw.zhuangdian.pojo.dto.FileDto;
import com.zyw.zhuangdian.property.MyProperties;
import com.zyw.zhuangdian.service.FileService;
import com.zyw.zhuangdian.util.Base64Util;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.Base64Utils;
import org.springframework.web.multipart.MultipartFile;

import java.io.*;


@Service
public class FileServiceImpl implements FileService {
    @Autowired
    private MyProperties properties;

    @Override
    public Resp<FileDto> saveBase64Image(FileDto in) {
        Resp<FileDto> out = new Resp<>();
        if (StringUtils.isBlank(in.getBase64File())){
            throw new IllegalArgumentException("上传图片内容为空");
        }

        try {
            String base64String = in.getBase64File();
            if (base64String.contains("data:image/png;")){
                base64String = base64String.replace("data:image/png;base64,","");
            }else if (base64String.contains("data:image/jpeg;")){
                base64String = base64String.replace("data:image/jpeg;base64,","");
            }
            //Base64解码
            byte[] b = Base64Utils.decodeFromString(base64String);

            // 生成保存路径
            String filename = Base64Util.newUUID().substring(0,16)+'.'+in.getFileType();

            //保存图片
            String sb = properties.getUpload_file_location() +
                    File.separator +
                    filename;
            OutputStream localFile = new FileOutputStream(sb);
            localFile.write(b);
            localFile.flush();
            localFile.close();

            FileDto outFileDto = new FileDto();
            outFileDto.setFileName(filename);
            out.setData(outFileDto);
            return out;
        } catch (IOException e) {
            throw new IllegalArgumentException("文件保存失败");
        }
    }

    @Override
    public Resp<FileDto> saveFormDataImage(MultipartFile in) {
        System.out.println(in.getOriginalFilename());
        Resp<FileDto> out = new Resp<>();

        try{
            String[] fileType = in.getOriginalFilename().split("\\.");

            // 生成保存路径
            String filename = Base64Util.newUUID().substring(0,16)+'.'+fileType[fileType.length-1];

            //保存图片
            String sb = properties.getUpload_file_location() +
                    File.separator +
                    filename;
            OutputStream localFile = new FileOutputStream(sb);
            localFile.write(in.getBytes());
            localFile.flush();
            localFile.close();

            FileDto outFileDto = new FileDto();
            outFileDto.setFileName(filename);
            out.setData(outFileDto);

            return out;
        }catch (IOException | NullPointerException e){
            throw new IllegalArgumentException("文件保存失败");
        }
    }
}
