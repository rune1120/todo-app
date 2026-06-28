package sample.common.service;

import java.util.List;

import sample.common.dao.entity.Task;

public interface TaskService {
	List<Task> findAll();

	Object insert();

	Task findById(Integer id);

	void delete(Integer id);

	void update(Task task);

	List<Task> findPage(int page);
	
	int count();
}
