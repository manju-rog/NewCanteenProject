package com.canteen.headcount.repository;

import com.canteen.headcount.entity.HeadcountData;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface HeadcountRepository extends JpaRepository<HeadcountData, Long> {
    
    List<HeadcountData> findByCanteenIdAndTimestampBetweenOrderByTimestampDesc(String canteenId, LocalDateTime startTime, LocalDateTime endTime);
    
    List<HeadcountData> findByCanteenIdAndTimestampBetweenOrderByTimestampAsc(String canteenId, LocalDateTime startTime, LocalDateTime endTime);
    
    List<HeadcountData> findByCanteenIdAndBainemarieOrderByTimestampDesc(String canteenId, String bainemarie, Pageable pageable);
}