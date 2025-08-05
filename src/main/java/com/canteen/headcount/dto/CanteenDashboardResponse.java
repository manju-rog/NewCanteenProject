package com.canteen.headcount.dto;

import java.time.LocalDateTime;
import java.util.Map;

public class CanteenDashboardResponse {
    private String canteenId;
    private LocalDateTime lastUpdated;
    private Integer totalHeadcount;
    private String currentDate;
    
    // Baine Marie counts
    private Map<String, Integer> baineMarieCount;
    
    // Shift meal counts
    private Map<String, Integer> shiftMealCount;
    
    // Constructors
    public CanteenDashboardResponse() {}
    
    // Getters and Setters
    public String getCanteenId() { return canteenId; }
    public void setCanteenId(String canteenId) { this.canteenId = canteenId; }
    
    public LocalDateTime getLastUpdated() { return lastUpdated; }
    public void setLastUpdated(LocalDateTime lastUpdated) { this.lastUpdated = lastUpdated; }
    
    public Integer getTotalHeadcount() { return totalHeadcount; }
    public void setTotalHeadcount(Integer totalHeadcount) { this.totalHeadcount = totalHeadcount; }
    
    public String getCurrentDate() { return currentDate; }
    public void setCurrentDate(String currentDate) { this.currentDate = currentDate; }
    
    public Map<String, Integer> getBaineMarieCount() { return baineMarieCount; }
    public void setBaineMarieCount(Map<String, Integer> baineMarieCount) { this.baineMarieCount = baineMarieCount; }
    
    public Map<String, Integer> getShiftMealCount() { return shiftMealCount; }
    public void setShiftMealCount(Map<String, Integer> shiftMealCount) { this.shiftMealCount = shiftMealCount; }
}