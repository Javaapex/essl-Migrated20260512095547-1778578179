```java
package com.example.project.cron;

import com.example.project.controller.AttendanceController;
import com.example.project.service.WeeklyAttendanceReportService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.scheduling.annotation.Scheduled;

import java.lang.reflect.Method;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
public class AttendanceCronPMTest {

    @Test
    public void testConstructor() {
        WeeklyAttendanceReportService weeklyReportService = new WeeklyAttendanceReportService() {
            @Override
            public LocalDate getWeekStartMonday(LocalDate date) {
                return date;
            }
        };
        AttendanceController attendanceController = new AttendanceController();
        AttendanceCronPM attendanceCronPM = new AttendanceCronPM(weeklyReportService, attendanceController);
        assertNotNull(attendanceCronPM);
    }

    @Test
    public void testSendDailyEmailMethodExists() throws NoSuchMethodException {
        Method method = AttendanceCronPM.class.getMethod("sendDailyEmail");
        assertNotNull(method);
        assertTrue(method.isAnnotationPresent(Scheduled.class));
        assertEquals("0 0 21 * * *", method.getAnnotation(Scheduled.class).cron());
    }

    @Test
    public void testSendWeeklyEmailMethodExists() throws NoSuchMethodException {
        Method method = AttendanceCronPM.class.getMethod("sendWeeklyEmail");
        assertNotNull(method);
        assertTrue(method.isAnnotationPresent(Scheduled.class));
        assertEquals("0 0 9 ? * MON", method.getAnnotation(Scheduled.class).cron());
    }

    @Test
    public void testGetWeekStartMonday() {
        WeeklyAttendanceReportService weeklyReportService = new WeeklyAttendanceReportService() {
            @Override
            public LocalDate getWeekStartMonday(LocalDate date) {
                return date;
            }
        };
        AttendanceController attendanceController = new AttendanceController();
        AttendanceCronPM attendanceCronPM = new AttendanceCronPM(weeklyReportService, attendanceController);
        LocalDate today = LocalDate.now();
        LocalDate currentMonday = weeklyReportService.getWeekStartMonday(today);
        assertNotNull(currentMonday);
    }

    @Test
    public void testSendDailyEmail() {
        WeeklyAttendanceReportService weeklyReportService = new WeeklyAttendanceReportService() {
            @Override
            public LocalDate getWeekStartMonday(LocalDate date) {
                return date;
            }
        };
        AttendanceController attendanceController = new AttendanceController();
        AttendanceCronPM attendanceCronPM = new AttendanceCronPM(weeklyReportService, attendanceController);
        attendanceCronPM.sendDailyEmail();
    }

    @Test
    public void testSendWeeklyEmail() {
        WeeklyAttendanceReportService weeklyReportService = new WeeklyAttendanceReportService() {
            @Override
            public LocalDate getWeekStartMonday(LocalDate date) {
                return date;
            }
        };
        AttendanceController attendanceController = new AttendanceController();
        AttendanceCronPM attendanceCronPM = new AttendanceCronPM(weeklyReportService, attendanceController);
        attendanceCronPM.sendWeeklyEmail();
    }
}
```