package com.nagesh.storyhub.model;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "notifications")
public class Notification extends BaseEntity {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	private String message;

	private boolean readStatus = false;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "receiver_id")
	@JsonIgnore
	private UserModel receiver;

	public Notification() {
	}

	public Notification(String message, UserModel receiver) {
		this.message = message;
		this.receiver = receiver;
	}

	public Long getId() {
		return id;
	}

	public String getMessage() {
		return message;
	}

	public boolean isReadStatus() {
		return readStatus;
	}

	public UserModel getReceiver() {
		return receiver;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	public void setReadStatus(boolean readStatus) {
		this.readStatus = readStatus;
	}

	public void setReceiver(UserModel receiver) {
		this.receiver = receiver;
	}
}
