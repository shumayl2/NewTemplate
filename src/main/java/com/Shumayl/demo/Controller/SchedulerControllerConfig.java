package com.Shumayl.demo.Controller;


import com.Shumayl.demo.Dto.CronUpdateRequest;
import com.Shumayl.demo.Schedule.DynamicScheduleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/scheduler")
public class SchedulerControllerConfig {

    @Autowired
    private DynamicScheduleService dynamicScheduleService;


    @PostMapping("/update-cron")
    public ResponseEntity<String> updateCron(@RequestBody CronUpdateRequest cronUpdateRequest){
        dynamicScheduleService.updateCronExpression(cronUpdateRequest);
        return new ResponseEntity<>("Cron has been updated",HttpStatus.OK);
    }


}
