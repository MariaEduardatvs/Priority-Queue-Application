/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.aeemater.hospital;

/**
 *
 * @author User
 */
public class Patient implements Comparable<Patient> {
    private String name; 
    private String symptoms; 
    private int priority; 
    private int arrivalPriority; 

    public Patient(int arrivalPriority) {
        this.arrivalPriority = arrivalPriority;
    }

    public Patient(String name, String symptoms, int priority) {
        this.name = name;
        this.symptoms = symptoms;
        this.priority = priority;
    }

    public String getName() {
        return name;
    }

    public String getSymptoms() {
        return symptoms;
    }

    public int getPriority() {
        return priority;
    }

    public int getArrivalPriority() {
        return arrivalPriority;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setSymptoms(String symptoms) {
        this.symptoms = symptoms;
    }

    public void setPriority(int priority) {
        this.priority = priority;
    }

    public void setArrivalPriority(int arrivalPriority) {
        this.arrivalPriority = arrivalPriority;
    }
    
    

       @Override
    public int compareTo(Patient other) {
        if (this.priority != other.priority) {
            return this.priority - other.priority;
        } else {
            return Integer.compare(this.arrivalPriority, other.arrivalPriority);
        }
    }
     
    
}
