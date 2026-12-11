package com.horcrux.svg;

/* JADX INFO: renamed from: com.horcrux.svg.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class AbstractC1348h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f22423a;

    static {
        int[] iArr = new int[FilterProperties$FeBlendMode.values().length];
        f22423a = iArr;
        try {
            iArr[FilterProperties$FeBlendMode.UNKNOWN.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f22423a[FilterProperties$FeBlendMode.NORMAL.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            f22423a[FilterProperties$FeBlendMode.SCREEN.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            f22423a[FilterProperties$FeBlendMode.LIGHTEN.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            f22423a[FilterProperties$FeBlendMode.DARKEN.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            f22423a[FilterProperties$FeBlendMode.MULTIPLY.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
    }
}
