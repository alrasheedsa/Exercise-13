package org.example.tasktrackersystem.Controller;

import org.example.tasktrackersystem.ApiResponse.ApiResponse;
import org.example.tasktrackersystem.Model.Task;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("api/v1/task")
public class TaskController {

    ArrayList<Task> taskList = new ArrayList<>();

    //Add Task
    @PostMapping("/add")
    public ApiResponse addTask(@RequestBody Task task){
        taskList.add(task);
        return new ApiResponse("Task added");
    }

    //Get all Tasks
    @GetMapping("/alltasks")
    public ArrayList<Task> getAllTasks(){
        return taskList;
    }


    //Update Task
    @PutMapping("/update/{id}")
    public ApiResponse updateTask(@PathVariable int id, @RequestBody Task task){
        for (int i = 0; i < taskList.size(); i++) {
            if (taskList.get(i).getId() == id) {
                taskList.set(i,task);
                return new ApiResponse("Task updated");
            }
        }return new ApiResponse("Sorry Task Not Found");
    }

    //Delete Task
    @DeleteMapping("/delete/{id}")
    public ApiResponse deleteTask(@PathVariable int id){
        for (int i = 0; i < taskList.size(); i++) {
            if (taskList.get(i).getId() == id) {
                taskList.remove(i);
                return new ApiResponse("Task deleted");
            }
        }return new ApiResponse("Sorry Task Not Found");
    }

    //Change Status
    @PutMapping("/changestatus/{id}")
    public ApiResponse changeStatus(@PathVariable int id){

            for (Task task : taskList){
                if (task.getId() == id){
                    task.setStatus(!task.isStatus());
                    return new ApiResponse("Status changed");
                }
            }return new ApiResponse("Task not found");
    }

    @GetMapping("/search/{title}")
    public ApiResponse searchByTitle(@PathVariable String title){
        for(Task task : taskList){
            if(task.getTitle().equalsIgnoreCase(title)){
                return new ApiResponse("Task found" + task.toString());
            }
        }return new ApiResponse("Task not found");
    }

}
