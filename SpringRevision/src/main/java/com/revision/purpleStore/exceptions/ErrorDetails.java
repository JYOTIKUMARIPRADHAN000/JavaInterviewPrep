package com.revision.purpleStore.exceptions;

public class ErrorDetails {
	private String msg;
	private int statusCode;
	public String getMsg() {
		return msg;
	}
	public int getStatusCode() {
		return statusCode;
	}
	public void setMsg(String msg) {
		this.msg = msg;
	}
	public void setStatusCode(int statusCode) {
		this.statusCode = statusCode;
	}

}
