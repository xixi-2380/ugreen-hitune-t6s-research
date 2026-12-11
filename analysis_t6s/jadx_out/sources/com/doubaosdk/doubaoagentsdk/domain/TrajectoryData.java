package com.doubaosdk.doubaoagentsdk.domain;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class TrajectoryData {
    private long endTime;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private String f19875id;
    private long startTime;
    private ArrayList<String> trajectoryList;

    public long getEndTime() {
        return this.endTime;
    }

    public String getId() {
        return this.f19875id;
    }

    public long getStartTime() {
        return this.startTime;
    }

    public ArrayList<String> getTrajectoryList() {
        return this.trajectoryList;
    }

    public void setEndTime(long j) {
        this.endTime = j;
    }

    public void setId(String str) {
        this.f19875id = str;
    }

    public void setStartTime(long j) {
        this.startTime = j;
    }

    public void setTrajectoryList(ArrayList<String> arrayList) {
        this.trajectoryList = arrayList;
    }

    public String toString() {
        return "TrajectoryData{startTime=" + this.startTime + ", endTime=" + this.endTime + ", id='" + this.f19875id + "', trajectoryList=" + this.trajectoryList + '}';
    }
}
