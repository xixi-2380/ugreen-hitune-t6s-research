package com.swmansion.rnscreens;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class S {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f26109a;

    static {
        int[] iArr = new int[Screen$WindowTraits.values().length];
        try {
            iArr[Screen$WindowTraits.ORIENTATION.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[Screen$WindowTraits.STYLE.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[Screen$WindowTraits.HIDDEN.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[Screen$WindowTraits.ANIMATED.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[Screen$WindowTraits.NAVIGATION_BAR_HIDDEN.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        f26109a = iArr;
    }
}
