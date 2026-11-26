package com.codegnan.app.javaapp46.program;

import java.util.*;

import static java.lang.System.out;

public class MainProgram2 {
    public static void main(String[] args){
       /* List<Integer> list = List.of(1, 2, 3, 4, 5, 6, 7, 8, 9);
        Set<Integer> set = Set.of(1, 2, 3, 4, 5, 6, 7, 8, 9);
        Map<String, Integer> map = Map.of("A", 1, "B", 2, "C", 3, "D", 4, "E", 5);

        out.println(list);
        out.println(set);
        out.println(map);*/
       /*List<Integer> list = List.of(1, 2, 3, 4, 5, 6, 7, 8, 9);
        Set<Integer> set = Set.of(1, 2, 3, 4, 5, 6, 7, 8, 9);
        Map<String, Integer> map = Map.of("A", 1, "B", 2, "C", 3, "D", 4, "E", 5);

        out.println(list);
        out.println(set);
        out.println(map);*/

    List<Integer> list = new ArrayList<>();
        list.add(1);
        list.add(2);
        list.add(3);
        out.println(list);
        list.add(4);
        out.println(list);
        list.remove(1);
        out.println(list);

    List<Integer> immutableList = Collections.unmodifiableList(list);
        out.println(immutableList);

        Set<Integer> set = new HashSet<>();
        set.add(1);
        set.add(2);
        set.add(3);
        out.println(set);
        set.add(4);
        out.println(set);
        set.remove(1);
        out.println(set);

        Set<Integer> immutableSet = Collections.unmodifiableSet(set);
        out.println(immutableSet);

        Map<String,Integer> map = new HashMap<>();
        map.put("sai",1);
        map.put("charan",2);
        map.put("charansai",3);
        out.println(map);
        map.put("sri",4);
        out.println(map);
        map.remove("sri");
        out.println(map);

        Map<String, Integer> immutableMap = Collections.unmodifiableMap(map);
        out.println(immutableMap);

       // immutableList.add(5);

    //List<Integer> tokenNumbersList = new ArrayList<>();
    //List<Integer> tokenNumbersList = new Vector<>();

        /*CounterAThread counterAThread = new CounterAThread(tokenNumbersList);
        CounterBThread counterBThread = new CounterBThread(tokenNumbersList);*/

        /*List<Integer> synchronizedTokenNumbersList = Collections.synchronizedList(tokenNumbersList);
        CounterAThread counterAThread = new CounterAThread(synchronizedTokenNumbersList);
        CounterBThread counterBThread = new CounterBThread(synchronizedTokenNumbersList);

        counterAThread.start();
        counterBThread.start();

        try {
            counterAThread.join();
            counterBThread.join();
        } catch (InterruptedException ex) {
            ex.printStackTrace();
        }

        out.println("No. of tokens generated: " + tokenNumbersList.size());
        out.println("Token numbers: " + tokenNumbersList);

        Collections.sort(tokenNumbersList);
        out.println("Token numbers: " + tokenNumbersList);

        Collections.reverse(tokenNumbersList);
        out.println("Token numbers: " + tokenNumbersList);

        Collections.shuffle(tokenNumbersList);
        out.println("Token numbers: " + tokenNumbersList);
        Collections.shuffle(tokenNumbersList);
        out.println("Token numbers: " + tokenNumbersList);
        Collections.shuffle(tokenNumbersList);
        out.println("Token numbers: " + tokenNumbersList);*/
    }
}
