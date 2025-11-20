package com.example.hcia2;

import org.greenrobot.greendao.annotation.Entity;
import org.greenrobot.greendao.annotation.Generated;
import org.greenrobot.greendao.annotation.Id;
import org.greenrobot.greendao.annotation.NotNull;

@Entity
public class GameHistory {
    @Id(autoincrement = true)
    private Long id;
    @NotNull
    private String phoneNumber;
    private int level;
    private int step;
    private int time;
    private int score;
    private long finishTime;

    @Generated(hash = 1141179304)
    public GameHistory(Long id, @NotNull String phoneNumber, int level, int step, int time, int score, long finishTime) {
        this.id = id;
        this.phoneNumber = phoneNumber;
        this.level = level;
        this.step = step;
        this.time = time;
        this.score = score;
        this.finishTime = finishTime;
    }

    @Generated(hash = 1028371500)
    public GameHistory() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    @NotNull
    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(@NotNull String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public int getLevel() {
        return level;
    }

    public void setLevel(int level) {
        this.level = level;
    }

    public int getStep() {
        return step;
    }

    public void setStep(int step) {
        this.step = step;
    }

    public int getTime() {
        return time;
    }

    public void setTime(int time) {
        this.time = time;
    }

    public int getScore() {
        return score;
    }

    public void setScore(int score) {
        this.score = score;
    }

    public long getFinishTime() {
        return finishTime;
    }

    public void setFinishTime(long finishTime) {
        this.finishTime = finishTime;
    }
}