package com.quick.qt.analytics.pro;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class bx implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f24165a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte f24166b;
    private final String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f24167d;

    public bx(byte b10, boolean z10) {
        this.f24166b = b10;
        this.f24165a = false;
        this.c = null;
        this.f24167d = z10;
    }

    public boolean a() {
        return this.f24165a;
    }

    public String b() {
        return this.c;
    }

    public boolean c() {
        return this.f24166b == 12;
    }

    public boolean d() {
        byte b10 = this.f24166b;
        return b10 == 15 || b10 == 13 || b10 == 14;
    }

    public boolean e() {
        return this.f24167d;
    }

    public bx(byte b10) {
        this(b10, false);
    }

    public bx(byte b10, String str) {
        this.f24166b = b10;
        this.f24165a = true;
        this.c = str;
        this.f24167d = false;
    }
}
