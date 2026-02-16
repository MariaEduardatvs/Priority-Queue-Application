/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.aeemater.hospital;

import java.util.Iterator;
import java.util.PriorityQueue;

/**
 *
 * @author priority queue
 */


public class MaterHospitalQueue {

    PriorityQueue<Patient> myQueue = new PriorityQueue<>();

    //check if queue is empty 
    public boolean isEmpty() {
        return myQueue.isEmpty();
    }

    //Get number of patients in queue
    public int size() {
        return myQueue.size();
    }

    //add a new patient 
    public void addPatient(Patient patient) {
        myQueue.add(patient);
    }

    //remove patient with highest priority (lowest number = higher priority)
    public Patient nextPatient() {
        return myQueue.poll(); //return and removes head of the queue 
    }

    //list all patients
    public String listPatients() {
    String result = "";

    for (Patient p : myQueue) {
        result += p.getName() + " - " + p.getSymptoms() + "\n";
    }

    return result;
}


}

    
    

