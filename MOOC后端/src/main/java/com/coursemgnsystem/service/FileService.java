package com.coursemgnsystem.service;

import com.coursemgnsystem.dao.CoursesDao;
import com.coursemgnsystem.dao.FileDao;
import com.coursemgnsystem.entity.filesystem.Files;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.io.File;
import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.List;

@Service
public class FileService {

    @Resource
    private FileDao filesDao;

    public List<Files> listFiles(Integer folderId){
        //todo 2024-12-31
        return filesDao.listFiles(folderId);

    }
    public void uploadFile(Files file){
        filesDao.insertSelective(file);
    }
    public Files getFileInfo(Integer fileId) {
        //todo 2024-12-31

        return filesDao.selectByPrimaryKey(fileId);
    }
    @Transactional
    void moveFile(Integer fileId, Integer targetFolderId){

    }
    @Transactional
    public void renameFile(Integer fileId, String newName) {
        //todo 2024-12-31
        // 使用MyBatis Generator生成的默认方法
        Files file = new Files();
        file.setFileId(fileId);
        file.setFileName(newName);
        filesDao.updateByPrimaryKeySelective(file);
    }
    @Transactional
    public void deleteFile(Integer fileId) {
        // 1. 获取文件对象（用于获得文件路径）
        Files file = filesDao.selectByPrimaryKey(fileId);
        if (file != null && file.getFilePath() != null) {
            File fileTest = new File(file.getFilePath()); // 相对路径
            //System.out.println("文件所在位置绝对路径:  "+fileTest.getAbsolutePath()); // 打印出来查看真实位置
            //System.out.println("文件所在位置绝对路径:  "+System.getProperty("user.dir")+file.getFilePath());
            File physicalFile = new File(System.getProperty("user.dir")+file.getFilePath());

            // 2. 删除物理文件
            if (physicalFile.exists()) {
                boolean deleted = physicalFile.delete();
                if (!deleted) {
                    throw new RuntimeException("物理文件删除失败：" + file.getFilePath());
                }
            }
        }
        // 3. 删除数据库记录
        filesDao.deleteByPrimaryKey(fileId);
    }


    public void copyPhysicalFile(String srcPath, String destPath){
        try {
            Path source = Paths.get(srcPath);
            Path target = Paths.get(destPath);
            java.nio.file.Files.createDirectories(target.getParent());
            java.nio.file.Files.copy(source, target, StandardCopyOption.REPLACE_EXISTING);
        } catch (IOException e) {
            throw new RuntimeException("文件复制失败: " + srcPath + " → " + destPath, e);
        }
    }
//    List<Files> filterFilesByCourseWareType(String courseWareType){
//        return null;
//    }
}
