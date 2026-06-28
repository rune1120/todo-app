package sample.common.dao.entity;

import java.time.LocalDate;
import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "tasks")
public class Task {
 @Id
 @Column(name = "id")
	private Integer id;
 
 @Column(name = "username")
	private String username;
 
 @Column(name = "title")
    private String title;
 
 @Column(name = "content")
    private String content;
 
 @Column(name = "name")
    private String name;
 
 @Column(name = "startDate")
    private LocalDate startDate;
 
 @Column(name = "endDate")
    private LocalDate endDate;
 
 @Column(name = "createdAt")
    private LocalDateTime createdAt;
 
 @Column(name = "updatedAt")
    private LocalDateTime updatedAt;

 public void setId(Integer id) {
	 this.id = id;
 }
 
 public void setUsername(String username) {
	 this.username = username;
 }
 
 public void setTitle(String title) {
	 this.title = title;
 }
 
 public void setContent(String content) {
	 this.content = content;
 }
 
 public void setName(String name) {
	 this.name = name;
 }
 
 public void setStartDate(LocalDate startDate) {
	 this.startDate = startDate;
 }
 
 public void setEndDate(LocalDate endDate) {
	 this.endDate = endDate;
 }
 
 public Integer getId() {
	 return id;
 }
 
 public String getUsername() {
	 return username;
 }
 
 public String getTitle() {
	 return title;
 }
 
 public String getContent() {
	 return content;
 }
 
 public String getName() {
	 return name;
 }
 
 public LocalDate getStartDate() {
	 return startDate;
 }
 
 public LocalDate getEndDate() {
	 return endDate;
 }
 
 public LocalDateTime getCreatedAt() {
	 return createdAt;
 }
 
 public LocalDateTime getUpdatedAt() {
	 return updatedAt;
 }
}
