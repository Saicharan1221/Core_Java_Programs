package com.codegnan.app.javaapp45.thread;

import com.codegnan.app.javaapp45.service.Mathematics;

import static java.lang.System.out;

public class UserThread extends Thread {
    private String userName;
    private int num1,num2;
    private Mathematics mathematics;

    public UserThread(String userName,int num1,int num2,Mathematics mathematics){
        this.userName=userName;
        this.num1=num1;
        this.num2=num2;
        this.mathematics=mathematics;

        setName(userName);
    }

    @Override
    public void run(){
        mathematics.add(num1,num2);
        mathematics.div(num1,num2);
        mathematics.mul(num1,num2);
        mathematics.sub(num1,num2);

       // out.println(userName+" is running");
        //out.println(userName+" 's !st Value "+num1);
        //out.println(userName+"'s 2nd Value "+num2);

       /*mathematics.setNum1(num1);
        mathematics.setNum2(num2);

        try{
            Thread.sleep(2000);
        }catch(InterruptedException interruptedException){
            throw new RuntimeException(interruptedException);
        }
        int addResult = mathematics.add(num1,num2);
        out.println(userName+"'s addition result value : "+addResult);


        out.println(userName+" is ending ");*/

    }

}
