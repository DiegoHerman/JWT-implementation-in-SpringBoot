package com.diegojr.practice.spring_demo.models;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@Entity
@Table(name="order_items")
public class OrderItems {
	@Id
	@GeneratedValue(strategy=GenerationType.SEQUENCE,generator="order_item_seq")
	@SequenceGenerator(name="order_item_seq",sequenceName="order_item_id_seq",allocationSize=50)
	private Long id;
	@ManyToOne
	@JoinColumn(name="order_id")
	@JsonIgnore
	private Order order;	
	@ManyToOne
	@JoinColumn(name="product_id")
	@JsonBackReference
	private Product product;
	@Column(name="product_price")
	private Integer product_price;
	@Column(name="quantity")
	private int quantity;
	@Column(name="sub_total",insertable=false,updatable=false)
	private int sub_total;
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public Order getOrder() {
		return order;
	}
	public void setOrder(Order order) {
		this.order = order;
	}
	public Product getProduct() {
		return product;
	}
	public void setProduct(Product product) {
		this.product = product;
	}
	public Integer getProduct_price() {
		return product_price;
	}
	public void setProduct_price(Integer product_price) {
		this.product_price = product_price;
	}
	public int getQuantity() {
		return quantity;
	}
	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}
	public int getSub_total() {
		return sub_total;
	}
}
