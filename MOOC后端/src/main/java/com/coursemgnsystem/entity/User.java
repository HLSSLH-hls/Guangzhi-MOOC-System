package com.coursemgnsystem.entity;

import javax.persistence.*;
import java.sql.Timestamp;


@Table(name = "users")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "Username")
    private String username;
    @Column(name = "Password")
    private String password;
    @Column(name = "User_info")
    //it could up to 4096 byte length
    private String user_info;
    @Column(name = "UserType")
    @Enumerated(EnumType.STRING)
    private UserType usercategory;
    @Column(name = "IsActive")
    private Boolean is_active;
    @Column(name = "contact_info")
    private String contact_info;//联系方式
    @Column(name = "DeletedAt")
    private Timestamp delete_time;
    @Column(name = "CreatedAt", nullable = false)
    private Timestamp create_time;
    @Transient
    private String token;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return username;
    }

    public void setName(String name) {
        this.username = name;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public UserType getUsercategory() {
        return usercategory;
    }

    public void setUsercategory(UserType usercategory) {
        this.usercategory = usercategory;
    }

    public void setIs_active(Boolean is_active) {
        this.is_active = is_active;
    }

    public Timestamp getDelete_time() {
        return delete_time;
    }

    public void setDelete_time(Timestamp delete_time) {
        this.delete_time = delete_time;
    }

    public void displayAllFeature(){
        // 打印用户的所有属性
        System.out.println("User ID: " + id);
        System.out.println("User's name are : " + username);
        System.out.println("User's info are : " + user_info);
        System.out.println("Password: " + password);
        System.out.println("User Type: " + usercategory);
        System.out.println("Is Active: " + is_active);
        if (create_time != null) {
            System.out.println("Created At: " + create_time);
        } else {
            System.out.println("User has not yet created");
        }
        if (delete_time != null) {
            System.out.println("Deleted At: " + delete_time);
        } else {
            System.out.println("User has not been deleted");
        }
        // 如果有其他属性，也可以在这里打印
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getUser_info() {
        return user_info;
    }

    public void setUser_info(String user_info) {
        this.user_info = user_info;
    }

    public Timestamp getCreate_time() {
        return create_time;
    }

    public void setCreate_time(Timestamp create_time) {
        this.create_time = create_time;
    }
    public Boolean getIs_active() {
        return is_active;
    }

    public String getContact_info() {
        return contact_info;
    }

    public void setContact_info(String contact_info) {
        this.contact_info = contact_info;
    }


    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

}
