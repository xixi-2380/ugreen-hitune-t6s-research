package com.baidu.mapsdkplatform.comapi;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
/* synthetic */ class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final /* synthetic */ int[] f18114a;

    static {
        int[] iArr = new int[NativeLoader.a.values().length];
        f18114a = iArr;
        try {
            iArr[NativeLoader.a.ARM64.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f18114a[NativeLoader.a.ARMV7.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            f18114a[NativeLoader.a.ARMEABI.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            f18114a[NativeLoader.a.X86_64.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            f18114a[NativeLoader.a.X86.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
    }
}
