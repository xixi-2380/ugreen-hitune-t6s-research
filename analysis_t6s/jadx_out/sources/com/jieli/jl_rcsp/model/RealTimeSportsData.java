package com.jieli.jl_rcsp.model;

import D0.c;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class RealTimeSportsData {
    private int calorie;
    private float distance;
    private int duration;
    private int exerciseStatus;
    private int heartRate;
    private float pace;
    private float speed;
    private int step;
    private int stepFreq;
    private int stride;
    private byte version;

    public int getCalorie() {
        return this.calorie;
    }

    public float getDistance() {
        return this.distance;
    }

    public int getDuration() {
        return this.duration;
    }

    public int getExerciseStatus() {
        return this.exerciseStatus;
    }

    public int getHeartRate() {
        return this.heartRate;
    }

    public float getPace() {
        return this.pace;
    }

    public float getSpeed() {
        return this.speed;
    }

    public int getStep() {
        return this.step;
    }

    public int getStepFreq() {
        return this.stepFreq;
    }

    public int getStride() {
        return this.stride;
    }

    public byte getVersion() {
        return this.version;
    }

    public RealTimeSportsData setCalorie(int i3) {
        this.calorie = i3;
        return this;
    }

    public RealTimeSportsData setDistance(float f10) {
        this.distance = f10;
        return this;
    }

    public RealTimeSportsData setDuration(int i3) {
        this.duration = i3;
        return this;
    }

    public RealTimeSportsData setExerciseStatus(int i3) {
        this.exerciseStatus = i3;
        return this;
    }

    public RealTimeSportsData setHeartRate(int i3) {
        this.heartRate = i3;
        return this;
    }

    public RealTimeSportsData setPace(float f10) {
        this.pace = f10;
        return this;
    }

    public RealTimeSportsData setSpeed(float f10) {
        this.speed = f10;
        return this;
    }

    public RealTimeSportsData setStep(int i3) {
        this.step = i3;
        return this;
    }

    public RealTimeSportsData setStepFreq(int i3) {
        this.stepFreq = i3;
        return this;
    }

    public RealTimeSportsData setStride(int i3) {
        this.stride = i3;
        return this;
    }

    public RealTimeSportsData setVersion(byte b10) {
        this.version = b10;
        return this;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("RealTimeSportsData{version=");
        sb2.append((int) this.version);
        sb2.append(", step=");
        sb2.append(this.step);
        sb2.append(", distance=");
        sb2.append(this.distance);
        sb2.append(", duration=");
        sb2.append(this.duration);
        sb2.append(", speed=");
        sb2.append(this.speed);
        sb2.append(", pace=");
        sb2.append(this.pace);
        sb2.append(", calorie=");
        sb2.append(this.calorie);
        sb2.append(", stepFreq=");
        sb2.append(this.stepFreq);
        sb2.append(", stride=");
        sb2.append(this.stride);
        sb2.append(", exerciseStatus=");
        sb2.append(this.exerciseStatus);
        sb2.append(", heartRate=");
        return c.m(sb2, this.heartRate, '}');
    }
}
