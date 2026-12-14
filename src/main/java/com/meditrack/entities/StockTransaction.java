package com.meditrack.entities;

import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Entity
@Table(name="stock_transaction")
@Getter
@Setter
@NoArgsConstructor
@ToString(callSuper=true)
public class StockTransaction extends BaseEntity{
	@ManyToOne(fetch = FetchType.LAZY,optional=false)
	@JoinColumn(name = "medicine_id",nullable = false)
	@ToString.Exclude
	private Medicine medicine;
	
	@ManyToOne(fetch = FetchType.LAZY,optional=false)
	@JoinColumn(name = "user_id",nullable = false)
	@ToString.Exclude
	private User user;
	
	@Enumerated(EnumType.STRING)
	@Column(name="transaction_type", nullable=false)
	private TransactionType transactionType;
	
	@Column(name="quantity",nullable= false)
	private int quantity;
	
	@Column(name="remarks",length=255)
	private String remarks;
	
	@CreationTimestamp
	@Column(name="transaction_time",nullable=false,updatable=false)
	private LocalDateTime transactionTime;

}
