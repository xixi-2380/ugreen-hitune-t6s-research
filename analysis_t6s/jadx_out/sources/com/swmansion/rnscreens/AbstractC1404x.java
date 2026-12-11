package com.swmansion.rnscreens;

/* JADX INFO: renamed from: com.swmansion.rnscreens.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class AbstractC1404x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f26216a;

    static {
        int[] iArr = new int[ScreenFragment.ScreenLifecycleEvent.values().length];
        try {
            iArr[ScreenFragment.ScreenLifecycleEvent.WILL_APPEAR.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[ScreenFragment.ScreenLifecycleEvent.DID_APPEAR.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[ScreenFragment.ScreenLifecycleEvent.WILL_DISAPPEAR.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[ScreenFragment.ScreenLifecycleEvent.DID_DISAPPEAR.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        f26216a = iArr;
    }
}
