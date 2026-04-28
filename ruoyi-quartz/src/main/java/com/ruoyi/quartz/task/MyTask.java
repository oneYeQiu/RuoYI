package com.ruoyi.quartz.task;

import org.springframework.stereotype.Component;

import java.util.Date;

@Component
public class MyTask {

    public void task() {
        System.out.println("MyTask task ...  " + new Date());
    }

}
