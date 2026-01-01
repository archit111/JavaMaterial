package com.example.demo;

import java.sql.SQLOutput;

public class ConcurrentThreads {

    volatile static int counter =1 ;

    static int limit;
    ConcurrentThreads(int limit){
        this.limit= limit;
    }

    public  synchronized void printOddNumber(){
        while (counter<=limit){
            if (counter%2==1){

                System.out.println(Thread.currentThread().getName()+" "+counter);
                counter++;
                notify();
            }else{
                try{
                    wait();
                }catch (Exception e){
                    e.printStackTrace();
                }
            }
        }
    }

    public  synchronized void printEvenNumber(){

        while (counter<=limit){
            if (counter%2==0){

                System.out.println(Thread.currentThread().getName()+" "+counter);
                counter++;
                notify();
            }else{
                try{
                    wait();
                }catch (InterruptedException e){
                    e.printStackTrace();
                }
            }
        }
    }

    public static void main(String[] args) {

        ConcurrentThreads t = new ConcurrentThreads(10);

        Thread t1 = new Thread(new Runnable() {
            @Override
            public void run() {
                t.printOddNumber();
            }
        });



        Thread t2 = new Thread(new Runnable() {
            @Override
            public void run() {
                t.printEvenNumber();
            }
        });



        t1.start();
        t2.start();


    }
}
