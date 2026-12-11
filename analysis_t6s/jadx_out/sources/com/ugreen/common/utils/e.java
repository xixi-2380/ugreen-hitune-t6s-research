package com.ugreen.common.utils;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f27685a;

    static {
        int[] iArr = new int[DrawableBuilder$ShapeType.values().length];
        try {
            iArr[DrawableBuilder$ShapeType.RECTANGLE.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[DrawableBuilder$ShapeType.OVAL.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[DrawableBuilder$ShapeType.LINE.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[DrawableBuilder$ShapeType.RING.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        f27685a = iArr;
    }
}
