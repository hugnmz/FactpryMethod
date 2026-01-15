package com.jpademo.factory;

import com.jpademo.exporter.ReportExporter;
import com.jpademo.model.ReportType;
import com.jpademo.model.Student;

import java.util.List;

public abstract class ExporterFactory {
    protected abstract ReportExporter createExporter();

    public String exportReport(List<Student> students, ReportType reportType){
        ReportExporter reportExporter = createExporter();
        return reportExporter.export(students, reportType);
    }

}
