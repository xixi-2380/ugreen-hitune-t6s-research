package com.horcrux.svg;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class B0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f22312a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int[] f22313b;
    public static final /* synthetic */ int[] c;

    static {
        int[] iArr = new int[TextProperties$AlignmentBaseline.values().length];
        c = iArr;
        try {
            iArr[TextProperties$AlignmentBaseline.baseline.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            c[TextProperties$AlignmentBaseline.textBottom.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            c[TextProperties$AlignmentBaseline.afterEdge.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            c[TextProperties$AlignmentBaseline.textAfterEdge.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            c[TextProperties$AlignmentBaseline.alphabetic.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            c[TextProperties$AlignmentBaseline.ideographic.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            c[TextProperties$AlignmentBaseline.middle.ordinal()] = 7;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            c[TextProperties$AlignmentBaseline.central.ordinal()] = 8;
        } catch (NoSuchFieldError unused8) {
        }
        try {
            c[TextProperties$AlignmentBaseline.mathematical.ordinal()] = 9;
        } catch (NoSuchFieldError unused9) {
        }
        try {
            c[TextProperties$AlignmentBaseline.hanging.ordinal()] = 10;
        } catch (NoSuchFieldError unused10) {
        }
        try {
            c[TextProperties$AlignmentBaseline.textTop.ordinal()] = 11;
        } catch (NoSuchFieldError unused11) {
        }
        try {
            c[TextProperties$AlignmentBaseline.beforeEdge.ordinal()] = 12;
        } catch (NoSuchFieldError unused12) {
        }
        try {
            c[TextProperties$AlignmentBaseline.textBeforeEdge.ordinal()] = 13;
        } catch (NoSuchFieldError unused13) {
        }
        try {
            c[TextProperties$AlignmentBaseline.bottom.ordinal()] = 14;
        } catch (NoSuchFieldError unused14) {
        }
        try {
            c[TextProperties$AlignmentBaseline.center.ordinal()] = 15;
        } catch (NoSuchFieldError unused15) {
        }
        try {
            c[TextProperties$AlignmentBaseline.top.ordinal()] = 16;
        } catch (NoSuchFieldError unused16) {
        }
        int[] iArr2 = new int[TextProperties$TextLengthAdjust.values().length];
        f22313b = iArr2;
        try {
            iArr2[TextProperties$TextLengthAdjust.spacing.ordinal()] = 1;
        } catch (NoSuchFieldError unused17) {
        }
        try {
            f22313b[TextProperties$TextLengthAdjust.spacingAndGlyphs.ordinal()] = 2;
        } catch (NoSuchFieldError unused18) {
        }
        int[] iArr3 = new int[TextProperties$TextAnchor.values().length];
        f22312a = iArr3;
        try {
            iArr3[TextProperties$TextAnchor.start.ordinal()] = 1;
        } catch (NoSuchFieldError unused19) {
        }
        try {
            f22312a[TextProperties$TextAnchor.middle.ordinal()] = 2;
        } catch (NoSuchFieldError unused20) {
        }
        try {
            f22312a[TextProperties$TextAnchor.end.ordinal()] = 3;
        } catch (NoSuchFieldError unused21) {
        }
    }
}
