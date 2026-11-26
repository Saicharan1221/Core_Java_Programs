package com.codegnan.app.javaapp45.program;

import com.codegnan.app.javaapp45.service.Mathematics;
import com.codegnan.app.javaapp45.thread.UserThread;

public class MainPRogram {
    public static void main(String[] args) {
        Mathematics mathematics = new Mathematics();

        UserThread user1Thread = new UserThread("Sai", 10, 20, mathematics);
        //user1Thread.start();
        UserThread user2Thread = new UserThread("charan", 20, 20, mathematics);
        UserThread user3Thread = new UserThread("vishnu", 30, 20, mathematics);
       // UserThread user4Thread = new UserThread("srikanth", 40, 20, mathematics);
        //UserThread user5Thread = new UserThread("Sai", 50, 20, mathematics);

        user1Thread.start();
        user2Thread.start();
        user3Thread.start();
        //user4Thread.start();
        //user5Thread.start();

    }
}
