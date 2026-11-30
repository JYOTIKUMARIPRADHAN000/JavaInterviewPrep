package com.revision.purpleStore.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "store")
public class StoreEntity {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;

	@NotBlank(message = "Name cannot be blank")
	@Size(max = 50, message = "Name cannot exceed 50 characters")
	@Column(nullable = false, length = 50)
	private String name;

	@NotNull(message = "Price cannot be null")
	@Positive(message = "Price must be greater than zero")
	@Column(nullable = false)
	private double price;

	@NotNull(message = "Status cannot be null")
	@Column(nullable = false)
	private String status;

	@NotNull(message = "Modified date cannot be null")
	@Column(nullable = false)
	private boolean notified;

	private String description;

	public long getId() {
		return id;
	}

	public String getName() {
		return name;
	}

	public double getPrice() {
		return price;
	}

	public String getStatus() {
		return status;
	}

	public boolean isNotified() {
		return notified;
	}

	public String getDescription() {
		return description;
	}

	public void setId(long id) {
		this.id = id;
	}

	public void setName(String name) {
		this.name = name;
	}

	public void setPrice(double price) {
		this.price = price;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public void setNotified(boolean notified) {
		this.notified = notified;
	}

	public void setDescription(String description) {
		this.description = description;
	}

}
