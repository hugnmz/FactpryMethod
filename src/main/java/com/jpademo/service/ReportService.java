package com.jpademo.service;

import com.jpademo.model.ReportType;
import com.jpademo.model.Student;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class ReportService {

    public List<Student> prepare(List<Student> students, ReportType reportType){
        if(ReportType.ATTENDANCE == reportType){
            return students.stream()
                    .filter(s -> s.getAttendanceCount() >=3)
                    .sorted(Comparator.comparingInt(Student::getAttendanceCount).reversed()
                            .thenComparing(Student::getName))
                    .collect(Collectors.toList());
        }
        return students.stream()
                .sorted(Comparator.comparingDouble(Student::getScore).reversed())
                .collect(Collectors.toList());
    }

    public String header(ReportType type) {
        if (type == ReportType.ATTENDANCE) {
            return "Attendance Report - Only >=3 sessions";
        }
        return "Performance Report - Ranked A/B/C/D";
    }

}
