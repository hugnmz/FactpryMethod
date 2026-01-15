package com.jpademo.exporter;

import com.jpademo.model.ReportType;
import com.jpademo.model.Student;

import java.util.List;

public interface ReportExporter {
    String export(List<Student> data, ReportType type);

}
