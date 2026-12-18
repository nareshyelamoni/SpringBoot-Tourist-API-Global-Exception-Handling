package com.naresh.TouristManagementAPIGlobalException.advice;

import java.time.LocalDateTime;

public class ErrorDetails {

	private String statusCode;
	private String msg;
	private LocalDateTime localDateTime;
	public String getStatusCode() {
		return statusCode;
	}
	public String getMsg() {
		return msg;
	}
	public LocalDateTime getLocalDateTime() {
		return localDateTime;
	}
	public void setStatusCode(String statusCode) {
		this.statusCode = statusCode;
	}
	public void setMsg(String msg) {
		this.msg = msg;
	}
	public void setLocalDateTime(LocalDateTime localDateTime) {
		this.localDateTime = localDateTime;
	}
	public ErrorDetails(String statusCode, String msg, LocalDateTime localDateTime) {
		super();
		this.statusCode = statusCode;
		this.msg = msg;
		this.localDateTime = localDateTime;
	}
	public ErrorDetails() {
		super();
	}
	
}
