package com.Shumayl.demo.Schedule;

import com.Shumayl.demo.Entity.User;
import com.Shumayl.demo.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class OrderScheduling {

    @Autowired
    private UserRepository userRepository;

    public void OrderProcessing(){
        System.out.println("Processing Users");
        List<User> status = userRepository.findByStatus("PENDING");
        status.forEach(orders->{
            orders.setStatus("COMPLETED");
            userRepository.save(orders);
        });

        System.out.println("Orders has been Processed {} " + status.size());
    }
}
