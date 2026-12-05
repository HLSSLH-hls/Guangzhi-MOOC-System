package com.coursemgnsystem.utils;

import org.apache.tika.Tika;
import org.apache.tika.mime.MimeTypeException;
import org.apache.tika.mime.MimeTypes;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;

public class FileUtils {

    private static final Tika tika = new Tika();

    // 将MIME类型转换为文件扩展名
    public static String mimeTypeToExtension(String mimeType) throws MimeTypeException {
        MimeTypes allTypes = MimeTypes.getDefaultMimeTypes();
        String extension = allTypes.forName(mimeType).getExtension();

        if(mimeType.equals("video/quicktime")){
            extension = ".mp4";
        }



        return extension != null ? extension : "";

    }

    // 保存上传的文件到指定路径
    public static void saveFile(MultipartFile file, Path destination) throws IOException {
        Files.copy(file.getInputStream(), destination);
    }

    // 根据文件内容自动检测文件类型
    public static String detectFileType(InputStream fileContent) throws IOException {




        Tika tika = new Tika();
        String detectedType = tika.detect(fileContent); // 比 magic number 更智能，能识别为 pptx
        System.out.println("TIKA检测结果");
        System.out.println(detectedType);

        return tika.detect(fileContent);
    }

    // 生成唯一的文件名
    public static String generateUniqueFileName(String originalFileName) {
        String flag = String.valueOf(System.currentTimeMillis());
        String extension = getFileExtension(originalFileName);
        return flag + (extension.isEmpty() ? "" : extension);
    }

    // 获取文件扩展名
    public static String getFileExtension(String fileName) {
        int dotIndex = fileName.lastIndexOf('.');
        return dotIndex > 0 && dotIndex < fileName.length() - 1 ? fileName.substring(dotIndex) : "";
    }

    //遍历该路径下的所有文件和文件夹File.walk
}