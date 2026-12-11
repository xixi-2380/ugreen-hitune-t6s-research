package com.caverock.androidsvg;

/* JADX INFO: renamed from: com.caverock.androidsvg.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC1067p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f19796a;

    static {
        int[] iArr = new int[SVG$Unit.values().length];
        f19796a = iArr;
        try {
            iArr[SVG$Unit.px.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f19796a[SVG$Unit.em.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            f19796a[SVG$Unit.ex.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            f19796a[SVG$Unit.in.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            f19796a[SVG$Unit.cm.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            f19796a[SVG$Unit.mm.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            f19796a[SVG$Unit.pt.ordinal()] = 7;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            f19796a[SVG$Unit.pc.ordinal()] = 8;
        } catch (NoSuchFieldError unused8) {
        }
        try {
            f19796a[SVG$Unit.percent.ordinal()] = 9;
        } catch (NoSuchFieldError unused9) {
        }
    }
}
