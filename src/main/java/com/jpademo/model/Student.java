package com.jpademo.model;

public class Student {
    private final int id;
    private final String name;
    private final int attendanceCount;
    private final double score;

    public Student(int id, String name, int attendanceCount, double score) {
        this.id = id;
        this.name = name;
        this.attendanceCount = attendanceCount;
        this.score = score;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public int getAttendanceCount() { return attendanceCount; }
    public double getScore() { return score; }
}
