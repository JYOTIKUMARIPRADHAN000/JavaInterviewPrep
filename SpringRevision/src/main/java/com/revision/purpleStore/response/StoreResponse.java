package com.revision.purpleStore.response;

public class StoreResponse {
	private long id;
	private String name;
	private double price;
	private String status;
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
