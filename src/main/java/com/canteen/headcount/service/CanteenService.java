package com.canteen.headcount.service;

import com.canteen.headcount.dto.CanteenDashboardResponse;
import com.canteen.headcount.dto.SensorDataRequest;
import com.canteen.headcount.entity.HeadcountData;
import com.canteen.headcount.repository.HeadcountRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class CanteenService {
    
    @Autowired
    private HeadcountRepository headcountRepository;
    
    /**
     * Process sensor data when plate is lifted
     */
    public HeadcountData processSensorData(SensorDataRequest request) {
        HeadcountData data = new HeadcountData(
            request.getCanteenId(),
            request.getTimestamp() != null ? request.getTimestamp() : LocalDateTime.now(),
            request.getBainemarie(),
            request.getLocation(),
            request.getCount()
        );
        
        return headcountRepository.save(data);
    }
    
    /**
     * Get dashboard data for a specific canteen
     */
    public CanteenDashboardResponse getDashboardData(String canteenId) {
        CanteenDashboardResponse response = new CanteenDashboardResponse();
        response.setCanteenId(canteenId);
        response.setLastUpdated(LocalDateTime.now());
        response.setCurrentDate(LocalDate.now().toString());
        
        // Get today's data
        LocalDateTime startOfDay = LocalDate.now().atStartOfDay();
        LocalDateTime endOfDay = LocalDate.now().atTime(23, 59, 59);
        List<HeadcountData> todayData = headcountRepository.findByCanteenIdAndTimestampBetweenOrderByTimestampDesc(canteenId, startOfDay, endOfDay);
        
        // Calculate Baine Marie counts
        Map<String, Integer> baineMarieCount = calculateBaineMarieCount(canteenId);
        response.setBaineMarieCount(baineMarieCount);
        
        // Calculate shift meal counts based on time slots
        Map<String, Integer> shiftMealCount = calculateShiftMealCount(canteenId);
        response.setShiftMealCount(shiftMealCount);
        
        // Calculate total headcount
        int totalHeadcount = shiftMealCount.values().stream().mapToInt(Integer::intValue).sum();
        response.setTotalHeadcount(totalHeadcount);
        
        return response;
    }
    
    private Map<String, Integer> calculateBaineMarieCount(String canteenId) {
        Map<String, Integer> counts = new HashMap<>();
        
        // Initialize Baine Marie counts
        for (int i = 1; i <= 4; i++) {
            for (int j = 1; j <= 2; j++) {
                String key = "baineMarie" + i + "_" + j;
                counts.put(key, 0);
                
                // Get latest count for this specific Baine Marie
                List<HeadcountData> baineMarieData = headcountRepository.findByCanteenIdAndBainemarieOrderByTimestampDesc(
                    canteenId, 
                    key, 
                    org.springframework.data.domain.PageRequest.of(0, 1)
                );
                
                if (!baineMarieData.isEmpty()) {
                    counts.put(key, baineMarieData.get(0).getCount());
                }
            }
        }
        
        return counts;
    }
    
    private Map<String, Integer> calculateShiftMealCount(String canteenId) {
        Map<String, Integer> shiftCounts = new HashMap<>();
        LocalTime now = LocalTime.now();
        
        // Define meal time slots based on Bosch canteen timings
        Map<String, LocalTime[]> mealSlots = getMealTimeSlots();
        
        for (Map.Entry<String, LocalTime[]> entry : mealSlots.entrySet()) {
            String mealKey = entry.getKey();
            LocalTime startTime = entry.getValue()[0];
            LocalTime endTime = entry.getValue()[1];
            
            // Only calculate for completed meal slots
            if (now.isAfter(endTime)) {
                LocalDateTime startDateTime = LocalDate.now().atTime(startTime);
                LocalDateTime endDateTime = LocalDate.now().atTime(endTime);
                
                List<HeadcountData> mealData = headcountRepository.findByCanteenIdAndTimestampBetweenOrderByTimestampAsc(
                    canteenId, startDateTime, endDateTime);
                
                int headcount = calculateHeadcountDifference(mealData);
                shiftCounts.put(mealKey, headcount);
            } else {
                shiftCounts.put(mealKey, 0);
            }
        }
        
        return shiftCounts;
    }
    
    private Map<String, LocalTime[]> getMealTimeSlots() {
        Map<String, LocalTime[]> slots = new HashMap<>();
        
        // First Shift
        slots.put("firstShiftBreakfast", new LocalTime[]{LocalTime.of(5, 30), LocalTime.of(6, 0)});
        slots.put("firstShiftLunch1", new LocalTime[]{LocalTime.of(10, 0), LocalTime.of(10, 30)});
        slots.put("firstShiftLunch2", new LocalTime[]{LocalTime.of(10, 45), LocalTime.of(11, 15)});
        slots.put("firstShiftSnacks", new LocalTime[]{LocalTime.of(14, 0), LocalTime.of(14, 30)});
        
        // General Shift
        slots.put("generalShiftBreakfast", new LocalTime[]{LocalTime.of(7, 15), LocalTime.of(7, 45)});
        slots.put("generalShiftLunch1", new LocalTime[]{LocalTime.of(11, 30), LocalTime.of(12, 0)});
        slots.put("generalShiftLunch2", new LocalTime[]{LocalTime.of(12, 30), LocalTime.of(13, 0)});
        
        // Second Shift
        slots.put("secondShiftSnacks", new LocalTime[]{LocalTime.of(13, 30), LocalTime.of(14, 0)});
        slots.put("secondShiftDinner1", new LocalTime[]{LocalTime.of(18, 30), LocalTime.of(19, 0)});
        slots.put("secondShiftDinner2", new LocalTime[]{LocalTime.of(19, 15), LocalTime.of(19, 45)});
        slots.put("secondShiftTea", new LocalTime[]{LocalTime.of(22, 0), LocalTime.of(22, 15)});
        
        // Third Shift
        slots.put("thirdShiftTea", new LocalTime[]{LocalTime.of(21, 30), LocalTime.of(22, 0)});
        slots.put("thirdShiftSnacks", new LocalTime[]{LocalTime.of(2, 0), LocalTime.of(2, 30)});
        slots.put("thirdShiftBreakfast", new LocalTime[]{LocalTime.of(6, 0), LocalTime.of(6, 20)});
        
        return slots;
    }
    
    private int calculateHeadcountDifference(List<HeadcountData> data) {
        if (data.isEmpty()) return 0;
        
        int minCount = data.stream().mapToInt(HeadcountData::getCount).min().orElse(0);
        int maxCount = data.stream().mapToInt(HeadcountData::getCount).max().orElse(0);
        
        return maxCount - minCount;
    }
}