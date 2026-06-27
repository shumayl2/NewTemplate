package com.Shumayl.demo.Schedule;


import com.Shumayl.demo.Dto.CronUpdateRequest;
import com.Shumayl.demo.Entity.ScheduleConfig;
import com.Shumayl.demo.Repository.ScheduleConfigRepository;
import java.util.concurrent.ScheduledFuture;
import io.netty.util.concurrent.ThreadPerTaskExecutor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.concurrent.ThreadPoolTaskScheduler;
import org.springframework.scheduling.support.CronExpression;
import org.springframework.scheduling.support.CronTrigger;
import org.springframework.stereotype.Service;

@Service
public class DynamicScheduleService {

    @Autowired
    private ScheduleConfigRepository repo;
    @Autowired
    private OrderScheduling orderScheduling;

    private final ThreadPoolTaskScheduler taskExecutor = new ThreadPoolTaskScheduler();
    private ScheduledFuture<?> scheduledTask;

    public DynamicScheduleService(){
        taskExecutor.initialize();
    }

    public void updateCronExpression(CronUpdateRequest cronExpression){
        ScheduleConfig scheduleConfig = repo.findByTaskName(cronExpression.getTaskName()).orElse(new ScheduleConfig());
        scheduleConfig.setTaskName(cronExpression.getTaskName());
        scheduleConfig.setCronExpression(cronExpression.getCronExpression());

        repo.save(scheduleConfig);

        restartScheduler(cronExpression.getCronExpression());


    }

    public void restartScheduler(String cronExpression){
        if(scheduledTask !=null){
            scheduledTask.cancel(false);
        }

        scheduledTask = taskExecutor.schedule(orderScheduling::OrderProcessing, new CronTrigger(cronExpression));
    }


}
