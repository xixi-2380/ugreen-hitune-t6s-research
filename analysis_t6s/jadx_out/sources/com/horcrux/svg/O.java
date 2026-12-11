package com.horcrux.svg;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class O {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f22405a;

    static {
        int[] iArr = new int[RNSVGMarkerType.values().length];
        f22405a = iArr;
        try {
            iArr[RNSVGMarkerType.kStartMarker.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f22405a[RNSVGMarkerType.kMidMarker.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            f22405a[RNSVGMarkerType.kEndMarker.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
    }
}
