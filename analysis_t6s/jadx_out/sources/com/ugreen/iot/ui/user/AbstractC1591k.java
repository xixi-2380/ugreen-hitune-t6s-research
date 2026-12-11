package com.ugreen.iot.ui.user;

import com.ugreen.iot.utils.ResultCodeUtil$InputErrorType;

/* JADX INFO: renamed from: com.ugreen.iot.ui.user.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class AbstractC1591k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f29016a;

    static {
        int[] iArr = new int[ResultCodeUtil$InputErrorType.values().length];
        try {
            iArr[ResultCodeUtil$InputErrorType.VERIFICATION_CODE.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[ResultCodeUtil$InputErrorType.PASSWORD.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f29016a = iArr;
    }
}
