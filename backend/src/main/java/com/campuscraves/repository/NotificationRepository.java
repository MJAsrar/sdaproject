package com.campuscraves.repository;

import com.campuscraves.model.Notification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface NotificationRepository extends JpaRepository<Notification, Integer> {
    List<Notification> findByStudentIDOrderByTimestampDesc(Integer studentID);
    List<Notification> findByStudentIDAndIsReadFalse(Integer studentID);
    Long countByStudentIDAndIsReadFalse(Integer studentID);
}

