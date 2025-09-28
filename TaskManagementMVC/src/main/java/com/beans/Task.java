package com.beans;

public class Task {
    private int id;
    @Override
	public String toString() {
		return "Task [id=" + id + ", title=" + title + ", description=" + description + ", assignedTo=" + assignedTo
				+ ", status=" + status + "]";
	}
	public Task() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Task(int id, String title, String description, int assignedTo, String status) {
		super();
		this.id = id;
		this.title = title;
		this.description = description;
		this.assignedTo = assignedTo;
		this.status = status;
	}
	private String title;
    private String description;
    private int assignedTo;
    private String status;
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getTitle() {
		return title;
	}
	public void setTitle(String title) {
		this.title = title;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public int getAssignedTo() {
		return assignedTo;
	}
	public void setAssignedTo(int assignedTo) {
		this.assignedTo = assignedTo;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}

    // getters and setters
}
