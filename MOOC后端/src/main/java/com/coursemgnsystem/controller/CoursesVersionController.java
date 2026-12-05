package com.coursemgnsystem.controller;


import com.coursemgnsystem.common.Result;
import com.coursemgnsystem.dtos.courseHomePageRequest;
import com.coursemgnsystem.dtos.courseSearchParams;
import com.coursemgnsystem.entity.User;
import com.coursemgnsystem.entity.course.CourseSection;
import com.coursemgnsystem.entity.course.Courses;
import com.coursemgnsystem.entity.course.CoursesVersion;
import com.coursemgnsystem.entity.course.Courseware;
import com.coursemgnsystem.entity.filesystem.Files;
import com.coursemgnsystem.service.*;
import com.fasterxml.jackson.databind.annotation.JsonAppend;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.net.URLEncoder;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

@CrossOrigin
@RestController
@RequestMapping("/course_version")
public class CoursesVersionController {

    @Resource
    private CoursesVersionService coursesVersionService;
    @Resource
    private CoursesService coursesService;
    @Autowired
    private CoursewareService coursewareService;
    @Autowired
    private FileService fileService;
    @Resource
    private CourseSectionService courseSectionService;
    @Resource
    private CourseExportService courseExportService;


    @GetMapping("/courseSelection")
    public Result courseSelection() {
        List<CoursesVersion> cs = coursesVersionService.getAllCourses();
        return Result.success(cs);
    }

    @GetMapping("/getCourseById/{id}")
    public Result getCourseById(@PathVariable int id) {
        CoursesVersion cs = coursesVersionService.selectById(id);
        if(cs != null){
            return Result.success(cs);
        }
        return Result.error("没找到单个课程");
    }

    @PostMapping("/search")
    public Result findCourseBySearch(@RequestBody courseSearchParams courseSearchRequest) {
        //System.out.println(courseSearchRequest.toString());

        //System.out.println(cs.get(0).getPublishedStatus());

        return coursesVersionService.findCoursesBySearch(courseSearchRequest);
    }

    @PostMapping("/search_in_main_page")
    public Result findCourseBySearchInMainPage(@RequestBody courseHomePageRequest courseSearchRequest) {
        return coursesVersionService.findCoursesBySearchInMainPage(courseSearchRequest);
    }
    @PostMapping("/add_course")
    public Result addCourse(@RequestBody CoursesVersion coursesVersion) {
        //对于新的课程，要生成课程
        Courses course = new Courses();
        coursesService.saveCourse(course);
//        System.out.println("到达controller for save, 去新增课程了");
        coursesVersion.setCourseId(course.getCourseId());
        coursesVersionService.saveCourse(coursesVersion);
        return Result.success();
    }
    @PostMapping("/add_new_course_version")
    public Result addCourseVersion(@RequestBody CoursesVersion coursesVersion) {
//        System.out.println("到达controller for save");
//        System.out.println(coursesVersion);
//        System.out.println(coursesVersion.getCourseName());//打印结果为null
//        System.out.println(coursesVersion.getTeacherName());//打印结果为null
//        System.out.println(coursesVersion.getCourseCode());
        coursesVersionService.saveCourse(coursesVersion);
        return Result.success();
    }

    @PostMapping("/update")
    public Result update(@RequestBody CoursesVersion coursesVersion) {
//        System.out.println("到达controller for update");
//        System.out.println(coursesVersion);
//        System.out.println(coursesVersion.getCourseName());//打印结果为null
//        System.out.println(coursesVersion.getTeacherName());//打印结果为null
//        System.out.println(coursesVersion.getCourseCode());
        Integer affected_rows = coursesVersionService.updateCourse(coursesVersion);
//        System.out.println(affected_rows);
        return Result.success(affected_rows>0?1:0);
    }

    @DeleteMapping("/delete/{id}")
    public Result delete(@PathVariable Integer id) {
//        System.out.println(id);
        coursesVersionService.deleteCourse(id);
        return Result.success();
    }

    @PutMapping("/batch_delete")
    public Result batchDelete(@RequestBody List<CoursesVersion> courseVersions) {
        for(CoursesVersion cv : courseVersions){
            CoursesVersion to_soft_delete = new CoursesVersion();
            to_soft_delete.setCourseVersionId(cv.getCourseId());
            to_soft_delete.setIsdeleted(true);
            coursesVersionService.updateCourse(to_soft_delete);


        }
        return Result.success();
    }
    @GetMapping("/copy_to_newVersion/{courseversion_Id}")
    public Result copyToNewVersion(@PathVariable Integer courseversion_Id) {


        //开始
//        System.out.println("开始复制课程版本，源版本ID: " + courseversion_Id);

        //在管理员允许教师发布后，新建一个courseversion，版本号+1，然后将与之相关的courseSection,courseware,file全部copy一份,包括文件
        CoursesVersion oldVersion = coursesVersionService.selectById(courseversion_Id);
        CoursesVersion newVersion = new CoursesVersion();
        BeanUtils.copyProperties(oldVersion, newVersion, "courseVersionId", "versionNumber","publishedStatus","isdeleted","createTime","lastUpdated");
        newVersion.setVersionNumber(oldVersion.getVersionNumber() + 1);
        //System.out.println(newVersion.getCourseVersionId());
        newVersion.setIsdeleted(false);
        newVersion.setPublishedStatus("NOT_PUBLISHED");
        newVersion.setCreateTime(new Timestamp(System.currentTimeMillis()));
        newVersion.setLastUpdated(new Timestamp(System.currentTimeMillis()));
        coursesVersionService.saveCourse(newVersion);

        //System.out.println("新版本创建成功，版本号: " + newVersion.getVersionNumber() + ", ID: " + newVersion.getCourseVersionId());

        //复制课件
        Map<Integer, Integer> coursewareIdMap = new HashMap<>();
        List<Courseware> oldCoursewares = courseSectionService.getCoursewareListFromCourseSection(courseversion_Id);
        for (Courseware cw : oldCoursewares) {
            Integer oldId = cw.getId();
            Courseware newCw = new Courseware();
            BeanUtils.copyProperties(cw, newCw, "id");
            coursewareService.addCourseware(newCw);
            coursewareIdMap.put(oldId, newCw.getId());
            //System.out.println("课件复制成功，旧ID: " + oldId + ", 新ID: " + newCw.getId());
        }

        //复制对应的文件
        Map<Integer, Integer> fileIdMap = new HashMap<>();
        for (Courseware cw : oldCoursewares) {
            if (cw.getFileId() != null) {
                Files file = fileService.getFileInfo(cw.getFileId());
                Files newFile = new Files();
                BeanUtils.copyProperties(file, newFile, "fileId");
                //创建新文件的时间戳
                String fileFlag = String.valueOf(System.currentTimeMillis());
                String fileFlagName = fileFlag+"-"+newFile.getFileName();
                newFile.setFile_flag(fileFlag);
                newFile.setFileNameIncludeFlag(fileFlagName);

                String filePath = System.getProperty("user.dir")+file.getFilePath();
                // 提取目录路径
                Path originalPath = Paths.get(file.getFilePath());

                Path directory = originalPath.getParent(); // 提取目录部分

                // 拼接新路径
                Path newPath = directory.resolve(fileFlagName);

                newFile.setFilePath(newPath.toString());



                //然后物理复制
                fileService.copyPhysicalFile(filePath, System.getProperty("user.dir")+newFile.getFilePath());
                //更新数据库
                fileService.uploadFile(newFile);
                fileIdMap.put(file.getFileId(), newFile.getFileId());

                //System.out.println("文件复制成功，旧ID: " + file.getFileId() + ", 新ID: " + newFile.getFileId());
                //System.out.println("文件路径: 原始路径 = " + file.getFilePath() + ", 新路径 = " + newFile.getFilePath());

            }
        }

        List<CourseSection> oldSections = courseSectionService.getCourseSectionById(courseversion_Id);
        for (CourseSection oldSec : oldSections) {
            CourseSection newSec = new CourseSection();
            BeanUtils.copyProperties(oldSec, newSec, "section_id");
            //更新课程章节的新课程版本的ID
            newSec.setCourseId(newVersion.getCourseVersionId());
            Integer newCoursewareId = coursewareIdMap.get(oldSec.getCoursewareId());
            //更新课程章节的新对应的courseware的ID
            if(newCoursewareId != null){
                newSec.setCoursewareId(newCoursewareId);
            }

            courseSectionService.addCourseSection(newSec);
            //System.out.println("章节复制成功，旧章节ID: " + oldSec.getSection_id() +
                    //", 新章节引用课件ID: " + newCoursewareId + ", 新章节绑定课程版本ID: " + newSec.getCourseId());

        }
        //System.out.println("课程版本复制完成，最终新版本ID: " + newVersion.getCourseVersionId());
        return Result.success();
    }
//    @GetMapping("/rollback_edit/{courseversion_Id")
//    public Result rollbackEdit(@PathVariable Integer courseversion_Id) {
//        //在管理员允许教师勘误后，可以将当前版本的所有内容回滚到上一个版本中，
//        return Result.success();
//    }

    @GetMapping("courseExport")
    public void courseExport(@RequestParam("courseVersionId") Integer courseVersionId,
                             @RequestParam("includeExcel") Integer includeExcel, HttpServletResponse response) throws IOException {
        // 调用 Service 层生成 ZIP 文件
        File zipFile = courseExportService.exportCourseAsZip(courseVersionId, includeExcel);

        // 设置响应头，告知浏览器这是个附件下载
        response.setContentType("application/zip");
        response.setHeader("Content-Disposition",
                "attachment; filename=" + URLEncoder.encode(zipFile.getName(), "UTF-8"));

        // 将 ZIP 文件写入响应输出流
        try (OutputStream out = response.getOutputStream();
             FileInputStream in = new FileInputStream(zipFile)) {
            byte[] buffer = new byte[8192];
            int len;
            while ((len = in.read(buffer)) != -1) {
                out.write(buffer, 0, len);
            }
            out.flush();
        } finally {
            // 清理临时文件
            zipFile.delete();
        }
    }

    @PostMapping("/importStructure")
    public Result importCourseStructure(
            @RequestParam("file") MultipartFile file,
            @RequestParam("courseVersionId") Integer courseVersionId) {
        File tempFile = null;
        try {
            // 1. 将 MultipartFile 转为临时 File
            String suffix = Objects.requireNonNull(file.getOriginalFilename())
                    .substring(file.getOriginalFilename().lastIndexOf('.'));
            tempFile = File.createTempFile("catalogue_", suffix);
            file.transferTo(tempFile);

            //System.out.println("生成了临时文件，开始进入service层");
            // 2. 调用 service 层
            courseExportService.importCourseStructureFromCatalogueFile(tempFile, courseVersionId);

            return Result.success("课程结构导入成功");

        } catch (IOException e) {
            e.printStackTrace();
            return Result.error("文件解析失败：" + e.getMessage());
        } catch (IllegalArgumentException e) {
            // 用于验证失败时主动抛出的异常
            return Result.error("验证失败：" + e.getMessage());
        } catch (Exception e) {
            // 兜底异常
            e.printStackTrace();
            return Result.error("导入过程出错：" + e.getMessage());
        } finally {
            // 3. 删除临时文件
            if (tempFile != null && tempFile.exists()) {
                tempFile.delete();
            }
        }
    }







}