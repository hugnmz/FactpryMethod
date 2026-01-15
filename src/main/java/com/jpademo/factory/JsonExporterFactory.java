package com.jpademo.factory;

import com.jpademo.exporter.JsonReportExporter;
import com.jpademo.exporter.ReportExporter;

public class JsonExporterFactory extends ExporterFactory{
    @Override
    protected ReportExporter createExporter() {
        return new JsonReportExporter();
    }
}
