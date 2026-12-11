package com.baidu.platform.comapi.map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class ao {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f18788a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f18789b;
    private int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f18790d;

    public static int c(int i3) {
        return ((i3 & 16711680) >> 16) | ((-16777216) & i3) | ((i3 & 255) << 16) | (65280 & i3);
    }

    public ao a(int i3) {
        this.f18788a = i3;
        return this;
    }

    public ao b(int i3) {
        this.f18789b = i3;
        return this;
    }

    public int d() {
        return this.c;
    }

    public String toString() {
        return "Style: color:" + Integer.toHexString(this.f18788a) + " width:" + this.f18789b + " fillcolor:" + Integer.toHexString(this.c);
    }

    public int a() {
        return this.f18790d;
    }

    public int b() {
        return this.f18788a;
    }

    public int c() {
        return this.f18789b;
    }
}
