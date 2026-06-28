package sample.common.service;


import sample.common.dao.entity.Login;

public interface LoginService {
	Login login(String username, String password);
	void register(Login login);

}
