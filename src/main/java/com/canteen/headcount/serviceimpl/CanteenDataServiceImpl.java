package com.canteen.headcount.serviceimpl;

import com.canteen.headcount.config.DBConnection;
import org.springframework.stereotype.Service;

import java.sql.*;
import java.time.*;
import java.time.format.DateTimeFormatter;
import java.util.*;

@Service
public class CanteenDataServiceImpl {

    private static final String GET_BAINE_DATA_BY_CANTEEN =
            "SELECT * FROM bidp1_cgs.headcount WHERE canteen_id = ? AND DATE(timestamp) = ? ORDER BY timestamp ASC";

    public Map<String, Object> getCanteenData(String canteenCode) {
        Map<String, Object> result = new HashMap<>();

        LocalDate today = LocalDate.now();
        LocalDate fallbackDate = (today.getDayOfWeek() == DayOfWeek.SUNDAY) ? today.minusDays(1) : today;

        Map<String, Integer> baineCounts = new HashMap<>();
        Map<String, Integer> shiftMealCounts = new HashMap<>();

        LocalTime now = LocalTime.now();
        // For testing, override the current time (remove before production)
        now = LocalTime.of(11, 16);

        int totalHeadcount = 0;

        // Define meal time slots
        Map<String, LocalTime[]> mealSlots = new LinkedHashMap<>();
        mealSlots.put("firstShiftBreakfast", new LocalTime[]{LocalTime.of(5, 30), LocalTime.of(6, 0)});
        mealSlots.put("firstShiftLunch1", new LocalTime[]{LocalTime.of(10, 0), LocalTime.of(10, 30)});
        mealSlots.put("firstShiftLunch2", new LocalTime[]{LocalTime.of(10, 45), LocalTime.of(11, 15)});

        mealSlots.put("generalShiftBreakfast", new LocalTime[]{LocalTime.of(7, 15), LocalTime.of(7, 45)});
        mealSlots.put("generalShiftLunch1", new LocalTime[]{LocalTime.of(11, 30), LocalTime.of(12, 0)});
        mealSlots.put("generalShiftLunch2", new LocalTime[]{LocalTime.of(12, 30), LocalTime.of(13, 0)});

        mealSlots.put("secondShiftSnacks", new LocalTime[]{LocalTime.of(13, 30), LocalTime.of(14, 0)});
        mealSlots.put("secondShiftDinner1", new LocalTime[]{LocalTime.of(18, 30), LocalTime.of(19, 0)});
        mealSlots.put("secondShiftDinner2", new LocalTime[]{LocalTime.of(19, 15), LocalTime.of(19, 45)});

        mealSlots.put("secondShiftTea", new LocalTime[]{LocalTime.of(21, 30), LocalTime.of(22, 0)});
        mealSlots.put("midnightSnacks", new LocalTime[]{LocalTime.of(22, 0), LocalTime.of(22, 30)});
        mealSlots.put("thirdShiftBreakfast", new LocalTime[]{LocalTime.of(6, 0), LocalTime.of(6, 30)});

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement ps = connection.prepareStatement(GET_BAINE_DATA_BY_CANTEEN)) {

            ps.setString(1, canteenCode);
            ps.setDate(2, java.sql.Date.valueOf(fallbackDate));

            try (ResultSet rs = ps.executeQuery()) {
                List<Map<String, Object>> dataList = new ArrayList<>();

                while (rs.next()) {
                    Timestamp ts = rs.getTimestamp("timestamp");
                    LocalTime recordTime = ts.toLocalDateTime().toLocalTime();

                    Map<String, Object> row = new HashMap<>();
                    row.put("timestamp", ts);
                    row.put("count", rs.getInt("count"));
                    dataList.add(row);

                    // Baine Marie counts
                    for (int i = 1; i <= 4; i++) {
                        for (int j = 1; j <= 2; j++) {
                            String key = "baineMarie" + i + "_" + j;
                            baineCounts.put(key, rs.getInt("baine_marie_" + i + "_" + j));
                        }
                    }
                }

                // Meal-wise headcount diff calculation
                for (Map.Entry<String, LocalTime[]> entry : mealSlots.entrySet()) {
                    String mealKey = entry.getKey();
                    LocalTime start = entry.getValue()[0];
                    LocalTime end = entry.getValue()[1];

                    if (now.isBefore(end)) continue;

                    int min = Integer.MAX_VALUE;
                    int max = Integer.MIN_VALUE;

                    for (Map<String, Object> row : dataList) {
                        LocalTime t = ((Timestamp) row.get("timestamp")).toLocalDateTime().toLocalTime();
                        if (!t.isBefore(start) && !t.isAfter(end)) {
                            int count = (int) row.get("count");
                            min = Math.min(min, count);
                            max = Math.max(max, count);
                        }
                    }

                    int diff = (min == Integer.MAX_VALUE || max == Integer.MIN_VALUE) ? 0 : (max - min);
                    shiftMealCounts.put(mealKey, diff);
                    totalHeadcount += diff;
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        // Final result
        result.putAll(baineCounts);
        result.putAll(shiftMealCounts);
        result.put("totalHeadcount", totalHeadcount);
        result.put("lastUpdatedTime", LocalTime.now().format(DateTimeFormatter.ofPattern("HH:mm:ss")));
        result.put("date", fallbackDate.toString());

        return result;
    }
}
