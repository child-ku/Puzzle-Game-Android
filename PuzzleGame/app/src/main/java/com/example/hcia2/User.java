package com.example.hcia2;

import org.greenrobot.greendao.annotation.Entity;
import org.greenrobot.greendao.annotation.Generated;
import org.greenrobot.greendao.annotation.Id;
import org.greenrobot.greendao.annotation.Index;

@Entity(indexes = {@Index(value = "phoneNumber", unique = true)})
public class User {
    @Id(autoincrement = true)
    private Long id;
    private String phoneNumber;
    private long lastLoginTime;

    @Generated(hash = 1658887438)
    public User(Long id, String phoneNumber, long lastLoginTime) {
        this.id = id;
        this.phoneNumber = phoneNumber;
        this.lastLoginTime = lastLoginTime;
    }

    @Generated(hash = 586692638)
    public User() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public long getLastLoginTime() {
        return lastLoginTime;
    }

    public void setLastLoginTime(long lastLoginTime) {
        this.lastLoginTime = lastLoginTime;
    }
}