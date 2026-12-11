package com.ugreen.fitcloudsdk;

import com.topstep.fitcloud.sdk.v2.dfu.FcDfuManager$DfuState;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f28213a;

    static {
        int[] iArr = new int[FcDfuManager$DfuState.values().length];
        try {
            iArr[FcDfuManager$DfuState.DFU_FAIL.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[FcDfuManager$DfuState.DFU_SUCCESS.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f28213a = iArr;
    }
}
