package com.kk.main;

import com.vaccine.model.User;

public class CoronaVaccineApp {
    public static void main(String[] args) {
        User user1 = new User("Ramesh", 45, true);  // Eligible
        User user2 = new User("Suresh", 17, false); // Not eligible

        Thread thread1 = new Thread(() -> {
            try {
                user1.bookDose();
            } catch (RuntimeException e) {
                System.out.println(e.getMessage());
            }
        });

        Thread thread2 = new Thread(() -> {
            try {
                user2.bookDose();
            } catch (RuntimeException e) {
                System.out.println(e.getMessage());
            }
        });

        thread1.start();
        thread2.start();
    }
}

