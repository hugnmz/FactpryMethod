package com.jpademo.factory;

import com.jpademo.exporter.CsvReportExporter;
import com.jpademo.exporter.ReportExporter;

public class PdfExporterFactory extends ExporterFactory{
    @Override
    protected ReportExporter createExporter() {
        return new CsvReportExporter();
    }
}
