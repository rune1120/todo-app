package sample.common.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import sample.common.dao.entity.Task;
import sample.common.dao.mapper.TaskMapper;
import sample.common.service.TaskService;

@Service
public class TaskServicelmpl implements TaskService {
	
	@Autowired
	private TaskMapper taskMapper;
	
	public List<Task> findAll(){
		return taskMapper.findAll();
	}

	public void insert(Task tasks) {
		taskMapper.insertTasks(tasks);
	}

	@Override
	public Object insert() {
		// TODO 自動生成されたメソッド・スタブ
		return null;
	}
	
	@Override
	public Task findById(Integer id) {
		return taskMapper.findById(id);
	}
	
	@Override
	public void update(Task task) {
		taskMapper.update(task);
	}
	
	@Override
	public void delete(Integer id) {
	    taskMapper.delete(id);
	}
	
	@Override
	public List<Task> findPage(int page){
		int limit = 10;
		int offset = (page - 1) * limit;
		return taskMapper.findPage(limit,  offset);
	}
	
	@Override
	public int count() {
		return taskMapper.count();
	}
}
