package com.horcrux.svg;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class K {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f22382a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int[] f22383b;

    static {
        int[] iArr = new int[ElementType.values().length];
        f22383b = iArr;
        try {
            iArr[ElementType.kCGPathElementAddCurveToPoint.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f22383b[ElementType.kCGPathElementAddQuadCurveToPoint.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            f22383b[ElementType.kCGPathElementMoveToPoint.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            f22383b[ElementType.kCGPathElementAddLineToPoint.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            f22383b[ElementType.kCGPathElementCloseSubpath.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        int[] iArr2 = new int[RNSVGMarkerType.values().length];
        f22382a = iArr2;
        try {
            iArr2[RNSVGMarkerType.kStartMarker.ordinal()] = 1;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            f22382a[RNSVGMarkerType.kMidMarker.ordinal()] = 2;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            f22382a[RNSVGMarkerType.kEndMarker.ordinal()] = 3;
        } catch (NoSuchFieldError unused8) {
        }
    }
}
