package com.coursemgnsystem.service;


import com.coursemgnsystem.common.Result;
import com.coursemgnsystem.dao.UserDao;
import com.coursemgnsystem.entity.User;
import com.coursemgnsystem.entity.UserType;
import com.coursemgnsystem.exception.CustomException;
import com.coursemgnsystem.utils.JwTokenUtil;
import jakarta.annotation.Resource;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.regex.Pattern;
import java.util.stream.IntStream;

@Service
public class UserService {

    @Resource
    private UserDao userDao;

    private void checkNull(User user){
        // 非空判断
        if (user == null) {
            System.out.println("空用户实体");
            throw new CustomException("得到空用户实体");
        }
        String user_name = user.getName();
        String password = user.getPassword();
        UserType role = user.getUsercategory();
        if (user_name == null || password == null || role == null) {
            System.out.println("null属性值");
            throw new CustomException("用户名，密码和角色不能为null");
        }
        // 判断用户名和密码是否为空值
        if (user_name.equals("") || password.equals("")) {
            System.out.println("用户名或密码为空");
            throw new CustomException("用户名或密码不能为空");
        }
    }

    private void validateUsername(String username) {
        if (username.length() < 2 || username.length() > 30) {
            throw new CustomException("用户名长度必须在4到30个字符之间");
        }
        if (!Pattern.matches("^[\\p{L}0-9@_\\-]+$", username)) {
            throw new CustomException("用户名只能包含字母、数字、@、_、-");
        }
    }

    private void validatePassword(String password) {
        if (password.length() < 4 || password.length() > 15) {
            throw new CustomException("密码长度必须在4到15个字符之间");
        }
    }


    public Integer register(User user) {

        //调试
        System.out.println("到达service_register");
        System.out.println("得到的数据\n");
        //非空检查
        checkNull(user);

        String user_name = user.getName();
        String password = user.getPassword().strip();
        UserType role = user.getUsercategory();

        validateUsername(user_name);
        validatePassword(password);

        Map<String, Object> params = new HashMap<>();
        params.put("userName", user_name);
        params.put("username_exactMatch", true);
        params.put("userRole", role);

        Result fetchedUser = findByUserNameAndRole(user_name,role,true,false,null,null);

        // 已经注册了的，返回“已经注册”的信息
        if (fetchedUser != null) {
            throw new CustomException("该用户名和身份已注册");
        }

        //user.displayAllFeature();
        //没有注册的，注册这个用户的信息
        userDao.insertUser(user);

        return user.getId();


    }

    public User login(User user){
        // 调试
        System.out.println("到达service_login");
        System.out.println("得到的数据\n");
        // 非空检查
        checkNull(user);

        String user_name = user.getName();
        String password = user.getPassword();
        UserType role = user.getUsercategory();

        validateUsername(user_name);
        validatePassword(password);

        Map<String, Object> params_for_login = new HashMap<>();
        params_for_login.put("userName", user_name);
        params_for_login.put("username_exactMatch", true);
        params_for_login.put("userPassword", password);
        params_for_login.put("userRole", role);

        List<User> userList = userDao.findBySelective(params_for_login);

        // 查询没有相关用户信息的，返回“用户名或密码错误”
        if (userList == null || userList.isEmpty()) {
            throw new CustomException("用户名、密码或身份错误。如未注册，请先注册");
        }
        // 检查可能的唯一性破坏的问题
        if (userList.size() != 1) {
            throw new CustomException("多个相同的用户名-密码-身份，可能出现了某些后端错误");
        }
        // 如果被标记为软删除，则不允许登录
        if (userList.get(0).getIs_active() == false){
            throw new CustomException("该账户已被注销，不允许登录");
        }

        User to_return = userList.get(0);
        //to_return.displayAllFeature();
        String token = JwTokenUtil.genToken(to_return.getId().toString(),password);
        to_return.setToken(token);
        return to_return;

    }
    public List<User> getAll(){
        return userDao.selectAll();
    }
    //查找唯一用户
    public User findById(Integer id) {
        Map<String, Object> params_for_id_search = new HashMap<>();
        params_for_id_search.put("id", id);
        List<User> userList = userDao.findBySelective(params_for_id_search);
        if (userList == null || userList.isEmpty()) {
            return null;
        }

        return userList.get(0);
    }

    public Result findByUserName(String userName, boolean username_exactMatch, boolean excludeAdmin, Integer offset, Integer pagesize) {
        Map<String, Object> params = new HashMap<>();
        params.put("userName", userName);
        params.put("username_exactMatch", username_exactMatch);
        params.put("excludeAdmin", excludeAdmin);
        Long pageCount = userDao.countBySelective(params);
        params.put("offset", offset);
        params.put("pageSize", pagesize);
        List<User> userList = userDao.findBySelective(params);
        if (userList == null || userList.isEmpty()) {
            return null;
        }
        Result result = Result.success(userList);
        result.setPageTotal(pageCount);
        System.out.println(result.getPageTotal());
        return result;
    }

    public Result findByUserNameAndRole(String userName, UserType role, boolean username_exactMatch,boolean excludeAdmin,Integer offset, Integer pagesize) {
        Map<String, Object> params = new HashMap<>();
        params.put("userName", userName);
        params.put("userRole", role);
        params.put("username_exactMatch", username_exactMatch);
        params.put("excludeAdmin", excludeAdmin);
        Long pageCount = userDao.countBySelective(params);
        params.put("offset", offset);
        params.put("pageSize", pagesize);
        List<User> userList = userDao.findBySelective(params);
        if (userList == null || userList.isEmpty()) {
            return null;
        }
        Result result = Result.success(userList);
        result.setPageTotal(pageCount);
        return result;
    }

    // 更新用户信息
    public void updateUser(User user) {
        if (user.getId() == null) {
            throw new IllegalArgumentException("用户ID不能为空");
        }
        //user.displayAllFeature();
        userDao.updateUserSelective(user);
    }

    // 删除用户
    public void deleteUser(Integer id) {
        if (id == null) {
            throw new IllegalArgumentException("用户ID不能为空");
        }
        userDao.deleteUserById(id);
    }



    public void generateAndInsertUsers(int number_of_user) {
        if(number_of_user >= 1 && number_of_user <= 1000){
            IntStream.range(0, number_of_user).forEach(i -> {
                User user = new User();
                user.setUsername(generateRandomUsername());
                user.setPassword(generateRandomPassword());
                user.setUser_info(""); // Assuming no user info is needed
                user.setUsercategory(generateRandomUserCategory());
                user.setContact_info(generateRandomContactInfo());
                userDao.insertUser(user);
            });

        }

    }

    private String generateRandomUsername() {
        String prefix = "User";
        String suffix = String.format("%05d", new Random().nextInt(100000));
        return prefix + suffix;
    }

    private String generateRandomPassword() {
        String characters = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
        StringBuilder password = new StringBuilder();
        Random random = new Random();
        for (int i = 0; i < 8; i++) {
            int index = random.nextInt(characters.length());
            password.append(characters.charAt(index));
        }
        return password.toString();
    }

    private UserType generateRandomUserCategory() {
        Random random = new Random();
        // 只包含 Teacher 和 Learner
        UserType[] availableTypes = {UserType.Teacher, UserType.Learner};
        return availableTypes[random.nextInt(availableTypes.length)];
    }

    private String generateRandomContactInfo() {
        Random random = new Random();
        // 中国大陆手机号码通常以 13x, 14x, 15x, 17x, 18x 开头
        String[] mobilePrefixes = {"13", "14", "15", "17", "18"};
        String prefix = mobilePrefixes[random.nextInt(mobilePrefixes.length)];
        // 生成剩余的 9 位数字
        String suffix = String.format("%09d", random.nextInt(1000000000));
        return "phone:" + prefix + suffix;
    }
}
