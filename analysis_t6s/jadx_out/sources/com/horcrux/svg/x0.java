package com.horcrux.svg;

import com.facebook.react.bridge.ReadableType;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class x0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f22506a;

    static {
        int[] iArr = new int[ReadableType.values().length];
        f22506a = iArr;
        try {
            iArr[ReadableType.Map.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f22506a[ReadableType.Number.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            f22506a[ReadableType.Null.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
    }
}
