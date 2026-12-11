package com.horcrux.svg;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class L {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static ArrayList f22384d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static int f22385e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static I f22386f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static I f22387g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static I f22388h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static I f22389i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RNSVGMarkerType f22390a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final I f22391b;
    public final double c;

    public L(RNSVGMarkerType rNSVGMarkerType, I i3, double d10) {
        this.f22390a = rNSVGMarkerType;
        this.f22391b = i3;
        this.c = d10;
    }

    public static double a(RNSVGMarkerType rNSVGMarkerType) {
        I i3 = f22388h;
        double dAtan2 = Math.atan2(i3.f22380b, i3.f22379a) * 57.29577951308232d;
        I i10 = f22389i;
        double dAtan3 = Math.atan2(i10.f22380b, i10.f22379a) * 57.29577951308232d;
        int i11 = K.f22382a[rNSVGMarkerType.ordinal()];
        if (i11 == 1) {
            return dAtan3;
        }
        if (i11 != 2) {
            if (i11 != 3) {
                return 0.0d;
            }
            return dAtan2;
        }
        if (Math.abs(dAtan2 - dAtan3) > 180.0d) {
            dAtan2 += 360.0d;
        }
        return (dAtan2 + dAtan3) / 2.0d;
    }

    public static boolean b(I i3) {
        return i3.f22379a == 0.0d && i3.f22380b == 0.0d;
    }

    public static I c(I i3, I i10) {
        return new I(i10.f22379a - i3.f22379a, i10.f22380b - i3.f22380b);
    }
}
