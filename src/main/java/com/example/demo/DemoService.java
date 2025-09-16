package com.example.demo.service;

import com.example.demo.annotation.LogExecutionTime;
import org.springframework.stereotype.Service;

@Service
public class DemoService {

    @LogExecutionTime
    public void doWork() throws InterruptedException {
        Thread.sleep(800); // სიმულაცია
    }
}
