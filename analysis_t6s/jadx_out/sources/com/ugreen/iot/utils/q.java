package com.ugreen.iot.utils;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f29096a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int[] f29097b;

    static {
        int[] iArr = new int[ResultCodeUtil$PasswordErrorUsage.values().length];
        try {
            iArr[ResultCodeUtil$PasswordErrorUsage.LOGIN.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[ResultCodeUtil$PasswordErrorUsage.NEW_PASSWORD.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f29096a = iArr;
        int[] iArr2 = new int[ResultCodeUtil$InputErrorType.values().length];
        try {
            iArr2[ResultCodeUtil$InputErrorType.PASSWORD.ordinal()] = 1;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr2[ResultCodeUtil$InputErrorType.VERIFICATION_CODE.ordinal()] = 2;
        } catch (NoSuchFieldError unused4) {
        }
        f29097b = iArr2;
    }
}
