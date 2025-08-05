package com.canteen.headcount.dto;

import java.time.LocalDateTime;

public class SensorDataRequest {
    private String canteenId;
    private String bainemarie;
    private String location;
    private Integer count;
    private LocalDateTime timestamp;
    
    // Constructors
    public SensorDataRequest() {}
    
    public SensorDataRequest(String canteenId, String bainemarie, String location, Integer count) {
        this.canteenId = canteenId;
        this.bainemarie = bainemarie;
        this.location = location;
        this.count = count;
        this.timestamp = LocalDateTime.now();
    }
    
    // Getters and Setters
    public String getCanteenId() { return canteenId; }
    public void setCanteenId(String canteenId) { this.canteenId = canteenId; }
    
    public String getBainemarie() { return bainemarie; }
    public void setBainemarie(String bainemarie) { this.bainemarie = bainemarie; }
    
    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }
    
    public Integer getCount() { return count; }
    public void setCount(Integer count) { this.count = count; }
    
    public LocalDateTime getTimestamp() { return timestamp; }
    public void setTimestamp(LocalDateTime timestamp) { this.timestamp = timestamp; }
}