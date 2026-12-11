package com.jieli.jl_rcsp.model;

import D0.c;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class Option {
    private int cmdTimeout = 2000;
    private boolean isMultiDevice;

    public static Option createOption() {
        return new Option().setMultiDevice(false);
    }

    public int getCmdTimeout() {
        return this.cmdTimeout;
    }

    public boolean isMultiDevice() {
        return this.isMultiDevice;
    }

    public Option setCmdTimeout(int i3) {
        this.cmdTimeout = i3;
        return this;
    }

    public Option setMultiDevice(boolean z10) {
        this.isMultiDevice = z10;
        return this;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("Option{isMultiDevice=");
        sb2.append(this.isMultiDevice);
        sb2.append(", cmdTimeout=");
        return c.m(sb2, this.cmdTimeout, '}');
    }
}
