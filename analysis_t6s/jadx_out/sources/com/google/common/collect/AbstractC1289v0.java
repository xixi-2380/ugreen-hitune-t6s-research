package com.google.common.collect;

/* JADX INFO: renamed from: com.google.common.collect.v0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class AbstractC1289v0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f21972a;

    static {
        int[] iArr = new int[BoundType.values().length];
        f21972a = iArr;
        try {
            iArr[BoundType.CLOSED.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f21972a[BoundType.OPEN.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
    }
}
