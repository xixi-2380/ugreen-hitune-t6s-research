package com.ugreen.uikit.dialog;

/* JADX INFO: renamed from: com.ugreen.uikit.dialog.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class AbstractC1706e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f29736a;

    static {
        int[] iArr = new int[BaseDialogFragment.DismissMode.values().length];
        try {
            iArr[BaseDialogFragment.DismissMode.NORMAL.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[BaseDialogFragment.DismissMode.ALLOWING_STATE_LOSS.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f29736a = iArr;
    }
}
