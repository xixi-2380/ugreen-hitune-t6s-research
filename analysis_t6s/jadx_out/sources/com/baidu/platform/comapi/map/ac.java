package com.baidu.platform.comapi.map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
/* synthetic */ class ac {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final /* synthetic */ int[] f18776a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final /* synthetic */ int[] f18777b;

    static {
        int[] iArr = new int[OverlayItem.AnimationSubType.values().length];
        f18777b = iArr;
        try {
            iArr[OverlayItem.AnimationSubType.RADAR.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f18777b[OverlayItem.AnimationSubType.NONE.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        int[] iArr2 = new int[OverlayItem.AnimEffect.values().length];
        f18776a = iArr2;
        try {
            iArr2[OverlayItem.AnimEffect.GROWTH.ordinal()] = 1;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            f18776a[OverlayItem.AnimEffect.WAVE.ordinal()] = 2;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            f18776a[OverlayItem.AnimEffect.SHRINK.ordinal()] = 3;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            f18776a[OverlayItem.AnimEffect.FADE_OUT.ordinal()] = 4;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            f18776a[OverlayItem.AnimEffect.FADE_IN.ordinal()] = 5;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            f18776a[OverlayItem.AnimEffect.GROWTH_FADE_IN.ordinal()] = 6;
        } catch (NoSuchFieldError unused8) {
        }
        try {
            f18776a[OverlayItem.AnimEffect.SHRINK_FADE_OUT.ordinal()] = 7;
        } catch (NoSuchFieldError unused9) {
        }
        try {
            f18776a[OverlayItem.AnimEffect.GROWTH_REBOUND.ordinal()] = 8;
        } catch (NoSuchFieldError unused10) {
        }
        try {
            f18776a[OverlayItem.AnimEffect.ALPHA.ordinal()] = 9;
        } catch (NoSuchFieldError unused11) {
        }
        try {
            f18776a[OverlayItem.AnimEffect.ANCHOR_GROUTH.ordinal()] = 10;
        } catch (NoSuchFieldError unused12) {
        }
        try {
            f18776a[OverlayItem.AnimEffect.ROTATE.ordinal()] = 11;
        } catch (NoSuchFieldError unused13) {
        }
        try {
            f18776a[OverlayItem.AnimEffect.NONE.ordinal()] = 12;
        } catch (NoSuchFieldError unused14) {
        }
    }
}
