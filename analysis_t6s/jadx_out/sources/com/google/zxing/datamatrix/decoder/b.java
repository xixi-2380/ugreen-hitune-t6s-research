package com.google.zxing.datamatrix.decoder;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f22139a;

    static {
        int[] iArr = new int[DecodedBitStreamParser$Mode.values().length];
        f22139a = iArr;
        try {
            iArr[DecodedBitStreamParser$Mode.C40_ENCODE.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f22139a[DecodedBitStreamParser$Mode.TEXT_ENCODE.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            f22139a[DecodedBitStreamParser$Mode.ANSIX12_ENCODE.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            f22139a[DecodedBitStreamParser$Mode.EDIFACT_ENCODE.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            f22139a[DecodedBitStreamParser$Mode.BASE256_ENCODE.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            f22139a[DecodedBitStreamParser$Mode.ECI_ENCODE.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
    }
}
