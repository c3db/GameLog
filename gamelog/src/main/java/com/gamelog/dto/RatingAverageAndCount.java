package com.gamelog.dto;

public class RatingAverageAndCount {
    private Double average;
    private Long count;

    public RatingAverageAndCount(Double average, Long count) {
        this.average = average;
        this.count = count;
    }

    public Double getAverage() {
        return average;
    }

    public void setAverage(Double average) {
        this.average = average;
    }

    public Long getCount() {
        return count;
    }

    public void setCount(Long count) {
        this.count = count;
    }
}
