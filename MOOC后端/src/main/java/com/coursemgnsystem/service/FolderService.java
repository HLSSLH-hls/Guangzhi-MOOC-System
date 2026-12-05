package com.coursemgnsystem.service;

import com.coursemgnsystem.common.Result;
import com.coursemgnsystem.dao.FolderDao;
import com.coursemgnsystem.entity.filesystem.Folders;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

@Service
public class FolderService {

    @Resource
    private FolderDao folderDao;
    public List<Folders> listFolders(Integer parentFolderId){
        //todo 2024-12-31
        return folderDao.listFolders(parentFolderId);
    }

    public void createFolder(Folders folder){
        folderDao.insertSelective(folder);
    }
    // 下载文件夹为ZIP文件的函数
    public Result downloadFolderAsZip(String folderPath) {
        //todo 2024-12-31
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(); // 创建一个字节数组输出流，用于在内存中存储ZIP文件
            ZipOutputStream zipOutputStream = new ZipOutputStream(byteArrayOutputStream); // 创建一个ZIP输出流，将ZIP文件写入字节数组输出流

            Path sourcePath = Paths.get(folderPath); // 将文件夹路径转换为Path对象

            // 遍历文件夹及其子文件夹中的所有文件
            Files.walk(sourcePath) // 递归地遍历文件夹
                    .filter(path -> !Files.isDirectory(path)) // 过滤掉文件夹，只保留文件
                    .forEach(path -> { // 对每个文件执行以下操作
                        ZipEntry zipEntry = new ZipEntry(sourcePath.relativize(path).toString()); // 创建一个ZIP条目，使用相对路径作为名称
                        try {
                            zipOutputStream.putNextEntry(zipEntry); // 将ZIP条目添加到ZIP输出流
                            zipOutputStream.write(Files.readAllBytes(path)); // 将文件内容写入ZIP输出流
                            zipOutputStream.closeEntry(); // 关闭当前ZIP条目
                        } catch (IOException e) {
                            // Handle exceptions
                        }
                    });

            zipOutputStream.close(); // 关闭ZIP输出流
            byte[] zipBytes = byteArrayOutputStream.toByteArray(); // 将字节数组输出流中的数据转换为字节数组

            return Result.success(zipBytes); // 返回一个包含ZIP文件字节数组的Result对象
        } catch (IOException e) {
            // Handle exceptions and return error result
            return Result.error(e.getMessage()); // 返回一个包含错误信息的Result对象
        }

        //未来在历史行为记录表加入相应记录
    }
    @Transactional
    public void renameFolder(Integer folderId, String newName){
        //todo 2024-12-31
        Folders folder = new Folders();
        folder.setFolderID(folderId);
        folder.setFolderName(newName);
        folderDao.updateByPrimaryKeySelective(folder);
    }
    @Transactional
    public void deleteFolder(Integer folderId){}

    @Transactional
    public void moveFolder(Integer folderId, Integer newFolderId){

    }

}
