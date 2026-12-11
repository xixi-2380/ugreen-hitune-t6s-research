package com.swmansion.rnscreens.events;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f26151a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int[] f26152b;

    static {
        int[] iArr = new int[ScreenAnimationDelegate$LifecycleState.values().length];
        try {
            iArr[ScreenAnimationDelegate$LifecycleState.INITIALIZED.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[ScreenAnimationDelegate$LifecycleState.START_DISPATCHED.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[ScreenAnimationDelegate$LifecycleState.END_DISPATCHED.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        f26151a = iArr;
        int[] iArr2 = new int[ScreenAnimationDelegate$AnimationType.values().length];
        try {
            iArr2[ScreenAnimationDelegate$AnimationType.ENTER.ordinal()] = 1;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr2[ScreenAnimationDelegate$AnimationType.EXIT.ordinal()] = 2;
        } catch (NoSuchFieldError unused5) {
        }
        f26152b = iArr2;
    }
}
