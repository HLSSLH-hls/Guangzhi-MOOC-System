package com.coursemgnsystem.controller;

import cn.hutool.core.io.FileUtil;
import com.coursemgnsystem.common.Result;
import com.coursemgnsystem.dtos.FileUploadRequest;
import com.coursemgnsystem.entity.filesystem.Files;
import com.coursemgnsystem.service.FileService;
import com.coursemgnsystem.utils.FileUtils;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import org.apache.tika.mime.MimeTypeException;
import org.springframework.util.FileCopyUtils;
import org.springframework.web.bind.annotation.*;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

@CrossOrigin
@RestController
@RequestMapping("files")
public class FileController {

    @Resource
    private FileService fileService;
//System.getProperty("user.dir") 这个用于提取相对地址的根目录
    private static final String filePath = System.getProperty("user.dir") + "/fileResources/";

    @PostMapping("/upload")
    public Result upload(@ModelAttribute FileUploadRequest fileUploadRequest) throws IOException, MimeTypeException {
        synchronized (FileController.class) {


            Files uploaded_file = new Files();

            // 存储名称
            String flag = String.valueOf(System.currentTimeMillis());
            String fileName = fileUploadRequest.getFile_name();


            String frontendDetectedType = fileUploadRequest.getFile_postfix();

            // 优先判断前端识别结果
            String file_postfix = null;
            if (frontendDetectedType.equals("application/vnd.openxmlformats-officedocument.wordprocessingml.document")) {
                file_postfix =  ".docx";
            } else if (frontendDetectedType.equals("application/msword")) {
                file_postfix =  ".doc";
            } else if (frontendDetectedType.equals("text/html")) {
                file_postfix =  ".html";
            } else if (frontendDetectedType.equals("application/vnd.ms-powerpoint")) {
                file_postfix =  ".ppt";
            } else if (frontendDetectedType.equals("application/vnd.openxmlformats-officedocument.presentationml.presentation")) {
                file_postfix =  ".pptx";
            }
            else{
                //这里从相关的库中调用文件类型识别函数，构成MIME类型的检测。识别类型并附到fileName上
                file_postfix = FileUtils.mimeTypeToExtension(FileUtils.detectFileType(fileUploadRequest.getFile_content().getInputStream()));
                System.out.println("文件类型");
                System.out.println(file_postfix);
            }





            try {


                if (!FileUtil.isDirectory(filePath)) {
                    FileUtil.mkdir(filePath);
                }

                String path = filePath + fileUploadRequest.getFile_path_for_request()+flag + "-" + fileName+file_postfix;
                FileUtil.writeBytes(fileUploadRequest.getFile_content().getBytes(), path);
                System.out.println("存储路径");
                System.out.println(path);
                //业务层相关操作，用于数据库记录增添

                uploaded_file.setFileName(fileName);
                uploaded_file.setFile_flag(flag);
                uploaded_file.setFileNameIncludeFlag(flag + "-" + fileName);
                uploaded_file.setFilePath("/fileResources/"+fileUploadRequest.getFile_path_for_request()+flag + "-" + fileName+file_postfix);
                uploaded_file.setFileSize(fileUploadRequest.getFile_content().getSize());
                uploaded_file.setFileType(file_postfix.replaceFirst(".",""));
                uploaded_file.setCourseWareType(fileUploadRequest.getFile_cs_type());
                fileService.uploadFile(uploaded_file);



                //调试信息
                System.out.println("文件"+ fileName + "上传成功");


                Thread.sleep(1L);
            } catch (Exception e) {
                System.out.println("文件"+fileName + "上传失败");
                //e.printStackTrace();
            }

            return Result.success(uploaded_file);
        }
    }
    @GetMapping("/view")
    public void viewFile(@RequestParam("path") String flagAndName, HttpServletResponse response) {
        try {
            System.out.println("收到要观看的文件的消息");

            // 拼接完整路径：即服务器上保存的文件的绝对路径
            String fullPath = filePath + flagAndName;
            //String fullPath = "E:\\个人文件和计划\\个人开发的程序和项目\\在线课程项目软件所在地\\CourseMgnSystem/file/courseware/video/1748085943862-JDX.mp4.mp4";
            System.out.println(fullPath);

            // 创建文件对象
            File file = new File(fullPath);

            // 如果文件不存在，返回 404 状态码
            if (!file.exists()) {
                System.out.println("找不到文件");
                response.setStatus(HttpServletResponse.SC_NOT_FOUND); // 404
                return;
            }

            // 根据文件的路径自动推断 MIME 类型，例如 application/pdf、video/mp4 等
            String mimeType = java.nio.file.Files.probeContentType(file.toPath());;

            // 设置响应的 Content-Type，默认为 application/octet-stream（二进制流）
            response.setContentType(mimeType != null ? mimeType : "application/octet-stream");

            // 如果设置内容呈现方式为 inline 表示“内联显示”，例如 PDF 会在浏览器中直接预览
            // attachment 则表示强制下载
            response.setHeader("Content-Disposition", "");

            // 使用工具类将文件内容写入到响应的输出流中，完成文件传输
            FileCopyUtils.copy(new FileInputStream(file), response.getOutputStream());

        } catch (IOException e) {
            // 出现 IO 异常时，返回 500 服务器内部错误
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR); // 500
        }
    }
    @GetMapping("/getInfo/{fileID}")
    public Result getFilesInfo(@PathVariable int fileID) {
        Files the_result = fileService.getFileInfo(fileID);

        if (the_result != null) {
            return Result.success(the_result);
        }

        return Result.error("找不到查找的文件");
    }
    /*
    @PutMapping("/rename/{fileID}")
    public Result renameFile(@PathVariable int fileID, @RequestParam String newName) {
        //fileService.renameFile(fileID, newName);
        return return Result.success(cs);
    }
    */
    @DeleteMapping("/delete/{fileID}")
    public Result deleteFile(@PathVariable int fileID) {
        fileService.deleteFile(fileID);
        return Result.success("File deleted successfully");
    }

}
