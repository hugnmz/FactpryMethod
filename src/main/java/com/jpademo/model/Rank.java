package com.jpademo.model;

public enum Rank {
    A, B, C, D;

    public static Rank fromScore(double score) {
        if (score >= 8.5) return A;
        if (score >= 7.0) return B;
        if (score >= 5.5) return C;
        return D;
    }
}
