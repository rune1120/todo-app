package sample.thymeleaf.web;

import jakarta.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

import sample.common.dao.entity.Login;
import sample.common.service.LoginService;

@Controller
public class LoginController {
	
@RequestMapping(value = "/login")
public ModelAndView login() {
	ModelAndView mv = new ModelAndView();
	mv.addObject("login", new Login());
	mv.setViewName("login");
	return mv;
}

@PostMapping("/login")
public String login(@ModelAttribute Login login, HttpSession session, Model model) {
	Login loginUser = loginService.login(login.getUsername(), login.getPassword());
	if(loginUser == null) {
		model.addAttribute("error", "ユーザー名またはパスワードが違います");
		return "login";
	}
	session.setAttribute("loginUser", loginUser);
	return "redirect:/tasks";
}

@RequestMapping(value = "/register")
public ModelAndView user() {
	ModelAndView mv = new ModelAndView();
	mv.addObject("register", new Login());
	mv.setViewName("register");
	return mv;
}

@Autowired
private LoginService loginService;

@PostMapping("/register")
public String register(@ModelAttribute Login login) {
	loginService.register(login);
	return "redirect:/login";
}
}
