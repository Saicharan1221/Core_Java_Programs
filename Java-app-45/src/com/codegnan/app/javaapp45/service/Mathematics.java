package com.codegnan.app.javaapp45.service;


import static java.lang.System.out;

public class Mathematics {
    private int num1;
    private int num2;

    //    public synchronized int add(int value1,int value2){
    public synchronized int add(int value1,int value2){
        Thread currentThread=Thread.currentThread();
        String currentThreadName=currentThread.getName();


        out.println(currentThreadName +"Started using add.");
        out.println(currentThreadName+" 's 1st value:"+value1);
        this.num1=value1;
        out.println(currentThreadName +" 's 2nd value:"+value2);
        this.num2=value2;
        try{
            Thread.sleep(2000);
        }catch (InterruptedException interruptedException){
            interruptedException.printStackTrace();
        }
        int addResult=num1+num2;

        out.println(currentThreadName +" 's addition result value: "+addResult);
        out.println(currentThreadName+" ending using add");

        return addResult;
    }

    public synchronized int div(int value1,int value2){
        Thread currentThread=Thread.currentThread();
        String currentThreadName=currentThread.getName();


        out.println(currentThreadName +"Started using add.");
        out.println(currentThreadName+" 's 1st value:"+value1);
        this.num1=value1;
        out.println(currentThreadName +" 's 2nd value:"+value2);
        this.num2=value2;
        try{
            Thread.sleep(2000);
        }catch (InterruptedException interruptedException){
            interruptedException.printStackTrace();
        }
        int divResult=num1/num2;

        out.println(currentThreadName +" 's division result value: "+divResult);
        out.println(currentThreadName+" ending using div");

        return divResult;
    }

    public synchronized int mul(int value1,int value2){
        Thread currentThread=Thread.currentThread();
        String currentThreadName=currentThread.getName();


        out.println(currentThreadName +"Started using add.");
        out.println(currentThreadName+" 's 1st value:"+value1);
        this.num1=value1;
        out.println(currentThreadName +" 's 2nd value:"+value2);
        this.num2=value2;
        try{
            Thread.sleep(2000);
        }catch (InterruptedException interruptedException){
            interruptedException.printStackTrace();
        }
        int mulResult=num1*num2;

        out.println(currentThreadName +" 's Multiplication result value: "+mulResult);
        out.println(currentThreadName+" ending using mul");

        return mulResult;
    }
    public synchronized int sub(int value1,int value2){
        Thread currentThread=Thread.currentThread();
        String currentThreadName=currentThread.getName();


        out.println(currentThreadName +"Started using add.");
        out.println(currentThreadName+" 's 1st value:"+value1);
        this.num1=value1;
        out.println(currentThreadName +" 's 2nd value:"+value2);
        this.num2=value2;
        try{
            Thread.sleep(2000);
        }catch (InterruptedException interruptedException){
            interruptedException.printStackTrace();
        }
        int subResult=num1-num2;

        out.println(currentThreadName +" 's Subtraction result value: "+subResult);
        out.println(currentThreadName+" ending using sub");

        return subResult;
    }

}

