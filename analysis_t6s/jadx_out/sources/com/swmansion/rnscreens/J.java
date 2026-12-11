package com.swmansion.rnscreens;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class J {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f26084a;

    static {
        int[] iArr = new int[ScreenStackHeaderSubview$Type.values().length];
        try {
            iArr[ScreenStackHeaderSubview$Type.LEFT.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[ScreenStackHeaderSubview$Type.RIGHT.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[ScreenStackHeaderSubview$Type.CENTER.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        f26084a = iArr;
    }
}
