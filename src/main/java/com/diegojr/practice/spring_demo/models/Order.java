package com.diegojr.practice.spring_demo.models;

import java.time.LocalDate;
import java.util.List;

import org.hibernate.annotations.CreationTimestamp;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;



@Entity
@Table(name="orders")
public class Order {
	@Id
	@GeneratedValue(strategy=GenerationType.SEQUENCE,generator="order_seq")
	@SequenceGenerator(name="order_seq",sequenceName="order_id_seq",allocationSize=50)
	private Long id;
	@ManyToOne
	@JoinColumn(name="customer_id")
	@JsonIgnore
	private User user;
	
	@CreationTimestamp
	@Column(name="created_at")
	private LocalDate created_at;
	
	@Enumerated(EnumType.STRING)
	@Column(name="status",insertable=false)
	private OrderStatus status=OrderStatus.PENDING;
	
	@OneToMany(mappedBy="order",fetch=FetchType.EAGER,cascade=CascadeType.ALL)
	private List<OrderItems> orderItems;
	
	@OneToMany(mappedBy="order",fetch=FetchType.LAZY)
	@JsonIgnore
	private List<PaymentGateWay> paymentGateway;
	
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public User getCustomer() {
		return user;
	}
	public void setCustomer(User customer) {
		this.user = customer;
	}
	public LocalDate getCreated_at() {
		return created_at;
	}
	public void setCreated_at(LocalDate created_at) {
		this.created_at = created_at;
	}
	public OrderStatus getStatus() {
		return status;
	}
	public void setStatus(OrderStatus status) {
		this.status = status;
	}
	public List<OrderItems> getOrderItems() {
		return orderItems;
	}
	public void setOrderItems(List<OrderItems> orderItems) {
		orderItems.forEach((e)->e.setOrder(this));
		this.orderItems=orderItems;
	}
}
