package com.jieli.jl_rcsp.model.device;

import D0.c;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class BatteryInfo {
    private int battery;

    public BatteryInfo() {
    }

    public int getBattery() {
        return this.battery;
    }

    public void setBattery(int i3) {
        this.battery = i3;
    }

    public String toString() {
        return c.m(new StringBuilder("BatteryInfo{battery="), this.battery, '}');
    }

    public BatteryInfo(int i3) {
        setBattery(i3);
    }
}
