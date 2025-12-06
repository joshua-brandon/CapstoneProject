package edu.westga.capstone2025.team4.brackets;


public class Robot {
    private double weight;
    private String name;
    private double length;
    
    public Robot(double weight, String name, double length) {
    	if(weight <= 0) {
    		throw new IllegalArgumentException("Weight must be greater than 0");
    	}
    	if(name == null || name.isEmpty()) {
    		throw new IllegalArgumentException("Name can't be null or empty");
    	}
    	if(length <= 0) {
    		throw new IllegalArgumentException("Length must be greater than 0");
    	}
    	this.weight = weight;
    	this.name = name;
    	this.length = length;
    }

    public double getWeight() {
        return weight;
    }

    public String getName() {
        return name;
    }

    public double getLength() {
        return length;
    }
    
    public void setWeight(double weight) {
    	if(weight <= 0) {
    		throw new IllegalArgumentException("Weight must be greater than 0");
    	}
    	this.weight = weight;
    }
    
    public void setName(String name) {
    	if(name == null || name.isEmpty()) {
    		throw new IllegalArgumentException("Name can't be null or empty");
    	}
    	this.name = name;
    }
    
    public void setLength(double length) {
    	if(length <= 0) {
    		throw new IllegalArgumentException("Length must be greater than 0");
    	}
    	this.length = length;
    }
}