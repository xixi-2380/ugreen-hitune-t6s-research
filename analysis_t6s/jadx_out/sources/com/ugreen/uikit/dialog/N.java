package com.ugreen.uikit.dialog;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class N {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f29680a;

    static {
        int[] iArr = new int[UActionSheet.Mode.values().length];
        try {
            iArr[UActionSheet.Mode.SINGLE.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[UActionSheet.Mode.MULTIPLE.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[UActionSheet.Mode.INSTANT.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        f29680a = iArr;
    }
}
