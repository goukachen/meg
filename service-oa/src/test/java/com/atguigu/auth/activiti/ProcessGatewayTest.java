package com.atguigu.auth.activiti;

import org.activiti.engine.HistoryService;
import org.activiti.engine.RepositoryService;
import org.activiti.engine.RuntimeService;
import org.activiti.engine.TaskService;
import org.activiti.engine.repository.Deployment;
import org.activiti.engine.runtime.ProcessInstance;
import org.activiti.engine.task.Task;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@SpringBootTest
public class ProcessGatewayTest {

    @Autowired
    private RepositoryService repositoryService;

    @Autowired
    private RuntimeService runtimeService;

    @Autowired
    private TaskService taskService;

    @Autowired
    private HistoryService historyService;

    @Test
    public void deployment() {
        Deployment leaveProcess = repositoryService.createDeployment()
                .addClasspathResource("process/leave.bpmn20.xml")
                .name("leave_process")
                .deploy();
        System.out.println(leaveProcess.getId());
    }


    @Test
    public void startUpProcess() {
        Map<String, Object> map = new HashMap<>();
        map.put("days", 3);

        //创建流程实例,我们需要知道流程定义的key
        ProcessInstance processInstance = runtimeService.startProcessInstanceByKey("leave", map);
        //输出实例的相关信息
        System.out.println("流程定义id：" + processInstance.getProcessDefinitionId());
        System.out.println("流程实例id：" + processInstance.getId());
        System.out.println("当前活动Id：" + processInstance.getActivityId());
    }

    @Test
    public void findTaskList(){
        List<Task> tasks = taskService.createTaskQuery()
                .taskAssignee("Peng")
                .list();
        tasks.forEach(task-> System.out.println(task.getProcessInstanceId()+":"+task.getAssignee()));
    }

    @Test
    public void completeTask(){
        Task task = taskService.createTaskQuery()
                .taskAssignee("Xi")  //要查询的负责人
                .singleResult();//返回一条

        //完成任务,参数：任务id
        taskService.complete(task.getId());
    }
}
