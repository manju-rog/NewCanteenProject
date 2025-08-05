package com.canteen.headcount.entity;

import javax.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "headcount")
public class HeadcountData {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "canteen_id")
    private String canteenId;
    
    @Column(name = "timestamp")
    private LocalDateTime timestamp;
    
    @Column(name = "bainemarie")
    private String bainemarie;
    
    @Column(name = "location")
    private String location;
    
    @Column(name = "count")
    private Integer count;
    
    // Constructors
    public HeadcountData() {}
    
    public HeadcountData(String canteenId, LocalDateTime timestamp, String bainemarie, String location, Integer count) {
        this.canteenId = canteenId;
        this.timestamp = timestamp;
        this.bainemarie = bainemarie;
        this.location = location;
        this.count = count;
    }
    
    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public String getCanteenId() { return canteenId; }
    public void setCanteenId(String canteenId) { this.canteenId = canteenId; }
    
    public LocalDateTime getTimestamp() { return timestamp; }
    public void setTimestamp(LocalDateTime timestamp) { this.timestamp = timestamp; }
    
    public String getBainemarie() { return bainemarie; }
    public void setBainemarie(String bainemarie) { this.bainemarie = bainemarie; }
    
    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }
    
    public Integer getCount() { return count; }
    public void setCount(Integer count) { this.count = count; }
}