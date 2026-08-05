package com.diegojr.practice.spring_demo.models;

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
@Table(name="payment_gateway")
public class PaymentGateWay {
	@Id
	@GeneratedValue(strategy=GenerationType.SEQUENCE,generator="payment_gateway_seq")
	@SequenceGenerator(name="payment_gateway_seq",sequenceName="payment_gateway_id_seq",allocationSize=1)
	private Long id;
	@ManyToOne
	@JoinColumn(name="order_id")
	private Order order;
	@Column(name="amount_paid",nullable=false)
	private Integer amount_paid;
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
	public Integer getAmountPaid() {
		return amount_paid;
	}
	public void setAmountPaid(Integer amount_paid) {
		this.amount_paid = amount_paid;
	}
}
