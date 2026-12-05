package com.coursemgnsystem.controller;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.poi.excel.ExcelReader;
import cn.hutool.poi.excel.ExcelUtil;
import cn.hutool.poi.excel.ExcelWriter;
import com.coursemgnsystem.common.Result;
import com.coursemgnsystem.entity.User;
import com.coursemgnsystem.entity.UserType;
import com.coursemgnsystem.exception.CustomException;
import com.coursemgnsystem.service.UserService;
import jakarta.annotation.Resource;
import jakarta.servlet.ServletOutputStream;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.sound.midi.SysexMessage;
import java.io.InputStream;
import java.sql.Timestamp;
import java.util.*;

import static cn.hutool.poi.excel.sax.AttributeName.t;

@CrossOrigin
@RestController
@RequestMapping("/user")
public class UserController {

    @Resource
    private UserService the_user;
    @Autowired
    private UserService userService;

    @PostMapping("/register")
    public Result registerUser(@RequestBody User user) {
        //1，非空判断
        //2. 已经注册了的，返回“已经注册”的信息
        //3. 没有注册的，注册这个用户的信息
        the_user.register(user);
        return Result.success(user);
    }

    @PostMapping("/login")
    public Result loginUser(@RequestBody User user) {

        System.out.println("到达controller for login");
        System.out.println(user);
        //user.displayAllFeature();

        User user_result = the_user.login(user);

        return Result.success(user_result);
    }

    @GetMapping("/find_by_id")
    public Result findById(@RequestParam Integer id) {
        return Result.success(the_user.findById(id));
    }

    @PostMapping("/find_by_username/{current_offset}/{page_size}")
    public Result findByUserName(@RequestBody User user,
                                 @PathVariable("current_offset") Integer offset,
                                 @PathVariable("page_size") Integer page_size) {
        System.out.println("find by user name");

        Result userList = the_user.findByUserName(user.getName(),false,true,offset,page_size);
        if(userList != null){
            //System.out.println("成功findUserByName");
            return userList;
        }
        return null;
    }
    @PostMapping("/find_by_usernameAndRole/{current_offset}/{page_size}")
    public Result findByUsernameAndRole(@RequestBody User user,
                                        @PathVariable("current_offset") Integer offset,
                                        @PathVariable("page_size") Integer page_size) {
        Result userList = the_user.findByUserNameAndRole(user.getName(),user.getUsercategory(),false,true,offset,page_size);
        if(userList != null){
            return userList;
        }
        return null;
    }

    @PostMapping("/update")
    public Result update(@RequestBody User user) {
        the_user.updateUser(user);
        return Result.success(user);
    }

    @DeleteMapping("/soft_delete/{id}")
    public Result softDelete(@PathVariable Integer id) {
        User user = new User();
        user.setId(id);
        user.setIs_active(false);
        the_user.updateUser(user);
        return Result.success(user);
    }
    @DeleteMapping("/recover_soft_delete/{id}")
    public Result recoverFromDelete(@PathVariable Integer id) {
        User user = new User();
        user.setId(id);
        user.setIs_active(true);
        the_user.updateUser(user);
        return Result.success(user);
    }

    @GetMapping("/generate_test")
    public Result generateTest() {
        the_user.generateAndInsertUsers(80);
        return Result.success();
    }

    @PutMapping("/batch_delete")
    public Result batchDelete(@RequestBody List<User> users) {
        for(User user : users){
            User to_soft_delete = new User();
            to_soft_delete.setId(user.getId());
            to_soft_delete.setIs_active(false);
            the_user.updateUser(to_soft_delete);


        }
        return Result.success();
    }

    //批量导出用户excel
    @PostMapping("/batch_export")
    public void Export(@RequestBody List<User> users, HttpServletResponse response) {

        // 1. 定义 List<Map<String, Object>> 来存放映射后的数据
        List<Map<String, Object>> dataList = new ArrayList<>();

        // 2. 遍历每一条数据，映射成 Map<String, Object>
        for (User user : users) {
            //user.displayAllFeature();
            Map<String, Object> map = new LinkedHashMap<>();
            map.put("用户名称", user.getName());
            map.put("密码", user.getPassword());
            map.put("用户信息", user.getUser_info());
            map.put("用户类型", user.getUsercategory());
            map.put("联系方式", user.getContact_info());
            map.put("是否被软删除", !user.getIs_active());
            map.put("创建时间", user.getCreate_time());

            dataList.add(map);
        }

        // 3. 创建 ExcelWriter，并写入数据
        try (ExcelWriter writer = ExcelUtil.getWriter(true)) {
            writer.write(dataList, true);

            // 4. 设置响应头并写出 Excel 文件
            response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
            response.setHeader("Content-Disposition", "attachment;filename=course_export.xlsx");
            ServletOutputStream out = response.getOutputStream();
            writer.flush(out, true);

            //writer.close();
            //out.close();

        } catch (Exception e) {
            e.printStackTrace();

        }

    }

     
     //导出所有用户数据
    @GetMapping("/export_all")
    public void export_all( HttpServletResponse response) {

        System.out.println("批量输出所有用户信息");
        // 1. 从数据库中查询出所有数据
        List<User> userList = userService.getAll();

        // 2. 定义 List<Map<String, Object>> 来存放映射后的数据
        List<Map<String, Object>> dataList = new ArrayList<>();

        // 3. 遍历每一条数据，映射成 Map<String, Object>
        for (User user : userList) {
            //user.displayAllFeature();
            Map<String, Object> map = new LinkedHashMap<>();
            map.put("用户名称", user.getName());
            map.put("密码", user.getPassword());
            map.put("用户信息", user.getUser_info());
            map.put("用户类型", user.getUsercategory());
            map.put("联系方式", user.getContact_info());
            map.put("是否启用", user.getIs_active());
            map.put("创建时间", user.getCreate_time());

            dataList.add(map);
        }

        // 4. 创建 ExcelWriter，并写入数据
        try (ExcelWriter writer = ExcelUtil.getWriter(true)) {
            writer.write(dataList, true);

            // 5. 设置响应头并写出 Excel 文件
            response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
            response.setHeader("Content-Disposition", "attachment;filename=course_export.xlsx");
            ServletOutputStream out = response.getOutputStream();
            writer.flush(out, true);
            writer.close();
            out.close();
        } catch (Exception e) {
            e.printStackTrace();

        }

    }

    //导入数据
    @PostMapping("/import")
    public Result importExcel(MultipartFile file) {
        try (InputStream in = file.getInputStream()) {
            ExcelReader reader = ExcelUtil.getReader(in);

            // 1. 设置列名别名映射（Excel列头 -> Java字段）
            reader.addHeaderAlias("用户名称", "username");
            reader.addHeaderAlias("密码", "password");
            reader.addHeaderAlias("用户信息", "user_info");
            reader.addHeaderAlias("用户类型", "usercategory");
            reader.addHeaderAlias("联系方式", "contact_info");
            reader.addHeaderAlias("是否启用", "is_active");

            // 2. 读取Excel内容
            List<Map<String, Object>> dataList = reader.readAll();

            List<User> userList = new ArrayList<>();

            for (Map<String, Object> map : dataList) {
                User user = new User();

                user.setUsername((String) map.get("username"));
                user.setPassword(String.valueOf(map.get("password")));
                user.setUsercategory(UserType.valueOf(map.get("usercategory").toString()));
                user.setUser_info((String) map.get("user_info"));

                // 枚举类型转换
                String categoryStr = (String) map.get("usercategory");

                user.setContact_info(String.valueOf(map.get("contact_info")));

                // 布尔值处理（如：是/否 或 true/false）
                String activeStr = String.valueOf(map.get("is_active"));
                user.setIs_active("是".equals(activeStr) || "true".equalsIgnoreCase(activeStr));

                //user.displayAllFeature();

                userList.add(user);
            }





            List<String> failList = new ArrayList<>();
            int successCount = 0;
            // 3. 保存到数据库
            for(int i = 0; i < userList.size(); i++){
                try{
                    User test_user = userList.get(i);
                    //test_user.displayAllFeature();
                    userService.register(test_user);
                }catch(Exception registerE) {
                    failList.add("第 " + (i + 2) + " 行失败：" + registerE.getMessage());
                }

            }
            for(String fail : failList){
                System.out.println(fail);
            }


            return Result.success("导入完成，成功 " + String.valueOf(successCount) + " 条，失败 " + String.valueOf(failList.size()) + " 条");
        } catch (Exception e) {
            e.printStackTrace();
            return Result.error("导入失败");
        }
    }
}

