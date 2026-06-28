package sample.thymeleaf.web;

import jakarta.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import sample.common.dao.entity.Task;
import sample.common.dao.mapper.TaskMapper;
import sample.common.service.TaskService;

@Controller
public class TaskController {
	
@Autowired
private TaskService taskService;

@RequestMapping(value = "/tasks")
public ModelAndView tasks(@RequestParam(value = "page", defaultValue = "1") int page) {
	ModelAndView mv = new ModelAndView();
 mv.addObject("tasks", taskService.findPage(page));
 int totalCount = taskService.count();
 int totalPage = (int)Math.ceil((double)totalCount / 10);
 mv.addObject("page", page);
 mv.addObject("totalPage",totalPage);
 mv.setViewName("tasks/list");
 return mv;
}

@RequestMapping(value = "/tasks/form-new")
public ModelAndView newTasks() {
	ModelAndView mv = new ModelAndView();
	mv.addObject("task", new Task());
	mv.setViewName("tasks/form-new");
	return mv;
}

@Autowired
private TaskMapper taskMapper;

@PostMapping("/tasks/form-new")
public String create(@ModelAttribute Task task) {
	task.setUsername("username");
    taskMapper.insertTasks(task);
    return "redirect:/tasks";
}

@RequestMapping(value = "/tasks/form-edit/{id}")
public ModelAndView insertTasks(@PathVariable Integer id) {
	ModelAndView mv = new ModelAndView();
	mv.addObject("tasks", taskService.insert());
	mv.setViewName("tasks/form-edit");
	return mv;
}

@RequestMapping(value = "/tasks/form-edit")
public ModelAndView edit(@RequestParam("id") int id) {
    ModelAndView mv = new ModelAndView();
    Task task = taskService.findById(id);
    mv.addObject("task", task);
    mv.setViewName("tasks/form-edit");

    return mv;
}

@PostMapping("/tasks/edit/{id}")
public String update(
        @PathVariable Integer id,
        @ModelAttribute Task task) {

    task.setId(id);
    taskService.update(task);
    return "redirect:/tasks";
}

@PostMapping("/tasks/delete/{id}")
public String delete(@PathVariable Integer id) {
    taskService.delete(id);
    return "redirect:/tasks";
}

@RequestMapping("/logout")
public String logout(HttpSession session) {
	session.invalidate();
	return "redirect:/login";
}
}
