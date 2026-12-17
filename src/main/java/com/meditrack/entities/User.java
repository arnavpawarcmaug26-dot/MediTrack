package com.meditrack.entities;


import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Entity
@Table(name="users")
@Getter
@Setter
@NoArgsConstructor
@ToString(callSuper=true)
public class User extends BaseEntity {
	@Column(name="full_name",length = 100, nullable = false)
	private String fullName;
	
	@Column(name="username", length = 50, nullable = false, unique=true)
	private String username;
	
	@Column(name="email", length= 100, nullable= false, unique=true)
	private String email;
	
	@ToString.Exclude
	@Column(name="password",length = 255, nullable=false)
	private String password;
	
	@Column(name="phone", length = 15,nullable=false,unique = true)
	private String phone;
	
	@Enumerated(EnumType.STRING)
	@Column(name="role", nullable= false)
	private UserRole role;
	
	@Enumerated(EnumType.STRING)
	@Column(name = "account_status", nullable = false)
	private AccountStatus accountStatus = AccountStatus.PENDING;
	
	@OneToMany(mappedBy="user")
	@ToString.Exclude
	private List<StockTransaction> stockTransactions = new ArrayList<>();

}
