```java
package com.example.project.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class AttendanceRecordTest {

    @Test
    public void testGetSetUserId() {
        AttendanceRecord attendanceRecord = new AttendanceRecord();
        attendanceRecord.setUserId("testUser");
        assertEquals("testUser", attendanceRecord.getUserId());
    }

    @Test
    public void testGetSetUserName() {
        AttendanceRecord attendanceRecord = new AttendanceRecord();
        attendanceRecord.setUserName("Test User");
        assertEquals("Test User", attendanceRecord.getUserName());
    }

    @Test
    public void testGetSetDate() {
        AttendanceRecord attendanceRecord = new AttendanceRecord();
        attendanceRecord.setDate(LocalDate.of(2022, 1, 1));
        assertEquals(LocalDate.of(2022, 1, 1), attendanceRecord.getDate());
    }

    @Test
    public void testGetSetInTime() {
        AttendanceRecord attendanceRecord = new AttendanceRecord();
        attendanceRecord.setInTime(LocalDateTime.of(2022, 1, 1, 8, 0));
        assertEquals(LocalDateTime.of(2022, 1, 1, 8, 0), attendanceRecord.getInTime());
    }

    @Test
    public void testGetSetOutTime() {
        AttendanceRecord attendanceRecord = new AttendanceRecord();
        attendanceRecord.setOutTime(LocalDateTime.of(2022, 1, 1, 17, 0));
        assertEquals(LocalDateTime.of(2022, 1, 1, 17, 0), attendanceRecord.getOutTime());
    }

    @Test
    public void testGetDuration() {
        AttendanceRecord attendanceRecord = new AttendanceRecord();
        attendanceRecord.setInTime(LocalDateTime.of(2022, 1, 1, 8, 0));
        attendanceRecord.setOutTime(LocalDateTime.of(2022, 1, 1, 14, 4));
        assertEquals("6h 4m", attendanceRecord.getDuration());
    }

    @Test
    public void testGetDurationNoInTime() {
        AttendanceRecord attendanceRecord = new AttendanceRecord();
        attendanceRecord.setOutTime(LocalDateTime.of(2022, 1, 1, 14, 4));
        assertNull(attendanceRecord.getDuration());
    }

    @Test
    public void testGetDurationNoOutTime() {
        AttendanceRecord attendanceRecord = new AttendanceRecord();
        attendanceRecord.setInTime(LocalDateTime.of(2022, 1, 1, 8, 0));
        assertNull(attendanceRecord.getDuration());
    }

    @Test
    public void testUpdateDuration() {
        AttendanceRecord attendanceRecord = new AttendanceRecord();
        attendanceRecord.setInTime(LocalDateTime.of(2022, 1, 1, 8, 0));
        attendanceRecord.setOutTime(LocalDateTime.of(2022, 1, 1, 14, 4));
        assertEquals("6h 4m", attendanceRecord.getDuration());
        attendanceRecord.setOutTime(LocalDateTime.of(2022, 1, 1, 14, 5));
        assertEquals("6h 5m", attendanceRecord.getDuration());
    }
}
```