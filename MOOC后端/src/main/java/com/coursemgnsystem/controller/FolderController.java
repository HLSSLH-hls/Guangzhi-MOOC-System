package com.coursemgnsystem.controller;


import cn.hutool.core.io.FileUtil;
import com.coursemgnsystem.common.Result;
import com.coursemgnsystem.dtos.FileUploadRequest;
import com.coursemgnsystem.dtos.FolderCreateRequest;
import com.coursemgnsystem.entity.filesystem.Files;
import com.coursemgnsystem.entity.filesystem.Folders;
import com.coursemgnsystem.service.FileService;
import com.coursemgnsystem.service.FolderService;
import com.coursemgnsystem.utils.FileUtils;
import jakarta.annotation.Resource;
import org.apache.tika.mime.MimeTypeException;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;

@CrossOrigin
@RestController
@RequestMapping("/folders")
public class FolderController {

    @Resource
    private FolderService folderService;

    private static final String filePath = System.getProperty("user.dir") + "/file/users/";//root ID是用户的id
    private FileService fileService;

    @PostMapping("/create")
    public Result createFolder(@ModelAttribute FolderCreateRequest folderCreateRequest) throws IOException {
        synchronized (FolderController.class) {
            Folders folder = new Folders();
            // 更改为您的存储路径
            String flag = String.valueOf(System.currentTimeMillis());
            String folderName = folderCreateRequest.getFolderName();
            String folderName_withFlag = folderName + flag;
            String folderPath = filePath+folderCreateRequest.getFolderPath() + folderName_withFlag;

            try {
                //如果这个路径没有被创建过，则创建该路径
                if (!FileUtil.isDirectory(folderPath)){
                    FileUtil.mkdir(folderPath);
                }

                System.out.println(folderPath);
                //业务层相关操作，用于数据库记录增添


                folder.setFolderName(folderName);
                folder.setFolderFlag(flag);
                folder.setFolderNameIncludeFlag(folderName_withFlag);
                folder.setParentFolderID(folderCreateRequest.getParentFolderId());

                folderService.createFolder(folder);



                //调试信息
                System.out.println("文件夹"+folderName + " 创建成功");


                Thread.sleep(1L);
            } catch (Exception e) {
                System.out.println("文件夹"+folderName + " 创建失败");
                //e.printStackTrace();
            }

            return Result.success(folder);
        }
    }
    @GetMapping("/folder/{folderID}")
    public Result DownloadFolder(@PathVariable int folderID) {
        return folderService.downloadFolderAsZip("");
    }
    /*
    @PutMapping("/rename/{fileID}")
    public Result renameFile(@PathVariable int fileID, @RequestParam String newName) {
        //fileService.renameFile(fileID, newName);
        return return Result.success(cs);
    }

    @DeleteMapping("/{fileID}")
    public Result deleteFile(@PathVariable int fileID) {
        fileService.deleteFile(fileID);
        return ResponseEntity.ok("File deleted successfully");
    }*/

}
