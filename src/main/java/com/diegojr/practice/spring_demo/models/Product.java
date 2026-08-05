package com.diegojr.practice.spring_demo.models;
import java.time.LocalDate;
import java.util.List;

import org.hibernate.annotations.CreationTimestamp;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@Entity
@Table(name="products")
public class Product {
	@Id
	@GeneratedValue(strategy=GenerationType.SEQUENCE,generator="prod_seq")
	@SequenceGenerator(name="prod_seq",sequenceName="prod_id_seq",allocationSize=10)
	private Long id;
	
	@Column(name="name",nullable=false)
	private String name;
	
	@Column(name="description",nullable=false)
	private String description;
	
	@Column(name="price",nullable=false)
	private Integer price;
	
	@CreationTimestamp
	@Column(name="created_at",insertable=false)
	private LocalDate created_at;
	
	@Column(name="deleted_at",insertable=false,updatable=false)
	private LocalDate deleted_at;
	
	@OneToMany(mappedBy="product")
	@JsonManagedReference
	@JsonIgnore
	private List<OrderItems> order_items; 
	
	public Product() {};
	
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public Integer getPrice() {
		return price;
	}
	public void setPrice(Integer price) {
		this.price = price;
	}
	public LocalDate getCreated_at() {
		return created_at;
	}

	public void setCreated_at(LocalDate created_at) {
		this.created_at = created_at;
	}


}
