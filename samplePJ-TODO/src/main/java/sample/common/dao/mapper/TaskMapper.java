package sample.common.dao.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;
import org.springframework.data.repository.query.Param;

import sample.common.dao.entity.Task;

@Mapper
public interface TaskMapper {
	
  @Select("SELECT * FROM tasks")
  List<Task> findAll();

@Insert("INSERT INTO tasks (username, title, content, name, start_date, end_date) VALUES (#{username}, #{title}, #{content}, #{name}, #{startDate}, #{endDate})")
void insertTasks(Task tasks) ;
	// TODO 自動生成されたメソッド・スタブ

@Select("SELECT * FROM tasks WHERE id = #{id}")
Task findById(Integer id);

@Update("UPDATE tasks SET title = #{title}, content = #{content}, name = #{name},start_date = #{startDate},end_date = #{endDate}, updated_at = CURRENT_TIMESTAMP WHERE id = #{id}")
	void update(Task task);

@Delete("DELETE FROM tasks WHERE id = #{id}")
void delete(Integer id);

@Select("SELECT * FROM tasks ORDER BY id  LIMIT #{limit} OFFSET #{offset} ")
List<Task> findPage(
		@Param("limit") int limit,
		@Param("offset") int offset);

@Select("SELECT COUNT(*) FROM tasks")
int count();
}


