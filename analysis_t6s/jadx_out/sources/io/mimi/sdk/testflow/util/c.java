package io.mimi.sdk.testflow.util;

import io.mimi.hte.EarSideType;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f32535a;

    static {
        int[] iArr = new int[EarSideType.values().length];
        try {
            iArr[EarSideType.LEFT.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[EarSideType.RIGHT.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f32535a = iArr;
    }
}
