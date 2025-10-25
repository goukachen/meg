package com.atguigu.auth.activiti;

import org.activiti.engine.delegate.DelegateTask;
import org.activiti.engine.delegate.TaskListener;

public class MyTaskListener implements TaskListener {
    @Override
    public void notify(DelegateTask task) {
       if(task.getName().equals("manager approval")){
           task.setAssignee("Xi_Jinping");
       }else if (task.getName().equals("HR approval")){
           task.setAssignee("Li_Qiang");
       }

    }
}
