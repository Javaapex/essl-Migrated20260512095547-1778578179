```java
package com.example.project.controller;

import com.example.project.model.AttendanceRecord;
import com.example.project.model.AttendanceSoapData;
import com.example.project.model.AttendanceReportLog;
import com.example.project.model.HistoryEntry;
import com.example.project.service.AttendanceService;
import com.example.project.service.EmailService;
import com.example.project.service.WeeklyAttendanceReportService;
import com.example.project.service.AttendanceReportLogService;
import com.example.project.soap.SoapClient;
import com.example.project.soap.SoapParser;
import jakarta.xml.soap.SOAPMessage;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.time.LocalDate;
import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

public class AttendanceControllerTest {

    @Test
    void testBuildSummary() {
        AttendanceController controller = new AttendanceController(null, null, null, null, null);
        assertEquals("1 Employee", controller.buildSummary(1, "Manual"));
        assertEquals("2 Employees", controller.buildSummary(2, "Manual"));
        assertEquals("1 Employee", controller.buildSummary(1, "Cron"));
        assertEquals("2 Employees", controller.buildSummary(2, "Cron"));
    }

    @Test
    void testGetAttendanceDaily() {
        AttendanceService attendanceService = new AttendanceService() {
            @Override
            public List<AttendanceRecord> processSoapData(List<AttendanceSoapData> rawData) {
                return new ArrayList<>();
            }
        };
        SoapClient soapClient = new SoapClient() {
            @Override
            public SOAPMessage callSoap(String startDate, String endDate) {
                return null;
            }
        };
        AttendanceController controller = new AttendanceController(attendanceService, soapClient, null, null, null);
        ResponseEntity<Map<String, Object>> response = controller.getAttendance(null, "daily");
        assertEquals(HttpStatus.OK, response.getStatusCode());
    }

    @Test
    void testGetAttendanceWeekly() {
        AttendanceService attendanceService = new AttendanceService() {
            @Override
            public List<AttendanceRecord> processSoapData(List<AttendanceSoapData> rawData) {
                return new ArrayList<>();
            }
        };
        SoapClient soapClient = new SoapClient() {
            @Override
            public SOAPMessage callSoap(String startDate, String endDate) {
                return null;
            }
        };
        WeeklyAttendanceReportService weeklyReportService = new WeeklyAttendanceReportService() {
            @Override
            public LocalDate getWeekStartMonday(LocalDate date) {
                return LocalDate.now();
            }
        };
        AttendanceController controller = new AttendanceController(attendanceService, soapClient, null, weeklyReportService, null);
        ResponseEntity<Map<String, Object>> response = controller.getAttendance(null, "weekly");
        assertEquals(HttpStatus.OK, response.getStatusCode());
    }

    @Test
    void testSendEmail() {
        EmailService emailService = new EmailService() {
            @Override
            public void sendHtmlEmail(String[] to, String[] cc, String[] bcc, String subject, String htmlBody) {
            }
        };
        AttendanceController controller = new AttendanceController(null, null, emailService, null, null);
        AttendanceController.EmailRequest request = new AttendanceController.EmailRequest();
        request.to = new ArrayList<>();
        request.to.add("test@example.com");
        ResponseEntity<Map<String, Object>> response = controller.sendEmail(request);
        assertEquals(HttpStatus.OK, response.getStatusCode());
    }

    @Test
    void testGetHistory() {
        AttendanceReportLogService reportLogService = new AttendanceReportLogService() {
            @Override
            public List<AttendanceReportLog> findAll() {
                return new ArrayList<>();
            }
        };
        AttendanceController controller = new AttendanceController(null, null, null, null, reportLogService);
        ResponseEntity<List<HistoryEntry>> response = controller.getHistory();
        assertEquals(HttpStatus.OK, response.getStatusCode());
    }

    @Test
    void testHistoryEntry() {
        AttendanceController.HistoryEntry entry = new AttendanceController.HistoryEntry();
        assertNotNull(entry);
    }

    @Test
    void testEmailRequest() {
        AttendanceController.EmailRequest request = new AttendanceController.EmailRequest();
        assertNotNull(request);
    }
}
```