package com.app.tiqtoq.util;


import com.app.tiqtoq.model.User;

public class UserInstance {

    static UserInstance userInstance;
    static User user;


    public static UserInstance getInstance() {
        if (null == userInstance) {
            userInstance = new UserInstance();
            user = new User();
        }
        return userInstance;
    }

    public void setUser(long id, String mobileNo, String tiqtoqId) {
        this.user.id = id;
        this.user.mobileNo = mobileNo;
        this.user.tiqtoqId = tiqtoqId;
    }

    public User getUser() {
        return this.user;
    }


}
