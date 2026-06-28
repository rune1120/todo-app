package sample.common.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import sample.common.dao.entity.Login;
import sample.common.dao.mapper.LoginMapper;
import sample.common.service.LoginService;

@Service
public class LoginServicelmpl implements LoginService{

	@Autowired
	private LoginMapper loginrMapper;
	
	@Override
	public Login login(String username, String password) {
		return loginrMapper.findByUsernameAndPassword(username, password);
	}
	
	@Override
	public void register(Login login) {
		loginrMapper.insertUser(login);
	}
}
