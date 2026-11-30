package service;

import model.Patient;

import java.util.*;

public class ClinicService {

    private List<Patient> patients = new ArrayList<>();
    private Queue<Patient> waitingPatients = new LinkedList<>();

    public void addPatient(Patient p) {
        patients.add(p);
        waitingPatients.offer(p);
    }

    public void callNext() {
        if (waitingPatients.isEmpty()) {
            System.out.println("Növbə boşdur");
            return;
        }
        System.out.println("Xidmət olundu: " + waitingPatients.poll().getName());
    }

    public void showQueue() {
        Iterator<Patient> it = waitingPatients.iterator();
        while (it.hasNext()) {
            System.out.println(it.next());
        }
        if (waitingPatients.isEmpty()){
            System.out.println("Növbə boşdur!");
        }
    }

    public void showSortedById() {
        List<Patient> copyPatients = new ArrayList<>(patients);
        Collections.sort(copyPatients);
        System.out.println(copyPatients);
    }

    public void showSortedByName() {
        List<Patient> copyPatients = new ArrayList<>(patients);
        Comparator<Patient> byName = Comparator.comparing(Patient::getName);
        copyPatients.sort(byName);
        System.out.println(copyPatients);
    }

    public void showSortedByAge() {
        List<Patient> copyPatients = new ArrayList<>(patients);
        Comparator<Patient> byAge = Comparator.comparing(Patient::getAge).reversed();
        copyPatients.sort(byAge);
        System.out.println(copyPatients);
    }

    public void removeById(int id) {
        boolean removed = false;
        Iterator<Patient> patientIterator = patients.iterator();
        while (patientIterator.hasNext()) {
            Patient p = patientIterator.next();
            if (p.getId() == id) {
                patientIterator.remove();
                removed = true;
                break;
            }
        }
        if (!removed) {
            System.out.println("Xəstə tapılmadı");
        }

        Iterator<Patient> waitIterator = waitingPatients.iterator();
        while (waitIterator.hasNext()) {
            Patient w = waitIterator.next();
            if (w.getId() == id) {
                waitIterator.remove();
                break;
            }
        }
    }
}
