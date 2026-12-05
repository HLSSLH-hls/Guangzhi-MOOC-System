package com.coursemgnsystem.entity;


import lombok.Getter;
import lombok.Setter;

import javax.persistence.*;
import java.sql.Timestamp;

@Table(name = "manager")
public class Admin {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @Column(name = "login_name")
    private String name;
    @Column(name = "password")
    private String password;
    @Column(name = "contact_me")
    private String contact_address;
    @Column(name = "additionInfo")
    private String additionInfo;
    @Column(name = "createTime")
    private Timestamp createdTime;
    @Column(name = "updateTime")
    private Timestamp updatedTime;

    public Integer getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getPassword() {
        return password;
    }

    public String getContact_address() {
        return contact_address;
    }

    public String getAdditionInfo() {
        return additionInfo;
    }

    public Timestamp getCreatedTime() {
        return createdTime;
    }

    public Timestamp getUpdatedTime() {
        return updatedTime;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public void setContact_address(String contact_address) {
        this.contact_address = contact_address;
    }

    public void setAdditionInfo(String additionInfo) {
        this.additionInfo = additionInfo;
    }

    public void setCreatedTime(Timestamp createdTime) {
        this.createdTime = createdTime;
    }

    public void setUpdatedTime(Timestamp updatedTime) {
        this.updatedTime = updatedTime;
    }
}
