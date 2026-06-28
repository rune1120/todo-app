package sample.common.dao.mapper;

import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import sample.common.dao.entity.Login;

@Mapper
public interface LoginMapper {
	@Select("SELECT * FROM login WHERE username = #{username} AND password = #{password}")
	Login findByUsernameAndPassword(String username, String password);

	@Insert("INSERT INTO login (username, password) values (#{username}, #{password})")
	void insertUser(Login login) ;
		// TODO 自動生成されたメソッド・スタブ
		
	}
