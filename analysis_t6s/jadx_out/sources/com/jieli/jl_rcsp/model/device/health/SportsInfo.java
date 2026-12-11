package com.jieli.jl_rcsp.model.device.health;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class SportsInfo {
    private int endTime;
    private int[] exerciseIntensityState;
    private int heartRateMode;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private int f23147id;
    private boolean isNeedAppGPS;
    private int mode;
    private int readRealTimeDataInterval;
    private short recordFileId;
    private int recordFileSize;
    private int recoveryTime;
    private int state = -1;

    public SportsInfo() {
    }

    public int getEndTime() {
        return this.endTime;
    }

    public int[] getExerciseIntensityState() {
        return this.exerciseIntensityState;
    }

    public int getHeartRateMode() {
        return this.heartRateMode;
    }

    public int getId() {
        return this.f23147id;
    }

    public int getMode() {
        return this.mode;
    }

    public int getReadRealTimeDataInterval() {
        return this.readRealTimeDataInterval;
    }

    public short getRecordFileId() {
        return this.recordFileId;
    }

    public int getRecordFileSize() {
        return this.recordFileSize;
    }

    public int getRecoveryTime() {
        return this.recoveryTime;
    }

    public int getState() {
        return this.state;
    }

    public boolean isNeedAppGPS() {
        return this.isNeedAppGPS;
    }

    public SportsInfo setEndTime(int i3) {
        this.endTime = i3;
        return this;
    }

    public SportsInfo setExerciseIntensityState(int[] iArr) {
        this.exerciseIntensityState = iArr;
        return this;
    }

    public SportsInfo setHeartRateMode(int i3) {
        this.heartRateMode = i3;
        return this;
    }

    public SportsInfo setId(int i3) {
        this.f23147id = i3;
        return this;
    }

    public SportsInfo setMode(int i3) {
        this.mode = i3;
        return this;
    }

    public SportsInfo setNeedAppGPS(boolean z10) {
        this.isNeedAppGPS = z10;
        return this;
    }

    public SportsInfo setReadRealTimeDataInterval(int i3) {
        this.readRealTimeDataInterval = i3;
        return this;
    }

    public SportsInfo setRecordFileId(short s10) {
        this.recordFileId = s10;
        return this;
    }

    public SportsInfo setRecordFileSize(int i3) {
        this.recordFileSize = i3;
        return this;
    }

    public SportsInfo setRecoveryTime(int i3) {
        this.recoveryTime = i3;
        return this;
    }

    public SportsInfo setState(int i3) {
        this.state = i3;
        return this;
    }

    public String toString() {
        return "SportsInfo{id=" + this.f23147id + ", mode=" + this.mode + ", state=" + this.state + ", isNeedAppGPS=" + this.isNeedAppGPS + ", heartRateMode=" + this.heartRateMode + ", readRealTimeDataInterval=" + this.readRealTimeDataInterval + ", endTime=" + this.endTime + ", recoveryTime=" + this.recoveryTime + ", recordFileId=" + ((int) this.recordFileId) + ", recordFileSize=" + this.recordFileSize + ", exerciseIntensityState=" + Arrays.toString(this.exerciseIntensityState) + '}';
    }

    public SportsInfo(int i3, int i10, int i11, boolean z10, int i12, int i13) {
        setId(i3);
        setMode(i10);
        setState(i11);
        setNeedAppGPS(z10);
        setHeartRateMode(i12);
        setReadRealTimeDataInterval(i13);
    }
}
