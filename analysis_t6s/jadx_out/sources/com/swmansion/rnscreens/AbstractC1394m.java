package com.swmansion.rnscreens;

/* JADX INFO: renamed from: com.swmansion.rnscreens.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class AbstractC1394m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f26171a;

    static {
        int[] iArr = new int[Screen$StackPresentation.values().length];
        try {
            iArr[Screen$StackPresentation.TRANSPARENT_MODAL.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[Screen$StackPresentation.FORM_SHEET.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f26171a = iArr;
    }
}
