
package com.example.securitydemo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class RoleTestController {

    @GetMapping("/api/users/profile")
    public String userProfile() {
        return "Welcome! You have accessed the USER endpoint.";
    }

    @GetMapping("/api/admin/dashboard")
    public String adminDashboard() {
        return "Welcome! You have accessed the ADMIN dashboard.";
    }

    @GetMapping("/api/manager/reports")
    public String managerReports() {
        return "Welcome! You have accessed the MANAGER reports.";
    }
}
