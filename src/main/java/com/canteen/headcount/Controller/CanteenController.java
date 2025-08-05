package com.canteen.headcount.Controller;

import com.canteen.headcount.dto.CanteenDashboardResponse;
import com.canteen.headcount.dto.SensorDataRequest;
import com.canteen.headcount.entity.HeadcountData;
import com.canteen.headcount.service.CanteenService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/canteen")
public class CanteenController {

    @Autowired
    private CanteenService canteenService;

    /**
     * Endpoint for sensors to send plate lift data
     * POST /api/canteen/sensor-data
     */
    @PostMapping("/sensor-data")
    public ResponseEntity<String> receiveSensorData(@RequestBody SensorDataRequest request) {
        try {
            HeadcountData savedData = canteenService.processSensorData(request);
            return ResponseEntity.ok("Sensor data processed successfully. ID: " + savedData.getId());
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.internalServerError().body("Error processing sensor data: " + e.getMessage());
        }
    }

    /**
     * Endpoint to get dashboard data for a specific canteen
     * GET /api/canteen/dashboard/{canteenId}
     */
    @GetMapping("/dashboard/{canteenId}")
    public ResponseEntity<CanteenDashboardResponse> getDashboardData(@PathVariable String canteenId) {
        try {
            CanteenDashboardResponse response = canteenService.getDashboardData(canteenId);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.internalServerError().build();
        }
    }

    /**
     * Health check endpoint
     */
    @GetMapping("/health")
    public ResponseEntity<String> healthCheck() {
        return ResponseEntity.ok("Bosch Canteen Headcount System is running!");
    }
}
