package com.bank.dashboard.controller;

import com.bank.config.JwtUtil;
import com.bank.dashboard.dto.DashboardResponse;
import com.bank.dashboard.service.DashboardService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/dashboard")
@CrossOrigin(origins = "http://localhost:4200")
public class DashboardController {

    @Autowired
    private DashboardService dashboardService;

    @Autowired
    private JwtUtil jwtUtil;

    private Long getUserIdFromToken(HttpServletRequest httpRequest) {
        String token = httpRequest.getHeader("Authorization").substring(7);
        return jwtUtil.getUserIdFromToken(token);
    }

    @GetMapping
    public ResponseEntity<DashboardResponse> getDashboard(HttpServletRequest httpRequest) {
        Long userId = getUserIdFromToken(httpRequest);
        return ResponseEntity.ok(dashboardService.getDashboardData(userId));
    }
}