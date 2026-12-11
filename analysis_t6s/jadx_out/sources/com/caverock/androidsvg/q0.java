package com.caverock.androidsvg;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class q0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f19802a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int[] f19803b;
    public static final /* synthetic */ int[] c;

    static {
        int[] iArr = new int[SVG$Style$LineJoin.values().length];
        c = iArr;
        try {
            iArr[SVG$Style$LineJoin.Miter.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            c[SVG$Style$LineJoin.Round.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            c[SVG$Style$LineJoin.Bevel.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        int[] iArr2 = new int[SVG$Style$LineCap.values().length];
        f19803b = iArr2;
        try {
            iArr2[SVG$Style$LineCap.Butt.ordinal()] = 1;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            f19803b[SVG$Style$LineCap.Round.ordinal()] = 2;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            f19803b[SVG$Style$LineCap.Square.ordinal()] = 3;
        } catch (NoSuchFieldError unused6) {
        }
        int[] iArr3 = new int[PreserveAspectRatio$Alignment.values().length];
        f19802a = iArr3;
        try {
            iArr3[PreserveAspectRatio$Alignment.xMidYMin.ordinal()] = 1;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            f19802a[PreserveAspectRatio$Alignment.xMidYMid.ordinal()] = 2;
        } catch (NoSuchFieldError unused8) {
        }
        try {
            f19802a[PreserveAspectRatio$Alignment.xMidYMax.ordinal()] = 3;
        } catch (NoSuchFieldError unused9) {
        }
        try {
            f19802a[PreserveAspectRatio$Alignment.xMaxYMin.ordinal()] = 4;
        } catch (NoSuchFieldError unused10) {
        }
        try {
            f19802a[PreserveAspectRatio$Alignment.xMaxYMid.ordinal()] = 5;
        } catch (NoSuchFieldError unused11) {
        }
        try {
            f19802a[PreserveAspectRatio$Alignment.xMaxYMax.ordinal()] = 6;
        } catch (NoSuchFieldError unused12) {
        }
        try {
            f19802a[PreserveAspectRatio$Alignment.xMinYMid.ordinal()] = 7;
        } catch (NoSuchFieldError unused13) {
        }
        try {
            f19802a[PreserveAspectRatio$Alignment.xMinYMax.ordinal()] = 8;
        } catch (NoSuchFieldError unused14) {
        }
    }
}
