package com.example.hcia2;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class GameRecord {
    private long id;
    private long timestamp;
    private int difficulty;
    private int timeUsed;
    private int steps;
    private int score;
    private String result;

    public GameRecord() {
    }

    public GameRecord(long timestamp, int difficulty, int timeUsed, int steps, int score, String result) {
        this.timestamp = timestamp;
        this.difficulty = difficulty;
        this.timeUsed = timeUsed;
        this.steps = steps;
        this.score = score;
        this.result = result;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public long getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(long timestamp) {
        this.timestamp = timestamp;
    }

    public int getDifficulty() {
        return difficulty;
    }

    public void setDifficulty(int difficulty) {
        this.difficulty = difficulty;
    }

    public int getTimeUsed() {
        return timeUsed;
    }

    public void setTimeUsed(int timeUsed) {
        this.timeUsed = timeUsed;
    }

    public int getSteps() {
        return steps;
    }

    public void setSteps(int steps) {
        this.steps = steps;
    }

    public int getScore() {
        return score;
    }

    public void setScore(int score) {
        this.score = score;
    }

    public String getResult() {
        return result;
    }

    public void setResult(String result) {
        this.result = result;
    }

    public String getFormattedTimestamp() {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault());
        return sdf.format(new Date(timestamp));
    }

    @Override
    public String toString() {
        return "GameRecord{" +
                "id=" + id +
                ", timestamp=" + timestamp +
                ", difficulty=" + difficulty +
                ", timeUsed=" + timeUsed +
                ", steps=" + steps +
                ", score=" + score +
                ", result='" + result + '\'' +
                '}';
    }
}