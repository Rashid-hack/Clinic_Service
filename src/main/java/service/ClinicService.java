package service;

import model.Patient;

import java.util.*;

public class ClinicService {

   private List<Patient> patients = new ArrayList<>();
   private Queue<Patient> waitingPatients = new LinkedList<>();

    public void addPatient(Patient p){
        patients.add(p);
        waitingPatients.offer(p);
    }

    public void callNext(){
        if (waitingPatients.isEmpty()){
            System.out.println("Növbə boşdur");
            return;
        }
        System.out.println("Xidmət olundu: " + waitingPatients.poll().getName());
    }

    public void showQueue(){
        Iterator<Patient> it = waitingPatients.iterator();
        while (it.hasNext()){
            System.out.println(it.next());
        }
    }
}
