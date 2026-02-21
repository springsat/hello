package com.hello.demo.service;

import com.hello.demo.model.Appointment;
import com.hello.demo.model.Customer;
import com.hello.demo.model.SalonService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class SalonDataService {
    private final AtomicLong idGenerator = new AtomicLong(0);
    private final List<Customer> customers = new ArrayList<>();
    private final List<SalonService> services = new ArrayList<>();
    private final List<Appointment> appointments = new ArrayList<>();

    public SalonDataService() {
        addService("Hair Cut", 20.0);
        addService("Hair Color", 50.0);
        addService("Facial", 35.0);
    }

    public List<Customer> getCustomers() {
        return customers;
    }

    public List<SalonService> getServices() {
        return services;
    }

    public List<Appointment> getAppointments() {
        return appointments;
    }

    public void addCustomer(String name, String phone) {
        customers.add(new Customer(idGenerator.incrementAndGet(), name, phone));
    }

    public void addService(String name, double price) {
        services.add(new SalonService(idGenerator.incrementAndGet(), name, price));
    }

    public void addAppointment(String customerName, String serviceName, String date, String time) {
        appointments.add(new Appointment(idGenerator.incrementAndGet(), customerName, serviceName, date, time));
    }
}
