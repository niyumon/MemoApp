package com.example.demo.ent;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;

@Entity
@Table(name = "materials")
public class MaterialEnt {
	
	@Id			//プライマリーキー生成？
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Column(nullable = false, length = 2000)//ヌルは許可せず、長さは２０００のカラム。textはDtoからうけとる
	private String text;
	
	@Column(nullable = false)//データが入る時間のタイムスタンプ？
	private LocalDateTime createdAt;
	
	@PrePersist			//これはなに？
	void onCreate() {
		this.createdAt = LocalDateTime.now();
	}
	
	public Long getId() { return id; }

	public String getText() { return text; }
	public void setText(String text) { this.text = text; }

	public LocalDateTime getCreatedAt() { return createdAt; }
	
}
