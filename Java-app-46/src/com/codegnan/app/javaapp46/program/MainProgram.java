package com.codegnan.app.javaapp46.program;

import com.codegnan.app.javaapp46.service.TokenService;
import com.codegnan.app.javaapp46.thread.CounterAThread;
import com.codegnan.app.javaapp46.thread.CounterBThread;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

import static java.lang.System.out;

public class MainProgram {
    public static void main(String[] args){
        List<Integer> tokenNumberList=new ArrayList<>();
        List<Integer> synchronizedTokenNumbersList = Collections.synchronizedList(tokenNumberList);

        CounterAThread counterAThread = new CounterAThread(synchronizedTokenNumbersList);
        CounterBThread counterBThread=new CounterBThread((synchronizedTokenNumbersList));

        counterAThread.start();
        counterBThread.start();
        try {
            counterAThread.join();
            counterBThread.join();
        }catch(InterruptedException interruptedException){
            interruptedException.printStackTrace();
        }


        Collections.sort(tokenNumberList);
        out.println("No .of Tokens generated "+tokenNumberList);

        Collections.reverse(tokenNumberList);
        out.println("No .of Tokens generated "+tokenNumberList);

        Collections.shuffle(tokenNumberList);
        out.println("No .of Tokens generated "+tokenNumberList);

        Collections.shuffle((tokenNumberList));
        out.println("No .of Tokens generated "+tokenNumberList);


        //out.println("No .of Tokens generated "+tokenNumberList.size());
        //out.println("Tokenn number "+ tokenNumberList);
        out.println("No .of Tokens generated "+synchronizedTokenNumbersList.size());
        out.println("Tokenn number "+ synchronizedTokenNumbersList);
    }
}
