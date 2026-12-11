package com.jieli.bmp_convert;

import D0.c;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class ConvertParam {
    public static final int FORMAT_ARGB_8565 = 1;
    public static final int FORMAT_ARGB_8888 = 2;
    public static final int FORMAT_AUTO = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f22704a = 0;

    public int getFormat() {
        return this.f22704a;
    }

    public ConvertParam setFormat(int i3) {
        this.f22704a = i3;
        return this;
    }

    public String toString() {
        return c.m(new StringBuilder("ConvertParam{format="), this.f22704a, '}');
    }
}
