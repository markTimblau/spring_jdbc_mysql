package com.ra2.Act1.model;

import java.time.LocalDateTime;

public class Customer {
	private long id;
	private String firstName, lastName, cicle;
	private int age, year;
    private LocalDateTime dataCreated, dataUpdated;
	public Customer() {
		
	}
	//TODO A LA VEZ
	public Customer(long id, String firstName, String lastName, int age, String cicle, int year) {
		this.id = id;
		this.firstName = firstName;
		this.lastName = lastName;
		this.age = age;
		this.cicle = cicle;
		this.year = year;
        this.dataCreated = LocalDateTime.now();
        this.dataUpdated = LocalDateTime.now();
	}
	//RESULTADO
	@Override
    public String toString() {
        return String.format(
            "Customer[id=%d, firstName='%s', lastName='%s', age=%d, cicle='%s', year=%d, created=%s, updated=%s]",
            id, firstName, lastName, age, cicle, year, dataCreated, dataUpdated
        );
    }
	//SETTERS Y GETTERS
	public long getId() { return id; }
    public void setId(long id) { this.id = id; }

    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }

    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }

    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }

    public String getCicle() { return cicle; }
    public void setCicle(String cicle) { this.cicle = cicle; }

    public int getYear() { return year; }
    public void setYear(int year) { this.year = year; }
    
    public LocalDateTime getDataCreated() { return dataCreated; }
    public void setDataCreated(LocalDateTime dataCreated) { this.dataCreated = dataCreated; }

    public LocalDateTime getDataUpdated() { return dataUpdated; }
    public void setDataUpdated(LocalDateTime dataUpdated) { this.dataUpdated = dataUpdated; }
}
