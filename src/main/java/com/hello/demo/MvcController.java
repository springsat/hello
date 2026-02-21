package com.hello.demo;

import com.hello.demo.service.SalonDataService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class MvcController {
    private final SalonDataService salonDataService;

    public MvcController(SalonDataService salonDataService) {
        this.salonDataService = salonDataService;
    }

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("customerCount", salonDataService.getCustomers().size());
        model.addAttribute("serviceCount", salonDataService.getServices().size());
        model.addAttribute("appointmentCount", salonDataService.getAppointments().size());
        return "index";
    }

    @GetMapping("/customers")
    public String customers(Model model) {
        model.addAttribute("customers", salonDataService.getCustomers());
        return "customers";
    }

    @PostMapping("/customers")
    public String addCustomer(@RequestParam String name, @RequestParam String phone) {
        salonDataService.addCustomer(name, phone);
        return "redirect:/customers";
    }

    @GetMapping("/services")
    public String services(Model model) {
        model.addAttribute("services", salonDataService.getServices());
        return "services";
    }

    @PostMapping("/services")
    public String addService(@RequestParam String name, @RequestParam double price) {
        salonDataService.addService(name, price);
        return "redirect:/services";
    }

    @GetMapping("/appointments")
    public String appointments(Model model) {
        model.addAttribute("appointments", salonDataService.getAppointments());
        model.addAttribute("customers", salonDataService.getCustomers());
        model.addAttribute("services", salonDataService.getServices());
        return "appointments";
    }

    @PostMapping("/appointments")
    public String addAppointment(
            @RequestParam String customerName,
            @RequestParam String serviceName,
            @RequestParam String date,
            @RequestParam String time
    ) {
        salonDataService.addAppointment(customerName, serviceName, date, time);
        return "redirect:/appointments";
    }
}
